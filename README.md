# Spring Security Demo API

A comprehensive REST API demonstrating Spring Security with JWT authentication, PostgreSQL integration, and Docker containerization.

## 🚀 Getting Started

### Prerequisites
- Docker and Docker Compose
- Java 17+
- Maven

### Running the Application

```bash
docker-compose up --build
```

The application will be available at `http://localhost:8090`

**Database Connection:**
- Host: localhost
- Port: 5433
- Database: DemoDB
- Username: postgres
- Password: secret123

---

## 📋 API Endpoints

### 1. Authentication Endpoints

#### Register New User
- **Endpoint:** `POST /register`
- **Description:** Create a new user account
- **Auth Required:** No
- **Content-Type:** application/json

**Request Body:**
```json
{
  "username": "johndoe",
  "password": "password123"
}
```

**Response (201 Created):**
```json
{
  "id": 1,
  "username": "johndoe",
  "password": "$2a$10$..." // BCrypt encoded password
}
```

---

#### Login
- **Endpoint:** `POST /login`
- **Description:** Authenticate user and receive JWT token
- **Auth Required:** No
- **Content-Type:** application/json

**Request Body:**
```json
{
  "username": "johndoe",
  "password": "password123"
}
```

**Response (200 OK):**
```
eyJhbGciOiJIUzI1NiIsInR5cCI6IkpXVCJ9.eyJzdWIiOiJqb2huZG9lIiwiaWF0IjoxNjc0NTc3NzY4fQ...
```

**Error Response (401):**
```
Login Failed
```

---

### 2. Product Endpoints

#### Get All Products
- **Endpoint:** `GET /api/products`
- **Description:** Retrieve all available products
- **Auth Required:** Yes
- **Method:** GET

**Response (200 OK):**
```json
[
  {
    "id": 1,
    "name": "Laptop",
    "description": "High-performance laptop",
    "brand": "Dell",
    "price": 999.99,
    "category": "Electronics",
    "releaseDate": "2025-01-15",
    "productAvailable": true,
    "stockQuantity": 50,
    "imageName": "laptop.jpg",
    "imageType": "image/jpeg",
    "imageData": null
  },
  {
    "id": 2,
    "name": "Mouse",
    "description": "Wireless mouse",
    "brand": "Logitech",
    "price": 29.99,
    "category": "Accessories",
    "releaseDate": "2025-02-01",
    "productAvailable": true,
    "stockQuantity": 200,
    "imageName": "mouse.jpg",
    "imageType": "image/jpeg",
    "imageData": null
  }
]
```

---

#### Get Product by ID
- **Endpoint:** `GET /api/product/{id}`
- **Description:** Retrieve a specific product by ID
- **Auth Required:** Yes
- **Path Parameters:**
  - `id` (integer): Product ID

**Response (200 OK):**
```json
{
  "id": 1,
  "name": "Laptop",
  "description": "High-performance laptop",
  "brand": "Dell",
  "price": 999.99,
  "category": "Electronics",
  "releaseDate": "2025-01-15",
  "productAvailable": true,
  "stockQuantity": 50,
  "imageName": "laptop.jpg",
  "imageType": "image/jpeg",
  "imageData": null
}
```

**Error Response (404 Not Found):**
```
Not Found
```

---

#### Add New Product
- **Endpoint:** `POST /api/product`
- **Description:** Create a new product with image upload
- **Auth Required:** Yes
- **Content-Type:** multipart/form-data

**Request Parameters:**
- `product` (JSON): Product details
- `image` (File): Product image file

**Request Body Example:**
```
product: {
  "id": 3,
  "name": "Keyboard",
  "description": "Mechanical keyboard",
  "brand": "Corsair",
  "price": 149.99,
  "category": "Accessories",
  "releaseDate": "2025-02-10",
  "productAvailable": true,
  "stockQuantity": 100
}
image: [binary file data]
```

**Response (201 Created):**
```json
{
  "id": 3,
  "name": "Keyboard",
  "description": "Mechanical keyboard",
  "brand": "Corsair",
  "price": 149.99,
  "category": "Accessories",
  "releaseDate": "2025-02-10",
  "productAvailable": true,
  "stockQuantity": 100,
  "imageName": "keyboard.jpg",
  "imageType": "image/jpeg",
  "imageData": "[binary data]"
}
```

