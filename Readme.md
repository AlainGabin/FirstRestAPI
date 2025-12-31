# Product Management REST API (Task 2)

This repository contains a Spring Boot REST API for **product management** (CRUD).  
It was built as part of the Spring Framework Apps course (Task 2) and demonstrates a clean layered architecture (**Controller → Service → Repository → Database**) with proper exception handling and an H2 in‑memory database.
 


## Answer (Task 2.G – Why ProductRepository works even if it’s empty?)

`ProductRepository` extends `JpaRepository<Product, Long>`.  
Even though my interface has no methods written inside it, Spring Data JPA provides the implementation automatically.

At runtime, Spring creates a repository **proxy bean** for my interface. That proxy delegates calls like `save()`, `findById()`, `findAll()`, and `deleteById()` to Spring Data’s built-in implementation (internally based on `SimpleJpaRepository`) using the EntityManager.

So the methods exist because they are inherited from `JpaRepository`, and the actual code is generated/provided by Spring Data JPA when the application starts.

---

## Table of Contents
- Project Goals
- Features
- Technologies
- Requirements
- Project Structure
- How to Run
- API Endpoints
- Postman & H2 Console Proof (Screenshots)
- Error Handling
- Git / Commit Guide

---

## Project Goals
- Build a working REST API from scratch using Spring Boot
- Use Spring stereotypes: `@RestController`, `@Service`, `@Repository`, `@Component`
- Implement full CRUD with correct HTTP status codes
- Persist data in an **H2 in‑memory database** using **Spring Data JPA**
- Handle “not found” cases with **404 + JSON message**
- Document and prove the behavior with Postman + H2 Console screenshots

---

## Features
- Create product (POST)
- Read all products (GET)
- Read one product by id (GET)
- Update product by id (PUT)
- Delete product by id (DELETE)
- Error handling for non‑existing ids (GET/PUT/DELETE → 404)

---

## Technologies
- Java (JDK 17+ recommended)
- Spring Boot
- Spring Web
- Spring Data JPA
- H2 Database (in‑memory)
- Maven
- Postman (for API testing)

---

## Requirements
- JDK 17+
- Maven (or use IntelliJ Maven integration)
- IntelliJ IDEA (recommended)
- Postman (recommended) + a web browser (for H2 Console)

---

## Project Structure

### Folder / package layout (your project)
```text
FirstRestAPI
├── Screenshots
├── src
│   ├── main
│   │   ├── java
│   │   │   └── pl.edu.vistula.firstrestapi
│   │   │       ├── product
│   │   │       │   ├── api
│   │   │       │   │   ├── request
│   │   │       │   │   │   ├── ProductRequest
│   │   │       │   │   │   └── UpdateProductRequest
│   │   │       │   │   ├── response
│   │   │       │   │   │   └── ProductResponse
│   │   │       │   │   └── ProductController
│   │   │       │   ├── domain
│   │   │       │   │   └── Product
│   │   │       │   ├── repository
│   │   │       │   │   └── ProductRepository
│   │   │       │   ├── service
│   │   │       │   │   └── ProductService
│   │   │       │   └── support
│   │   │       │       ├── exception
│   │   │       │       │   ├── ProductExceptionHandler
│   │   │       │       │   ├── ProductExceptionSupplier
│   │   │       │       │   └── ProductNotFoundException
│   │   │       │       └── ProductMapper
│   │   │       ├── shared.api.response
│   │   │       │   └── ErrorMessageResponse
│   │   │       └── FirstRestApiApplication
│   │   └── resources
│   │       ├── application.properties
│   │       ├── static
│   │       └── templates
│   └── test
│       └── java
│           └── pl.edu.vistula.firstrestapi
│               └── FirstRestApiApplicationTests
└── pom.xml
```

---

## How to Run

### Option A: Run from IntelliJ
1. Open the project
2. Wait for Maven dependencies to download
3. Run: `FirstRestApiApplication`

