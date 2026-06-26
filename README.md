# StrongAuth Authentication System: Spring Boot & React

This project provides a comprehensive, secure authentication system built with **Spring Boot** (backend) and **React** (frontend). It demonstrates modern industry standards for managing user accounts, sessions, and security.

## 🚀 Project Overview
This application enables users to register, log in, and manage their sessions securely. It includes advanced features like **Email OTP verification**, **Password reset functionality**, and **JWT-based authentication**.

## 🛠 Tech Stack
*   **Backend:** Java, Spring Boot 3.4.4, Spring Security, Spring Data JPA, JavaMailSender
*   **Frontend:** ReactJS, Bootstrap 5, Vite
*   **Database:** MySQL
*   **Security:** JSON Web Tokens (JWT)

## ✨ Key Features
*   **Secure Authentication:** JWT token-based login stored in secure cookies.
*   **Account Verification:** Email-based OTP verification using JavaMail during registration.
*   **Password Management:** Secure "Forgot Password" flow with OTP recovery.
*   **Protected Routes:** Role-based access control preventing unauthorized access to private UI components.
*   **Responsive UI:** Modern design built with Bootstrap 5.

## 🔑 API Endpoints
| Method | Endpoint | Description |
| :--- | :--- | :--- |
| POST | `/register` | Register a new user and trigger verification email |
| POST | `/verify-otp` | Verify the account using the OTP code |
| POST | `/login` | Authenticate user and issue JWT token |
| POST | `/reset-password` | Initiate password reset process |
| POST | `/update-password` | Finalize password reset with OTP |

## 🏗 Getting Started

### Prerequisites
*   JDK 21 or later
*   Node.js & npm
*   MySQL Server
*   An IDE (IntelliJ IDEA for Spring Boot, WebStorm/VS Code for React)

### Backend Setup (Spring Boot)
1.  Open the project in your IDE.
2.  Configure your MySQL database details in `application.properties`.
3.  Run the application using the Spring Boot runner.

### Frontend Setup (React)
1.  Navigate to the `client` folder.
2.  Install dependencies: `npm install`
3.  Start the development server: `npm run dev`
