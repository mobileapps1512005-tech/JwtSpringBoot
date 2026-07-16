Spring Boot Security JWT Authentication Project

Overview :

This project demonstrates a complete authentication and authorization system built using **Spring Boot** and follows the MVC (Model-View-Controller) Architecture. The application supports:

* User Registration
* User Login
* JWT Authentication
* Refresh Token Mechanism
* Google OAuth2 Login
* Role-Based Access Control (RBAC)
* Spring Security Integration
* MySQL Database
* REST APIs
* Production-ready Authentication Flow

 Technologies Used

* Java 17
* Spring Boot 3.x
* Spring Security
* Spring Data JPA
* Spring OAuth2 Client
* JWT (JSON Web Token)
* MySQL
* Maven
* Lombok
* Hibernate
* REST API

Features

Authentication

* User Registration using Email and Password.
* User Login using Email and Password.
* JWT Access Token Generation.
* Refresh Token Generation.
* Automatic Token Refresh Support.
* Logout with Token Revocation.

 Authorization

 Role-Based Access Control (RBAC):

  * ADMIN
  * OWNER
  * USER

 OAuth2

* Login with Google.
* Save Google User Details into Database.
* Store:

  * Name
  * Email
  * Profile Picture
  * Provider ID
  * Authentication Provider

 Security

* Spring Security Configuration.
* Password Encryption using BCryptPasswordEncoder.
* Stateless Authentication using JWT.
* Protected API Endpoints.
* Custom Authentication Entry Point.

---

 Project Architecture (MVC)

text
src/main/java/com/example/project
│
├── Controller
│   ├── AuthController
│   ├── UserController
│   └── AdminController
│
├── Service
│   ├── JwtService
│   ├── UserService
│   ├── RefreshTokenService
│   └── OAuth2UserService
│
├── Repository
│   ├── UserRepository
│   └── RefreshTokenRepository
│
├── Entity
│   ├── User
│   └── RefreshToken
│
├── DTO
│   ├── LoginRequest
│   ├── LoginResponse
│   └── RegisterRequest
│
├── Security
│   ├── SecurityConfig
│   ├── JwtFilter
│   ├── JwtAuthenticationEntryPoint
│   └── CustomOAuth2SuccessHandler
│
└── Config
    └── OAuth2Config


Database Tables

Register Table

| Column        | Description         |
| ------------- | ------------------- |
| id            | Primary Key         |
| name          | User Name           |
| email         | User Email          |
| password      | Encrypted Password  |
| phone         | Mobile Number       |
| role          | USER/OWNER/ADMIN    |
| status        | ACTIVE/INACTIVE     |
| provider_id   | Google Provider ID  |
| auth_provider | LOCAL/GOOGLE        |
| picture       | Profile Picture URL |
| created_at    | Creation Timestamp  |

 Refresh Token Table

| Column      | Description     |
| ----------- | --------------- |
| id          | Primary Key     |
| token       | Refresh Token   |
| expiry_date | Expiration Time |
| revoked     | Boolean         |
| user_id     | Foreign Key     |

---

Authentication Flow

Email Login

text
Register
   ↓
Login
   ↓
Generate Access Token
   ↓
Generate Refresh Token
   ↓
Access Protected APIs
   ↓
Refresh Token API
   ↓
Generate New Access Token


 Google OAuth2 Flow

text
User Clicks Google Login
           ↓
Google Authentication
           ↓
Spring Security OAuth2
           ↓
CustomOAuth2UserService
           ↓
Save User in Database
           ↓
Generate JWT Token
           ↓
Redirect to Client

RBAC Flow

text
ADMIN
   ├── Manage Users
   ├── Delete Users
   └── Access Admin APIs

OWNER
   ├── Manage Properties
   └── Access Owner APIs

USER
   └── Access User APIs

API Endpoints

| Method | Endpoint                     | Description               |
| ------ | ---------------------------- | ------------------------- |
| POST   | /register                    | Register User             |
| POST   | /login                       | Login User                |
| POST   | /refreshToken                | Generate New Access Token |
| POST   | /logout                      | Logout User               |
| GET    | /profile                     | Get User Profile          |
| GET    | /admin/**                    | Admin APIs                |
| GET    | /owner/**                    | Owner APIs                |
| GET    | /user/**                     | User APIs                 |
| GET    | /oauth2/authorization/google | Google Login              |



 Dependencies
 
  xml
- spring-boot-starter-web
- spring-boot-starter-security
- spring-boot-starter-data-jpa
- spring-boot-starter-oauth2-client
- mysql-connector-j
- jjwt-api
- jjwt-impl
- jjwt-jackson
- lombok

Security Configuration

* Stateless Session Management.
* CSRF Disabled for REST APIs.
* JWT Filter Integration.
* OAuth2 Login Configuration.
* Role-Based Endpoint Protection.
* BCrypt Password Encoding.

 JWT Configuration

properties
jwt.secret=your-secret-key
jwt.access.expiration=15m
jwt.refresh.expiration=7d

Running the Application

 Build Project

bash
mvn clean install
Run Application

bash
mvn spring-boot:run

Future Enhancements

* Email Verification
* Forgot Password
* OTP Authentication
* Redis Token Storage
* Docker Support
* Kubernetes Deployment
* Swagger Documentation

Conclusion

This project provides a complete implementation of modern authentication and authorization using Spring Boot. It combines JWT, Refresh Tokens, Google OAuth2, Spring Security, and RBAC while following the MVC architecture, making it suitable for learning and production-level applications.