### Option B: Run from terminal (Maven)
```bash
mvn clean install
mvn spring-boot:run
```

App runs on:
- `http://localhost:8080`

---

## API Endpoints

| Method | Endpoint | Description |
|---|---|---|
| POST | `/api/v1/products` | Create product |
| GET | `/api/v1/products` | Get all products |
| GET | `/api/v1/products/{id}` | Get product by id |
| PUT | `/api/v1/products/{id}` | Update product |
| DELETE | `/api/v1/products/{id}` | Delete product |

---

## Postman & H2 Console Proof (Screenshots)

All screenshots are stored in the **`Screenshots/`** folder.  
Suggested filenames below match the screenshots you already captured (you can rename your images to these names).

### 1) Create products (POST)
- **POST** `/api/v1/products` → **201 Created**
- Example request:
```json
{
  "name": "Laptop",
  "price": 2500.0
}
```

**Screenshots (Postman + H2 table after insert):**
- `Screenshots/01_post_create_product_201.png`
- `Screenshots/02_h2_after_post_select_from_product.png`

### 2) Read all products (GET)
- **GET** `/api/v1/products` → **200 OK**

**Screenshot:**
- `Screenshots/03_get_all_products_200.png`

### 3) Read one product by id (GET)
- **GET** `/api/v1/products/3` → **200 OK**  
  (example: *Lenovo Laptop*, price **3000.0**)

**Screenshot:**
- `Screenshots/04_get_product_by_id_200.png`

### 4) Update product (PUT)
- **PUT** `/api/v1/products/1` → **200 OK**
- Example request:
```json
{
  "name": "ASUS Zenbook s16",
  "price": 2500.0
}
```

**Screenshots (PUT response + GET after update + H2 table):**
- `Screenshots/05_put_update_product_200.png`
- `Screenshots/06_get_product_1_after_put_200.png`
- `Screenshots/07_h2_after_put_select_from_product.png`

### 5) Delete product (DELETE)
- **DELETE** `/api/v1/products/2` → **204 No Content**

**Screenshots (DELETE response + H2 table after delete + GET id 2 after delete):**
- `Screenshots/08_delete_product_204.png`
- `Screenshots/09_h2_after_delete_select_from_product.png`
- `Screenshots/10_get_deleted_product_404.png`

---

## Error Handling

When a product id does not exist, the API returns **404 Not Found** and a JSON message like:
```json
{
  "message": "Product with id 99999 not found"
}
```

**Screenshots captured:**
- GET non‑existing id (example `99999`) → `Screenshots/11_get_non_existing_id_404.png`
- DELETE non‑existing id (example `99999`) → `Screenshots/12_delete_non_existing_id_404.png`
- PUT non‑existing id (example `9999`) → `Screenshots/13_put_non_existing_id_404.png`

---

## H2 Database Console

H2 Console is available at:
- `http://localhost:8080/console`

From your console view, the database is:
- `jdbc:h2:mem:testdb`

To verify stored rows, run:
```sql
SELECT * FROM PRODUCT;
```

---

## Git / Commit Guide

### Create a `Screenshots` folder in the repo
You already created it. Keep it in the project root so GitHub shows it at the top level:
```text
FirstRestAPI/
  Screenshots/
  src/
  pom.xml
```

### Commit and push (terminal)
```bash
git status
git add .
git commit -m "Add CRUD API + screenshots"
git push
```

### Commit from IntelliJ (UI)
1. Open **Git** tool window → **Commit**
2. Select files (include `README.md` + `Screenshots/`)
3. Write a message (example: `Add CRUD endpoints and documentation`)
4. Commit, then Push

### Should you remove the `test/` folder?
No — keep it. The `src/test` folder is standard in Spring Boot projects and is expected even if you only have the default generated test.

---

## Notes
- Requests and responses were tested with **Postman**.
- Database state was verified using the **H2 Console**.

