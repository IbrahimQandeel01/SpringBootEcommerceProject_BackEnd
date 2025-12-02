- Created by **Ibrahim Qandeel**.
- My **protfolio** : https://ibrahim-dev-portfolio.netlify.app
- My **linkedIn** : https://www.linkedin.com/in/ibrahimqandeel

# Spring Boot eCommerce Project

A minimal eCommerce REST API built with Spring Boot 3, featuring JWT cookie-based authentication, role-based access (USER, SELLER, ADMIN), product & category management, cart, orders, and address handling. Uses an in‑memory H2 database by default for easy local start.

## Tech Stack
- Java , Spring Boot 3
- Spring Web, Spring Data JPA, Validation
- Spring Security + JWT (jjwt)
- H2 (default) MySQL (optional (just uncomment in application.properties))
- ModelMapper, Lombok
- OpenAPI / Swagger UI (springdoc)

## Main Features
- User signup / signin with JWT stored in HttpOnly cookie
- Roles: USER, SELLER, ADMIN (affect admin/seller endpoints)
- CRUD: Categories, Products (image update supported)
- Product search & pagination (pageNumber, pageSize, sortBy, sortDir)
- Cart operations (add, update quantity, remove) per logged-in user
- Place orders with status updates (admin / seller)
- Manage user addresses
- OpenAPI documentation & Bearer auth scheme configured

## Quick Start (H2)
1. Clone/download the project.
2. Set environment variable for JWT secret (Windows CMD example):
```
set JWT_SECRET_KEY=your_very_secret_key_value
```
3. Run the app:
```
mvnw.cmd spring-boot:run
```
4. App starts on: http://localhost:9090
5. Swagger UI :
    - http://localhost:9090/swagger-ui/index.html

## Switching to MySQL (Optional)
Uncomment the H2 section in `src/main/resources/application.properties` and provide:
```
spring.datasource.url=jdbc:mysql://localhost:3306/sb_ecom_db?createDatabaseIfNotExist=true
spring.datasource.username=root
spring.datasource.password=${DATABASE_PASSWORD}
spring.datasource.driver-class-name=com.mysql.cj.jdbc.Driver
```
```
Also ensure you have the MySQL Uncomment the connector dependency in `pom.xml`:
```

## Environment Variables
- JWT_SECRET_KEY (required): secret for signing tokens
- (Optional) DATABASE_PASSWORD if using MySQL with placeholder in properties

## Authentication Flow (Cookie Based)
- POST /api/auth/signup -> create user
- POST /api/auth/signin -> sets JWT cookie, returns user info
- GET  /api/auth/user -> current authenticated user info
- POST /api/auth/signout -> clears JWT cookie
  The JWT is returned as an HttpOnly cookie; send subsequent requests with that cookie.

## Common Public Endpoints
- you can explore all endpoints in Swagger UI.
- just hit to http://localhost:9090/swagger-ui/index.html URL.

## Swagger Security
Use the Authorize button (Bearer) with a token if you adapt endpoints to header-based auth. Currently JWT is set on cookie automatically at signin.
- how to get token: signin endpoint response cookie.

## Notes / Next Steps
- Consider moving from cookie JWT to header JWT for easier Swagger try-out.

### please contact me on LinkedIn if you have any suggestions : https://www.linkedin.com/in/ibrahimqandeel

Enjoy exploring the API!
