#  Product Management System

A simple and efficient **Product Management System** built using **Spring Boot**, **Spring Data JPA**, **Hibernate**, and **MySQL**.  
This project performs all **CRUD operations** and also allows fetching a **single product by its ID**.  
All APIs are tested using **Postman**.

---

##  Features
- Create Product
- Get All Products
- Get Product by ID
- Update Product
- Delete Product
- RESTful API Architecture
- Layered structure (Controller → Service → Repository)

---

##  Tech Stack
- Java
- Spring Boot
- Spring Web
- Spring Data JPA
- Hibernate
- MySQL
- Maven
- Postman (API testing)

---

##  Project Structure


```text
pom.xml
src/
 └── main/
    ├── java/
    │     └── com.harsh.ProductManagementSystem/
    │            ├── Controller/
    │            ├── Service/
    │            ├── Repo/
    │            └── Entity/
    └── resources/
          ├── static/
          ├── templates/
          └── application.properties

```

## Database Configuration

Add the following in **application.properties**:

- spring.application.name=ProductManagementSystem

- server.port=8080

#JPA Property
- spring.jpa.database=mysql
- spring.jpa.hibernate.ddl-auto=update
- spring.jpa.show-sql=true
- spring.jpa.format-sql=true

#DataBase Property
- spring.datasource.driver-class-name=com.mysql.cj.jdbc.Driver
- spring.datasource.url=jdbc:mysql://localhost:3306/DB_NAME
- spring.datasource.username=DB_USERNAME
- spring.datasource.password=DB_PASSWORD


---

##  API Endpoints

| Method | Endpoint | Description |
|--------|-----------|-------------|
| POST | `/product` | Create a new product |
| GET | `/product` | Get all products |
| GET | `/product/{id}` | Get product by ID |
| PUT | `/product/{id}` | Update product |
| DELETE | `/product/{id}` | Delete product |

---

##  Testing
All API endpoints are tested using **Postman** to ensure correct functionality.

---

##  How to Run
1. Clone the repository
2. Open the project in IntelliJ / Eclipse
3. Configure your MySQL database
4. Update the `application.properties` file
5. Run the Spring Boot application
6. Test the APIs using Postman

---

## Summary
This project is a complete backend CRUD application built with **Spring Boot and MySQL**, ideal for learning backend development and REST API handling.

