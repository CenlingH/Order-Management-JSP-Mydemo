# Order Management System —— JSP Part

## Overview

This project is a **Java Web-based Trading Order Management System** that allows users to manage financial trading orders through a web interface.

The system provides functionality for:

- User authentication
- Order creation
- Order listing and filtering
- Order updating
- Order deletion
- Pagination and search

The application follows a **classic Java Web MVC architecture** and is deployed on **Apache Tomcat**.

------

# System Architecture

The project follows a layered architecture:

```
Client (Browser)
        |
        v
JSP (View Layer)
        |
        v
Servlet (Controller Layer)
        |
        v
Service Layer
        |
        v
DAO Layer
        |
        v
Database (MySQL)
```

### Layers

**View Layer**

- JSP pages
- JSTL
- HTML/CSS

**Controller Layer**

- Java Servlets
- Handles HTTP requests and responses

**Service Layer**

- Business logic
- Converts DTOs and Entities

**DAO Layer**

- Database operations
- Uses JDBC

**Database**

- MySQL

------

# Technology Stack

| Technology | Purpose                 |
| ---------- | ----------------------- |
| Java 17+   | Backend development     |
| JSP        | View layer              |
| Servlets   | Controller              |
| JDBC       | Database access         |
| MySQL      | Database                |
| Maven      | Dependency management   |
| Tomcat     | Web server              |
| Bootstrap  | UI styling              |
| Lombok     | Reduce boilerplate code |

------

# Project Structure

```
src/main/java/com/drill/project/trading/jsppp

controller/
    LoginServlet
    LogoutServlet
    OrderCreateServlet
    OrderDeleteServlet
    OrderDetailServlet
    OrderListServlet
    OrderUpdateServlet

dao/
    OrderDao
    UserDao

dao/impl/
    OrderDaoImpl
    UserDaoImpl

service/
    OrderService
    UserService

service/impl/
    OrderServiceImpl
    UserServiceImpl

entity/
    Order
    User

dto/
    OrderCreateDto
    OrderDetailDto
    OrderListDto
    SearchCriteria

constant/
    OrderSchema
    AvailableCurrency
    AvailableInstrument
    SettleType
    Side

utils/
    JDBCUtils
    SQLGenerator
```

------

# Features

## 1 User Authentication

Users must log in to access the system.

Features:

- Login
- Logout
- Session management

------

## 2 Order Listing

Users can view all orders.

Features:

- Pagination
- Search by Order ID
- Filter by order status

Example columns:

```
Order ID
Status
Quantity
Side
Price
Instrument
Settle Date
Creation Time
```

------

## 3 Create Order

Users can create a new trading order.

Fields include:

```
User
Order ID
Client Order ID
Order Status
Order Quantity
Side
Order Type
Price
Price Type
Currency
Instrument
Settle Type
Settle Date
Interested Party
```

The system automatically generates:

```
Trade Date
Creation Time
```

------

## 4 Order Detail

Displays full information about a specific order.

------

## 5 Update Order

Users can modify an existing order.

------

## 6 Delete Order

Orders can be removed from the system.

------

# Database

Example Order Table Schema:

```
Order
-------------------------------------
order_id
cl_order_id
order_status
order_quantity
side
order_type
price
price_type
currency
instrument_name
settle_type
settle_date
trade_date
creation_time
interested_party
user_id
```

------

# How to Run the Project

## Step 1 Install Requirements

Install the following software:

```
Java 17+
Maven
MySQL
Apache Tomcat
```

Verify installation:

```
java -version
mvn -v
```

------

# Step 2 Configure Database

Create database:

```
CREATE DATABASE trading_system;
```

Create tables using the provided SQL schema.

Update database configuration in:

```
JDBCUtils.java
```

Example:

```
jdbc:mysql://localhost:3306/trading_system
username: root
password: yourpassword
```

------

# Step 3 Build the Project

Navigate to the project root directory.

Run:

```
mvn clean package
```

After building successfully, Maven will generate:

```
target/order-mgt.war
```

------

# Step 4 Deploy to Tomcat

Copy the WAR file to Tomcat:

```
cp target/order-mgt.war apache-tomcat/webapps/
```

Example:

```
cp target/order-mgt.war /Users/yourname/apache-tomcat/webapps/
```

------

# Step 5 Start Tomcat

Navigate to Tomcat bin folder:

```
cd apache-tomcat/bin
```

Start server:

```
./startup.sh
```

Tomcat should display:

```
Tomcat started.
```

------

# Step 6 Open the Application

Open browser:

```
http://localhost:8080/order-mgt
```

Login page will appear.

------

# Example Workflow

1. Login
2. View order list
3. Filter orders
4. Create new order
5. View order details
6. Update order
7. Delete order

------

# Example Screens

### Order Listing

Displays all orders with filtering and pagination.

### Create Order

Form to create a new trading order.

### Order Detail

Detailed information about an order.

------

# Logging

The project uses **SLF4J logging**.

Example logs:

```
create order 1001
successfully update order
fail to fetch order due to SQL error
```

------

# Future Improvements

Possible improvements include:

- REST API support
- Spring Boot migration
- Role-based access control
- Order execution simulation
- WebSocket real-time updates