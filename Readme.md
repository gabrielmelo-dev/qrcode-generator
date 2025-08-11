# 📝 QR Code Generator API - Spring Boot

## 📌 About Project

A REST API developed with **Spring Boot** for generating QR Codes. The API receives a payload with the text you want to encode, generates the QR Code image, stores it in **MinIO** (object storage), and returns a URL for access.

## 🚀 Used Technologies

- **Java 21**
- **Spring Boot 3**
- **MinIO (Object Storage)**
- **Zxing (QR Code Gen)**
- **Docker & Docker Compose**
- **Gradle Kotlin DSL**
- **Swagger/OpenAPI**

## 🔧 How To Run this Project

## Prerequisites

- **Java 21+**
- **Docker & Docker Compose**
- **Gradle (optional, since wrapper is included)**

### Steps to run

```bash

# Clone the repository
git clone https://github.com/seu-usuario/qrcode-generator.git
cd qrcode-generator

# Run with Docker Compose (starts MinIO + API)
docker-compose up --build

# OR run locally without Docker
./gradlew bootRun

```

The API is running at: `http://localhost:8080`
The MinIO server is running at: `http://localhost:9000`

## ⚙️ Environment Variables

The project includes a .env file with default values for local development.
Adjust them according to your own credentials.

## 📂 Folder structure

```
├── src/main/java/com/gmelo/qrcode/generator
│   ├── controller        # API Endpoint
│   ├── dto               # DTOs for request and response
│   ├── infrastructure    # Adapters for MinIO storage
│   ├── ports             # Ports (interfaces) for application services
│   ├── service           # Business rules
│
├── src/test        # Integration and unit tests
├── docker-compose.yml    # Container setup for API + MinIO
├── Dockerfile    
```

## 🛠️ Main Endpoints

### QR Code Gen

- `POST /api/qrcode` - Generate a QR Code

## 🐝 API Docs (Swagger)

You can access the **Swagger** API documentation at:

```
http://localhost:8080/swagger-ui/index.html
```

## 🌍 License

This project is under **MIT License**.

---

Made with ❤️ by [Gabriel M.](https://github.com/gabrielmelo-dev) 🚀
