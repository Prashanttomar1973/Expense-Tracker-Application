# 💰 Expense Tracker Application

A Java-based Spring Boot REST API designed to track personal or corporate expenses, organize them by category, and generate insightful financial reports (total expenses, category-wise breakdown, and monthly summaries).

---

## 🚀 Features

*   **Category Management**: Create and view expense categories (e.g., Food, Travel, Entertainment).
*   **Expense Tracking**: Record expenses with a title, amount, description, date, and associated category.
*   **Detailed Financial Reporting**:
    *   Retrieve the total sum of all expenses.
    *   Get a category-wise breakdown of expenses.
    *   Fetch monthly expense summaries for specific years and months.
*   **Relational Database Mapping**: Fully integrated with MySQL using JPA/Hibernate for robust data persistence.

---

## 🛠️ Technology Stack

*   **Language**: Java 25
*   **Framework**: Spring Boot 4.0.6 (Spring Web, Spring Data JPA, DevTools)
*   **Database**: MySQL
*   **OR/M**: Hibernate / JPA
*   **Build Tool**: Maven
*   **API Testing**: Postman

---

## ⚙️ Configuration & Setup

### 1. Prerequisites
*   **Java JDK 25** installed.
*   **MySQL Server** running locally.
*   **Postman** (or any API client) for testing.

### 2. Database Setup
Create a MySQL database named `expense_tracker_db` (or allow Spring Boot to auto-create it as configured in the connection string).

Open `src/main/resources/application.properties` and configure your database username and password:

```properties
spring.application.name=Expense-Tracker-Application

# 1. Database Connection Settings
spring.datasource.url=jdbc:mysql://localhost:3306/expense_tracker_db?createDatabaseIfNotExist=true&useSSL=false&serverTimezone=UTC&allowPublicKeyRetrieval=true
spring.datasource.username=root
spring.datasource.password=YOUR_MYSQL_PASSWORD

# 2. Hibernate / JPA Settings
spring.jpa.hibernate.ddl-auto=update
spring.jpa.show-sql=true
spring.jpa.properties.hibernate.dialect=org.hibernate.dialect.MySQLDialect
```

### 3. Build & Run the Application
Navigate to the root directory and run the application using Maven:

```bash
# Clean and compile the application
mvn clean install

# Run the Spring Boot application
mvn spring-boot:run
```

The application will start on port `8080` by default.

---

## 📂 API Endpoints

### 📁 Category Endpoints

| Method | Endpoint | Description |
| :--- | :--- | :--- |
| **POST** | `/api/categories` | Create a new category |
| **GET** | `/api/categories` | Get all categories |

#### Create Category Request Body (`POST /api/categories`)
```json
{
  "name": "Food"
}
```

---

### 💵 Expense Endpoints

| Method | Endpoint | Description |
| :--- | :--- | :--- |
| **POST** | `/api/expenses` | Add a new expense |
| **GET** | `/api/expenses` | Retrieve all expenses |
| **GET** | `/api/expenses/category/{categoryId}` | Get expenses by category ID |
| **GET** | `/api/expenses/reports/total` | Get total sum of all expenses |
| **GET** | `/api/expenses/reports/category` | Get category-wise breakdown |
| **GET** | `/api/expenses/reports/monthly` | Get total expenses for a specific month |

#### Add Expense Request Body (`POST /api/expenses`)
```json
{
  "title": "Fresher Party",
  "amount": 500.00,
  "date": "2026-06-18",
  "description": "Dinner",
  "category": {
    "id": 1
  }
}
```

#### Monthly Report Request Parameters (`GET /api/expenses/reports/monthly`)
*   `year` (query parameter, e.g., `2026`)
*   `month` (query parameter, e.g., `6`)
*   **Example URL**: `http://localhost:8080/api/expenses/reports/monthly?year=2026&month=6`

---

## 📸 API Verification & Screenshots

Here are the Postman execution responses demonstrating the functionality of the Expense Tracker API:

### 1. Creating a Category
*   **Endpoint**: `POST /api/categories`
*   **Action**: Creating a new category named `"Food"`.
![Create Category](screenshots/1_create_category.png)

### 2. Adding an Expense
*   **Endpoint**: `POST /api/expenses`
*   **Action**: Recording a new expense `"Fresher Party"` under Category ID `1`.
![Add Expense](screenshots/2_add_expense.png)

### 3. Retrieving All Expenses
*   **Endpoint**: `GET /api/expenses`
*   **Action**: Fetching the complete list of logged expenses.
![Get All Expenses](screenshots/3_get_all_expenses.png)

### 4. Category-Wise Expense Report
*   **Endpoint**: `GET /api/expenses/reports/category`
*   **Action**: Generating a report showing cumulative expenses grouped by their respective categories.
![Category-Wise Report](screenshots/4_category_wise_report.png)