---

#### Update Product
- **Endpoint:** `PUT /api/product/{id}`
- **Description:** Update an existing product
- **Auth Required:** Yes
- **Content-Type:** multipart/form-data
- **Path Parameters:**
  - `id` (integer): Product ID

**Request Parameters:**
- `product` (JSON): Updated product details
- `image` (File): Updated product image file

**Request Body Example:**
```
product: {
  "id": 1,
  "name": "Laptop Pro",
  "description": "High-performance laptop with upgraded specs",
  "brand": "Dell",
  "price": 1299.99,
  "category": "Electronics",
  "releaseDate": "2025-01-15",
  "productAvailable": true,
  "stockQuantity": 75
}
image: [binary file data]
```

**Response (200 OK):**
```
Updated
```

---

#### Delete Product
- **Endpoint:** `DELETE /api/product/{id}`
- **Description:** Delete a product by ID
- **Auth Required:** Yes
- **Path Parameters:**
  - `id` (integer): Product ID

**Response (200 OK):**
```
Deleted
```

---

#### Search Products
- **Endpoint:** `GET /api/product/search`
- **Description:** Search products by keyword
- **Auth Required:** Yes
- **Query Parameters:**
  - `keyword` (string): Search term

**Example Request:**
```
GET /api/product/search?keyword=laptop
```

**Response (200 OK):**
```json
[
  {
    "id": 1,
    "name": "Laptop",
    "description": "High-performance laptop",
    "brand": "Dell",
    "price": 999.99,
    "category": "Electronics",
    "releaseDate": "2025-01-15",
    "productAvailable": true,
    "stockQuantity": 50,
    "imageName": "laptop.jpg",
    "imageType": "image/jpeg",
    "imageData": null
  }
]
```

---

### 3. Order Endpoints

#### Place Order
- **Endpoint:** `POST /api/orders/place`
- **Description:** Create a new order with multiple items
- **Auth Required:** Yes
- **Content-Type:** application/json

**Request Body:**
```json
{
  "customerName": "John Doe",
  "email": "john@example.com",
  "items": [
    {
      "productId": 1,
      "quantity": 2
    },
    {
      "productId": 2,
      "quantity": 5
    }
  ]
}
```

**Response (201 Created):**
```json
{
  "orderId": "ORD-2025-001",
  "customerName": "John Doe",
  "email": "john@example.com",
  "status": "CONFIRMED",
  "orderDate": "2025-03-24",
  "items": [
    {
      "productName": "Laptop",
      "quantity": 2,
      "totalPrice": 1999.98
    },
    {
      "productName": "Mouse",
      "quantity": 5,
      "totalPrice": 149.95
    }
  ]
}
```

---

#### Get All Orders
- **Endpoint:** `GET /api/orders`
- **Description:** Retrieve all orders
- **Auth Required:** Yes
- **Method:** GET

**Response (200 OK):**
```json
[
  {
    "orderId": "ORD-2025-001",
    "customerName": "John Doe",
    "email": "john@example.com",
    "status": "CONFIRMED",
    "orderDate": "2025-03-24",
    "items": [
      {
        "productName": "Laptop",
        "quantity": 2,
        "totalPrice": 1999.98
      },
      {
        "productName": "Mouse",
        "quantity": 5,
        "totalPrice": 149.95
      }
    ]
  },
  {
    "orderId": "ORD-2025-002",
    "customerName": "Jane Smith",
    "email": "jane@example.com",
    "status": "PENDING",
    "orderDate": "2025-03-23",
    "items": [
      {
        "productName": "Keyboard",
        "quantity": 1,
        "totalPrice": 149.99
      }
    ]
  }
]
```

---

### 4. Student Endpoints

#### Get CSRF Token
- **Endpoint:** `GET /csrf-token`
- **Description:** Retrieve CSRF token for form submissions
- **Auth Required:** No

