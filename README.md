# Factorial Calculator – Spring Boot

## 📌 Project Description

The **Factorial Calculator** is a web application developed using Java and Spring Boot. It calculates the factorial of a given number through a REST API and displays the result on a simple HTML frontend.

The project follows a layered architecture using Controller, Service, and DTO classes.

## 🚀 Features

- Calculate factorial of a number.
- REST API using Spring Boot.
- Separate Controller and Service layers.
- Request and Response DTOs.
- HTML, CSS, and JavaScript frontend.
- Frontend and backend integration using JavaScript Fetch API.
- Input validation (0 to 20).

## 🛠️ Technologies Used

- Java
- Spring Boot
- Spring Web
- HTML
- CSS
- JavaScript
- Maven
- Git and GitHub
- Thunder Client

## 📂 Project Structure

```text
factorial/
│
├── src/
│   └── main/
│       ├── java/
│       │   └── com/example/factorial/
│       │       ├── controller/
│       │       │   └── FactorialController.java
│       │       ├── service/
│       │       │   └── FactorialService.java
│       │       ├── dto/
│       │       │   ├── FactorialRequest.java
│       │       │   └── FactorialResponse.java
│       │       └── FactorialApplication.java
│       │
│       └── resources/
│           └── static/
│               └── index.html
│
├── pom.xml
└── README.md
```

## ⚙️ How to Run the Project

### 1. Clone the repository

```bash
git clone https://github.com/Swathi1530/Factorial-SpringBoot.git
```

### 2. Open the project

```bash
cd Factorial-SpringBoot
```

### 3. Run the application

```bash
mvn spring-boot:run
```

### 4. Open the frontend

Open the following URL in your browser:

```text
http://localhost:8080/index.html
```

## 🔗 API Details

| Property | Value |
|---|---|
| API Endpoint | `/api/factorial` |
| HTTP Method | POST |
| Content Type | application/json |
| Input | Number |
| Output | Factorial result |

### Sample Request

```json
{
  "number": 5
}
```

### Sample Response

```json
{
  "number": 5,
  "factorial": 120
}
```

## 🧮 Example

Factorial of 5:

```text
5! = 5 × 4 × 3 × 2 × 1
   = 120
```

## 🏗️ Architecture

- **Controller:** Handles incoming HTTP requests and validates input.
- **Service:** Contains the factorial calculation logic.
- **DTO:** Transfers request and response data.
- **Frontend:** Provides a user interface to enter numbers and display results.

## 👩‍💻 Developer

**Swathi Bogireddy**

GitHub: https://github.com/Swathi1530

## 📄 License

This project is created for learning and educational purposes.
