# Job Searching Portal

A console-based Job Searching Portal built with Java and MySQL.
The system provides complete automation for job searching, job
posting, job applications, resume management, and application
status tracking.

The application follows a role-based architecture with three
types of users: Applicant, Company, and Admin. JDBC is used to
connect the Java application with the MySQL database, while DAO
and Service layers are used to separate database operations
from application logic.

## 🚀 Features

- Role-Based Access Control:
  - Applicant
  - Company
  - Admin

- Applicant Module:
  - Applicant registration and login
  - Search jobs based on designation, location, and minimum salary
  - Apply for available jobs
  - Prevent duplicate applications
  - Upload resume details
  - View submitted applications
  - Track application status
  - Update profile

- Company Module:
  - Company registration and login
  - Post job advertisements
  - View jobs posted by the company
  - View applicants who applied for company jobs
  - View applicant name and email
  - Update application status
  - Manage job advertisements

- Admin Module:
  - Admin login
  - View all registered users
  - View all jobs
  - View all applications
  - View registered companies
  - View registered applicants

- Application Tracking:
  - Applied
  - Shortlisted
  - Selected
  - Rejected

- Resume Management:
  - Store applicant education
  - Store applicant skills
  - Store applicant experience
  - Store applicant projects

- Database Integration:
  - MySQL relational database
  - JDBC connectivity
  - PreparedStatement for database operations
  - DAO-based database access

## 🛠️ Technology Stack

- Language: Java
- Database: MySQL
- Connectivity: JDBC (Java Database Connectivity)
- Architecture: DAO + Service Layer
- Programming Concepts:
  - Object-Oriented Programming
  - Encapsulation
  - Classes and Objects
  - Exception Handling
  - Collections
- Interface: Console / Command Line
- Database Tool: MySQL Workbench
- IDE: Eclipse / IntelliJ IDEA / VS Code

## 🏗️ System Architecture

The project follows a layered architecture:

```text
User Interface
      │
      ▼
   Main.java
      │
      ▼
 Service Layer
      │
      ├── ApplicantService
      ├── CompanyService
      └── AdminService
      │
      ▼
 DAO Layer
      │
      ├── UserDAO
      ├── JobDAO
      ├── ApplicationDAO
      ├── ResumeDAO
      └── AdminDAO
      │
      ▼
 MySQL Database