**Response (200 OK):**
```json
{
  "headerName": "X-CSRF-TOKEN",
  "parameterName": "_csrf",
  "token": "a1b2c3d4e5f6g7h8i9j0k1l2m3n4o5p6"
}
```

---

#### Get All Students
- **Endpoint:** `GET /students`
- **Description:** Retrieve all students
- **Auth Required:** No

**Response (200 OK):**
```json
[
  {
    "id": 1,
    "name": "Navin",
    "tech": "Java"
  }
]
```

---

#### Add Student
- **Endpoint:** `POST /students`
- **Description:** Add a new student
- **Auth Required:** No
- **Content-Type:** application/json

**Request Body:**
```json
{
  "id": 2,
  "name": "Priya",
  "tech": "Python"
}
```

**Response (200 OK):**
```
(No response body)
```

---

### 5. General Endpoints

#### Hello
- **Endpoint:** `GET /hello`
- **Description:** Simple greeting endpoint
- **Auth Required:** No

**Response (200 OK):**
```
hello world
```

---

#### About
- **Endpoint:** `GET /about`
- **Description:** Application info endpoint
- **Auth Required:** No

**Response (200 OK):**
```
Telusko
```

---

## 🔐 Authentication

This API uses JWT (JSON Web Token) for authentication. 

**Steps to authenticate:**

1. **Register a new user:**
```bash
curl -X POST http://localhost:8090/register \
  -H "Content-Type: application/json" \
  -d '{"username":"johndoe","password":"password123"}'
```

2. **Login to get JWT token:**
```bash
curl -X POST http://localhost:8090/login \
  -H "Content-Type: application/json" \
  -d '{"username":"johndoe","password":"password123"}'
```

3. **Use the token in subsequent requests:**
```bash
curl -X GET http://localhost:8090/api/products \
  -H "Authorization: Bearer YOUR_JWT_TOKEN"
```

---

## 🛠️ Sample cURL Commands

### Register
```bash
curl -X POST http://localhost:8090/register \
  -H "Content-Type: application/json" \
  -d '{
    "username": "testuser",
    "password": "testpass123"
  }'
```

### Login
```bash
curl -X POST http://localhost:8090/login \
  -H "Content-Type: application/json" \
  -d '{
    "username": "testuser",
    "password": "testpass123"
  }'
```

### Get All Products
```bash
curl -X GET http://localhost:8090/api/products \
  -H "Authorization: Bearer eyJhbGciOiJIUzI1NiIsInR5cCI6IkpXVCJ9..."
```

### Get Product by ID
```bash
curl -X GET http://localhost:8090/api/product/1 \
  -H "Authorization: Bearer eyJhbGciOiJIUzI1NiIsInR5cCI6IkpXVCJ9..."
```

### Add Product (with Image Upload)
```bash
# Create a temporary JSON file with product data
cat > /tmp/product.json << 'EOF'
{
  "id": 3,
  "name": "Keyboard",
  "description": "Mechanical keyboard",
  "brand": "Corsair",
  "price": 149.99,
  "category": "Accessories",
  "releaseDate": "2025-02-10",
  "productAvailable": true,
  "stockQuantity": 100
}
EOF

# Upload product with image
curl -X POST http://localhost:8090/api/product \
  -H "Authorization: Bearer eyJhbGciOiJIUzI1NiIsInR5cCI6IkpXVCJ9..." \
  -F "product=@/tmp/product.json;type=application/json" \
  -F "image=@/path/to/image.jpg"
```

### Search Products
```bash
curl -X GET "http://localhost:8090/api/product/search?keyword=laptop" \
  -H "Authorization: Bearer eyJhbGciOiJIUzI1NiIsInR5cCI6IkpXVCJ9..."
```

### Place Order
```bash
curl -X POST http://localhost:8090/api/orders/place \
  -H "Authorization: Bearer eyJhbGciOiJIUzI1NiIsInR5cCI6IkpXVCJ9..." \
  -H "Content-Type: application/json" \
  -d '{
    "customerName": "John Doe",
    "email": "john@example.com",
    "items": [
      {"productId": 1, "quantity": 2},
      {"productId": 2, "quantity": 3}
    ]
  }'
```

