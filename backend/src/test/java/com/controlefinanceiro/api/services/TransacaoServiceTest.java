package com.controlefinanceiro.api.services;

import com.controlefinanceiro.api.models.Categoria;
import com.controlefinanceiro.api.models.TipoTransacao;
import com.controlefinanceiro.api.models.Transacao;
import com.controlefinanceiro.api.repositories.TransacaoRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;
import java.util.Map;

import static org.assertj.core.api.Assertions.assertThat;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.when;

class TransacaoServiceTest {

    private TransacaoRepository repository;
    private TransacaoService service;

    @BeforeEach
    void setUp() {
        repository = mock(TransacaoRepository.class);
        service = new TransacaoService(repository);
    }

    @Test
    void calcularSaldo_somaReceitasESubtraiDespesas() {
        when(repository.findAll()).thenReturn(List.of(
                transacao(TipoTransacao.RECEITA, Categoria.SALARIO, "3000.00"),
                transacao(TipoTransacao.DESPESA, Categoria.ALUGUEL, "1200.00"),
                transacao(TipoTransacao.DESPESA, Categoria.ALIMENTACAO, "350.50")
        ));

        assertThat(service.calcularSaldo()).isEqualByComparingTo("1449.50");
    }

    @Test
    void calcularSaldo_semTransacoesRetornaZero() {
        when(repository.findAll()).thenReturn(List.of());

        assertThat(service.calcularSaldo()).isEqualByComparingTo(BigDecimal.ZERO);
    }

    @Test
    void calcularSaldo_podeFicarNegativo() {
        when(repository.findAll()).thenReturn(List.of(
                transacao(TipoTransacao.RECEITA, Categoria.SALARIO, "100.00"),
                transacao(TipoTransacao.DESPESA, Categoria.LAZER, "250.00")
        ));

        assertThat(service.calcularSaldo()).isEqualByComparingTo("-150.00");
    }

    @Test
    void gerarRelatorioMensal_agrupaValoresPorCategoria() {
        when(repository.findByMesEAno(3, 2026)).thenReturn(List.of(
                transacao(TipoTransacao.DESPESA, Categoria.TRANSPORTE, "40.00"),
                transacao(TipoTransacao.DESPESA, Categoria.ALIMENTACAO, "25.00"),
                transacao(TipoTransacao.DESPESA, Categoria.ALIMENTACAO, "75.00")
        ));

        Map<Categoria, BigDecimal> relatorio = service.gerarRelatorioMensal(3, 2026);

        assertThat(relatorio).containsOnlyKeys(Categoria.ALIMENTACAO, Categoria.TRANSPORTE);
        assertThat(relatorio.get(Categoria.ALIMENTACAO)).isEqualByComparingTo("100.00");
        assertThat(relatorio.get(Categoria.TRANSPORTE)).isEqualByComparingTo("40.00");
    }

    private static Transacao transacao(TipoTransacao tipo, Categoria categoria, String valor) {
        Transacao t = new Transacao();
        t.setTipo(tipo);
        t.setCategoria(categoria);
        t.setValor(new BigDecimal(valor));
        t.setData(LocalDate.of(2026, 3, 1));
        t.setDescricao("teste");
        return t;
    }
}
