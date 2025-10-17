This is the wiki for this project https://deepwiki.com/Mostafa-Wael-Elsahity/Souq/8.2-api-documentation
# Souq — E-Commerce Marketplace

## Overview  
Souq is a dual-sided e-commerce platform connecting **customers** and **sellers**. Customers can browse products, add to wishlists, place orders, track deliveries, and submit support tickets. Sellers can list products, manage inventory, apply discounts, and fulfill orders.

## Features  
- Product catalog with search & filters  
- Inventory tracking & pricing  
- Promotional discount system  
- Order lifecycle & delivery tracking  
- Wishlist & shopping cart  
- Ticket-based customer support  
- Dual credential authentication (email/username)  

## Architecture & Tech Stack  
- **Spring Boot 3.3.2** / **Java 22**  
- Layered architecture: Controller → Service → Mapper → Repository → Entity  
- **Spring Data JPA** + **PostgreSQL** for persistence  
- **MapStruct** for DTO ↔ Entity mapping  
- **Swagger / OpenAPI** for API documentation  
- **Lombok**, **Bean Validation**, and exception handling  

## Configuration  
- DB URL: `jdbc:postgresql://localhost:5432/souq`  
- Default DDL: `create-drop` (development mode) – change in production  
- Swagger UI endpoint: `/api/swagger-ui.html`  
- OpenAPI spec: `/api/v3/api-docs`  

## Getting Started  
1. Clone the repo  
2. Set up PostgreSQL with matching credentials  
3. Update `application.properties` as needed  
4. Build & run via Maven:  
   ```bash
   mvn clean install
   mvn spring-boot:run
