# 🔐 Spring Boot Role-Based Authentication

A simple **Role-Based Authentication system** built using **Spring Boot, Spring Security, and MySQL**.
This project demonstrates how to implement **secure authentication and authorization** using roles like **ADMIN** and **USER**.

---

## 🚀 Features

* 🔑 Authentication with **Spring Security**
* 👥 Role-Based Authorization (**ADMIN / USER**)
* 🗄️ User data stored in **MySQL**
* 🔒 Password encryption using **BCrypt**
* 🌐 Secure REST APIs
* ⚡ Clean backend architecture

---

## 🛠 Tech Stack

* Java
* Spring Boot
* Spring Security
* Spring Data JPA
* MySQL
* Maven
* BCrypt Password Encoder

---

## 📁 Project Structure

```
RoleAuth
│
├── config
│   └── SecurityConfig.java
│
├── controller
│   └── TestController.java
│
├── model
│   ├── User.java
│   └── Role.java
│
├── repository
│   └── UserRepository.java
│
├── service
│   └── CustomUserDetailsService.java
│
└── RoleAuthApplication.java
```

---

## ⚙️ Setup Instructions

### 1️⃣ Clone Repository

```
git clone https://github.com/yourusername/RoleAuth.git
cd RoleAuth
```

---

### 2️⃣ Create MySQL Database

Run this command in MySQL:

```
CREATE DATABASE roleauth;
```

---

### 3️⃣ Configure Database

Edit **src/main/resources/application.properties**

```
spring.datasource.url=jdbc:mysql://localhost:3306/roleauth
spring.datasource.username=root
spring.datasource.password=yourpassword

spring.jpa.hibernate.ddl-auto=update
spring.jpa.show-sql=true
```

---

### 4️⃣ Run the Application

Run the main class:

```
RoleAuthApplication.java
```

or using Maven:

```
mvn spring-boot:run
```

---

## 🔑 Insert Sample User

Generate encrypted password:

```
new BCryptPasswordEncoder().encode("12345");
```

Insert user into database:

```
INSERT INTO users (username,password,role)
VALUES ('admin','encryptedpassword','ROLE_ADMIN');
```

---

## 🌐 API Endpoints

| Endpoint           | Method | Access       |
| ------------------ | ------ | ------------ |
| `/public/hello`    | GET    | Public       |
| `/user/dashboard`  | GET    | USER / ADMIN |
| `/admin/dashboard` | GET    | ADMIN        |

---

## 🔐 Authentication

This project uses **Basic Authentication**.

Example credentials:

```
username: admin
password: 12345
```

Test APIs using **Postman** or browser.

---

## 🔄 Security Flow

```
Client Request
      ↓
Spring Security
      ↓
CustomUserDetailsService
      ↓
UserRepository
      ↓
MySQL Database
      ↓
Role Verification
      ↓
API Response
```

---

## 📌 Future Improvements

* JWT Authentication
* Login API
* Register API
* Refresh Tokens
* Swagger API Documentation

---

## 👨‍💻 Author

**Yashwant Sharma**

Java | Spring Boot | Backend Developer

---

⭐ If you like this project, consider **starring the repository**.
