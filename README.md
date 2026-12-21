<p align="center">
  <img src="assets/banner.svg" alt="Personal Finance Tracker: full-stack personal finance app" width="100%">
</p>

# 💰 Financial Management System (Full-Stack)

![Java](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=java&logoColor=white)
![Spring Boot](https://img.shields.io/badge/Spring_Boot-6DB33F?style=for-the-badge&logo=spring-boot&logoColor=white)
![MySQL](https://img.shields.io/badge/MySQL-005C84?style=for-the-badge&logo=mysql&logoColor=white)
![HTML5](https://img.shields.io/badge/HTML5-E34F26?style=for-the-badge&logo=html5&logoColor=white)
![CSS3](https://img.shields.io/badge/CSS3-1572B6?style=for-the-badge&logo=css3&logoColor=white)
![JavaScript](https://img.shields.io/badge/JavaScript-F7DF1E?style=for-the-badge&logo=javascript&logoColor=black)

## 📌 About the Project
A full-stack web application developed for personal finance tracking. The system allows users to log incomes and expenses, automatically calculates the current balance, and displays an interactive dashboard with a monthly summary of expenses.

The user interface was designed with a dark theme and Glassmorphism elements (translucent glass effect), providing a modern and responsive experience.

## 🚀 Features
- **Transaction Logging:** Add incomes and expenses with description, amount, date, and category.
- **Dynamic Balance Calculation:** Real-time total balance updates based on the inserted transactions.
- **Visual Dashboard:** Interactive Doughnut chart categorizing the current month's expenses.
- **Data Management:** Delete records with immediate updates to both the UI and the database.
- **Data Persistence:** Complete integration with a relational database for secure history storage.

## 🛠️ Technologies Used

### Back-end

- **Java 25**
- **Spring Boot 4** (Web MVC, Data JPA, Validation)
- **MySQL** (Production/development database)
- **H2 Database** (In-memory database used by the automated tests)
- **Maven** (Dependency management)
- **JUnit 6 & Mockito** (Unit tests)

### Front-end
- **HTML5 & CSS3** (Responsive design and Glassmorphism)
- **JavaScript (Vanilla)** (REST API consumption via `fetch`)
- **Chart.js** (Dynamic chart rendering)

## 📁 Project Structure
```
personal-finance-tracker/
├── backend/    # REST API: Java 25 + Spring Boot 4 (controllers, services, JPA, tests)
├── frontend/   # Web UI: HTML, CSS and vanilla JavaScript with Chart.js
└── assets/     # Logo, banner and other images used in the docs
```

## ⚙️ How to Run the Project Locally

### Prerequisites
- Java JDK 25
- MySQL Server running locally
- *Live Server* extension (or similar) in your code editor.

### 1. Database Configuration (MySQL)
Run the following script in your MySQL client to create the database and table:
```sql
CREATE DATABASE controle_financeiro;
USE controle_financeiro;

CREATE TABLE transacoes (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    descricao VARCHAR(255) NOT NULL,
    valor DECIMAL(15, 2) NOT NULL,
    data DATE NOT NULL,
    tipo VARCHAR(50) NOT NULL,
    categoria VARCHAR(50) NOT NULL
);
```

### 2. Configure the API credentials
Copy the example config file:
```bash
cp backend/src/main/resources/application.properties.example backend/src/main/resources/application.properties
```
The copied file reads the MySQL password from the `DB_PASSWORD` environment variable. Set it before starting the API:
```bash
# Linux / macOS / Git Bash
export DB_PASSWORD=your_mysql_password

# Windows PowerShell
$env:DB_PASSWORD="your_mysql_password"
```
Or replace `${DB_PASSWORD}` in your local `application.properties` with your password. This file is in `.gitignore`, so it will not be committed.

### 3. Run the API
```bash
cd backend
./mvnw spring-boot:run      # On Windows: mvnw.cmd spring-boot:run
```
The API will be available at `http://localhost:8080/api/transacoes`.

### 4. Open the front-end
Open `frontend/index.html` with the **Live Server** extension (right-click → *Open with Live Server*). The page talks to the API on port 8080.

### Running the tests
```bash
cd backend
./mvnw test
```
The tests use an in-memory H2 database, so they don't need MySQL or `DB_PASSWORD`.

## Screenshots

<img width="1919" height="995" alt="Dashboard on desktop" src="https://github.com/user-attachments/assets/3a0ab304-0935-422b-9dad-7dd1bffed34c" />

![Dashboard on mobile](https://github.com/user-attachments/assets/627cb84c-1db2-4721-8216-c53473fd85f6)

