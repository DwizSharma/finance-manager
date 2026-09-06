# Personal Finance Manager

A Spring Boot web app for tracking personal income, expenses, and category budgets in real time,
matching the architecture described in the accompanying project presentation.

## Tech Stack
- Java 17, Spring Boot 3.2.5
- Spring Data JPA / Hibernate
- MySQL
- Spring MVC + Thymeleaf
- Spring Security (BCrypt password hashing, session-based login)
- Maven, embedded Tomcat

## Prerequisites
- JDK 17+
- Maven 3.8+
- MySQL Server running locally

## Setup

1. Create the database (or let the app auto-create it — see `application.properties`):
   ```sql
   CREATE DATABASE finance_manager;
   ```

2. Update `src/main/resources/application.properties` with your MySQL username/password.

3. (Optional) Seed default categories:
   ```bash
   mysql -u root -p finance_manager < src/main/resources/data.sql
   ```

## Run

```bash
mvn spring-boot:run
```

Then open **http://localhost:8080/register** to create an account, then log in at
**http://localhost:8080/login**.

## Project Structure

```
src/main/java/com/financemanager/
  FinanceManagerApplication.java   # main class
  config/SecurityConfig.java       # Spring Security setup
  entity/                          # User, Category, Income, Expense, Budget
  repository/                      # Spring Data JPA repositories
  service/                         # UserService, FinanceService, CustomUserDetailsService
  controller/                      # AuthController, DashboardController,
                                    # ExpenseController, IncomeController
src/main/resources/
  application.properties
  data.sql                         # optional seed categories
  templates/                       # Thymeleaf views
  static/css/style.css
```

## Key Endpoints
| Method | Path         | Description                    |
|--------|--------------|---------------------------------|
| GET    | /register    | Registration form               |
| POST   | /register    | Create a new user                |
| GET    | /login       | Login form                       |
| GET    | /dashboard   | Net balance, budgets, history    |
| GET/POST | /addIncome | Log a new income entry          |
| GET/POST | /addExpense| Log a new expense (checks budget cap) |

## Notes
- Passwords are hashed with BCrypt before storage — never stored in plain text.
- `spring.jpa.hibernate.ddl-auto=update` auto-creates/updates tables on startup;
  switch to a migration tool (Flyway/Liquibase) for production use.
- Budget-cap checking runs in `FinanceService.checkBudgetStatus()` and compares
  monthly spend per category against the `Budget` entity's `monthlyLimit`.