### Get All Orders
```bash
curl -X GET http://localhost:8090/api/orders \
  -H "Authorization: Bearer eyJhbGciOiJIUzI1NiIsInR5cCI6IkpXVCJ9..."
```

### Add Student
```bash
curl -X POST http://localhost:8090/students \
  -H "Content-Type: application/json" \
  -d '{
    "id": 2,
    "name": "John",
    "tech": "Spring Boot"
  }'
```

---

## 📊 Data Models

### User Model
```json
{
  "id": 1,
  "username": "johndoe",
  "password": "encrypted_password"
}
```

### Product Model
```json
{
  "id": 1,
  "name": "Laptop",
  "description": "High-performance laptop",
  "brand": "Dell",
  "price": 999.99,
  "category": "Electronics",
  "releaseDate": "2025-01-15",
  "productAvailable": true,
  "stockQuantity": 50,
  "imageName": "laptop.jpg",
  "imageType": "image/jpeg",
  "imageData": "[binary data]"
}
```

### Order Model
```json
{
  "orderId": "ORD-2025-001",
  "customerName": "John Doe",
  "email": "john@example.com",
  "status": "CONFIRMED",
  "orderDate": "2025-03-24",
  "items": [
    {
      "productName": "Laptop",
      "quantity": 2,
      "totalPrice": 1999.98
    }
  ]
}
```

### Student Model
```json
{
  "id": 1,
  "name": "Navin",
  "tech": "Java"
}
```

---

## 🔒 Security Features

- **JWT Authentication:** Secure token-based authentication
- **CSRF Protection:** Enabled with strict SameSite cookie policy
- **Password Encryption:** BCrypt password hashing
- **CORS Support:** Enabled for cross-origin requests
- **PostgreSQL Integration:** Secure database connection

---

## 📝 Environment Configuration

### Database Configuration
```properties
spring.datasource.url=jdbc:postgresql://postgres:5432/DemoDB
spring.datasource.username=postgres
spring.datasource.password=secret123
```

### JPA/Hibernate Configuration
```properties
spring.jpa.show-sql=true
spring.jpa.hibernate.ddl-auto=update
spring.jpa.properties.hibernate.dialect=org.hibernate.dialect.PostgreSQLDialect
```

### Multipart File Upload Configuration
```properties
spring.servlet.multipart.max-file-size=10MB
spring.servlet.multipart.max-request-size=10MB
spring.servlet.multipart.enabled=true
```

---

## 🐛 Common Issues & Solutions

### 1. Connection Refused on Port 5433
**Issue:** Cannot connect to PostgreSQL
**Solution:** Ensure Docker containers are running:
```bash
docker-compose ps
docker-compose logs postgres
```

### 2. JWT Token Invalid
**Issue:** "Invalid token" error
**Solution:** Make sure to include the token in the Authorization header:
```
Authorization: Bearer <YOUR_TOKEN>
```

### 3. Product Image Upload Fails
**Issue:** Image upload returns error `Content-Type 'application/octet-stream' is not supported`
**Solution:** Ensure:
- Use multipart/form-data content type (use `-F` flag with curl, not `-d`)
- Specify the correct content type for the JSON part: `-F "product=@file.json;type=application/json"`
- Include both `product` and `image` parts in the request
- File size is under 10MB (configured limit)

**Correct cURL format:**
```bash
curl -X POST http://localhost:8090/api/product \
  -H "Authorization: Bearer YOUR_TOKEN" \
  -F "product=@product.json;type=application/json" \
  -F "image=@image.jpg"
```

**INCORRECT (will fail):**
```bash
# DON'T use -d or -H "Content-Type: application/json"
curl -X POST http://localhost:8090/api/product \
  -H "Content-Type: application/json" \
  -d @product.json
```

---

## 📦 Technology Stack

- **Framework:** Spring Boot 3.x
- **Security:** Spring Security with JWT
- **Database:** PostgreSQL
- **ORM:** Hibernate/JPA
- **Build Tool:** Maven
- **Containerization:** Docker & Docker Compose
- **Language:** Java 17+

---

## 📞 Support

For issues or questions, please refer to the project documentation or create an issue in the repository.

---

**Last Updated:** March 24, 2025




