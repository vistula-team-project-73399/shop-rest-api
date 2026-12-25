# Shop REST API Integration (Student ID: 73399)

Simple Spring Boot web application demonstrating REST API integration between two independent student services.

## Live Demo & Links
- **Live Application:** https://shop-rest-api-73399.onrender.com
- **REST API Endpoint:** https://shop-rest-api-73399.onrender.com/api/products
- **GitHub Repository:** https://github.com/vistula-team-project-73399/shop-rest-api

### Team Partner
- **Partner Student ID:** 73687
- **Partner Live App:** https://tech-store-73687.onrender.com
- **Partner API:** https://tech-store-73687.onrender.com/api/products

## Tech Stack
- Java 17, Spring Boot, Maven
- H2 Database (local storage)
- Thymeleaf (web UI)
- Docker & Render.com (deployment)

## Features
- Add and delete local products stored in H2 database.
- Expose local products via `GET /api/products` in JSON format (`id`, `name`, `price`, `description`).
- Fetch and display partner products in a separate **External Supplier Products** section.
- Graceful fallback message when the partner API is temporarily unavailable.

## Architecture
```text
[User Browser]
      │
      ▼
[My App (73399)]  ◄──── GET /api/products ────►  [Partner App (73687)]
  Spring Boot                                      Spring Boot
  + H2 Database                                    + REST API
