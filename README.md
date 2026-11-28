# Personal Finance Manager

![Java](https://img.shields.io/badge/Java-17+-orange?style=flat-square&logo=openjdk)
![Spring Boot](https://img.shields.io/badge/Spring%20Boot-3.2.5-brightgreen?style=flat-square&logo=springboot)
![MySQL](https://img.shields.io/badge/MySQL-8.0-blue?style=flat-square&logo=mysql)
![License](https://img.shields.io/badge/license-MIT-green?style=flat-square)

> A Spring Boot MVC web app for tracking personal income, expenses, and category budgets — with BCrypt-secured accounts and real-time budget-cap checks.

---

## ✨ Features

- Register and log in with BCrypt-hashed passwords
- Log income and expense entries per category
- Dashboard showing net balance, monthly totals, and budget progress
- Per-category monthly spending limits with over-budget alerts
- Relational persistence via Spring Data JPA / Hibernate + MySQL

---

## 🛠 Tech Stack

| Layer | Technology |
|---|---|
| Backend | Java 17, Spring Boot 3.2.5, Spring MVC, Spring Security |
| ORM | Spring Data JPA / Hibernate |
| Frontend | Thymeleaf, CSS |
| Database | MySQL 8 |
| Build | Maven, embedded Tomcat |

---

## 🚀 Quick Start

### Prerequisites

- JDK 17+
- Maven 3.8+
- MySQL running locally

### Setup

```bash
git clone https://github.com/DwizSharma/finance-manager.git
cd finance-manager

# 1. Create the database
mysql -u root -p -e "CREATE DATABASE finance_manager;"

# 2. Set credentials in src/main/resources/application.properties
#    spring.datasource.username=root
#    spring.datasource.password=your_password

# 3. (Optional) seed default categories
mysql -u root -p finance_manager < src/main/resources/data.sql

# 4. Run
mvn spring-boot:run
```

Open **http://localhost:8080/register** to create an account, then sign in at **http://localhost:8080/login**.

---

## 📁 Project Structure

```
src/main/java/com/financemanager/
├── config/          SecurityConfig
├── controller/      AuthController, DashboardController, ExpenseController, IncomeController
├── entity/          User, Category, Income, Expense, Budget
├── repository/      Spring Data JPA repositories
└── service/         UserService, FinanceService, CustomUserDetailsService
src/main/resources/
├── application.properties
├── data.sql            Optional category seeds
├── templates/          Thymeleaf views
└── static/css/style.css
```

---

## 🔑 Key Endpoints

| Method | Path | Description |
|---|---|---|
| GET | `/register` | Registration form |
| POST | `/register` | Create account |
| GET | `/login` | Login form |
| GET | `/dashboard` | Net balance, budgets, history |
| GET/POST | `/addIncome` | Log income |
| GET/POST | `/addExpense` | Log expense (checks budget cap) |

---

## 📝 Notes

- Passwords are hashed with BCrypt — never stored in plain text
- `ddl-auto=update` auto-creates tables on startup; use Flyway/Liquibase for production
- Budget-cap checking runs in `FinanceService.checkBudgetStatus()` comparing monthly spend against `Budget.monthlyLimit`

---

## 📄 License

MIT © [DwizSharma](https://github.com/DwizSharma)
