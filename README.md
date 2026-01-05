# Java Web E-commerce Application  
**Servlet + JSP + Hibernate ORM**

---

## 📌 Overview

This project is a **Java Web E-commerce application** built using **Servlet/JSP** and **Hibernate ORM**, following an **enterprise-style layered architecture** without Spring.

The application covers the **full e-commerce flow**, including authentication, product management, shopping cart, order lifecycle, security filters, and transaction management.

---

## 🚀 Features

### 🔐 Authentication & Security
- User registration and login  
- Password hashing via `PasswordEncoder`  
- Session-based authentication  
- Role-based authorization (`AuthFilter`, `AdminFilter`)  
- CSRF protection with custom `CsrfFilter`  

---

### 🛍 Product & Category
- Category management  
- Product CRUD (Create, Read, Update, Delete)  
- Product listing and detail view  
- Seed and test data support  

---

### 🛒 Shopping Cart
- Add product to cart  
- Update quantity  
- Remove item from cart  
- Clear cart  
- Cart persisted per user  

---

### 📦 Order Management
- Place order (Cart → Order snapshot)  
- Order success flow  
- View order list  
- View order details  
- Cancel order with business validation  

---

## 🧱 Architecture

The application follows a **layered MVC architecture**:

Controller (Servlet)
↓
Service (Business Logic)
↓
DAO (Data Access)
↓
Hibernate ORM
↓
Database

Controller (Servlet)
↓
Service (Business Logic)
↓
DAO (Data Access)
↓
Hibernate ORM
↓
Database


### Layers
- **Controller**: Servlet-based request handling  
- **Service**: Business logic and orchestration  
- **DAO**: Data access via Hibernate `Session` & HQL  
- **Entity**: Domain models (`User`, `Product`, `Cart`, `Order`, etc.)  
- **Filter**: Authentication, authorization, CSRF, OSIV  
- **Listener**: Application lifecycle management  
- **Utils / Validator**: Shared helpers and input validation  

---

## 🔄 Hibernate & Transaction Management
- Hibernate `SessionFactory` managed centrally  
- Custom `HibernateSessionManager`  
- Transaction handling via `TxTemplate`  
- Open Session In View (OSIV) pattern implemented  
- Lazy loading handled safely  
- Explicit commit / rollback control  

---

## 🔐 Security Design
- Centralized session attribute management  
- No hardcoded magic strings  
- Defensive input validation (`Require`, `UserValidator`)  
- Clean separation between authentication and authorization logic  

---

## 🧠 Key Learning Outcomes
- Deep understanding of **Servlet/JSP MVC**  
- Hands-on **Hibernate ORM** without Spring abstraction  
- Manual transaction management  
- Implementing OSIV pattern  
- Building filter chains for security  
- Designing full e-commerce business flow  
- Applying enterprise coding practices in plain Java EE  

---

## 🛠 Tech Stack
- Java  
- Servlet & JSP  
- Hibernate ORM  
- MySQL (or compatible RDBMS)  
- Maven  
- Logback (logging)  

---

## 🎯 Target Audience

This project is suitable for:
- Java Backend / Java Web Developer roles  
- Junior+ to Middle-level Java positions  
- Candidates demonstrating strong fundamentals beyond CRUD demos  

---

## 📌 Notes

This project intentionally avoids **Spring Framework** to strengthen core understanding of:
- Web request lifecycle  
- ORM behavior  
- Transaction boundaries  
- Security implementation  
