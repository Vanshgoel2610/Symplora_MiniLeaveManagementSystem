Mini Leave Management System

This is a Spring Boot based Leave Management System built as part of the assignment. It provides APIs for adding employees, applying for leaves, approving/rejecting requests, and tracking leave balances.

Features

Add employees with details (Name, Email, Department, Joining Date).

Apply for leave with validation (leave balance, dates, overlaps).

Approve/Reject leave requests by HR/Admin.

Fetch leave balance for each employee.

Handles multiple edge cases for robust functioning.

Setup Instructions
Prerequisites

Java 21+

Maven 3+

Spring Boot 3+
MySQL (for DB)

Steps to Run Locally

Clone the repository:

git clone <repo-url>
cd leave-management-system


Configure database in application.properties (example using H2):

spring.datasource.url=jdbc:h2:mem:testdb
spring.datasource.driverClassName=org.h2.Driver
spring.datasource.username=sa
spring.datasource.password=password
spring.jpa.hibernate.ddl-auto=update
spring.jpa.show-sql=true


Build and run the project:

mvn spring-boot:run


The app will be available at:

http://localhost:8080

API Endpoints
Employee APIs

POST /employees → Add a new employee

GET /employees/{id} → Get employee details

DELETE /employees/{id} → Delete employee

Leave APIs

POST /leave/{empId} → Apply for leave

PUT /leave/approve/{leaveId} → Approve leave

PUT /leave/reject/{leaveId} → Reject leave

GET /leave/balance/{empId} → Fetch leave balance

Edge Cases Handled

Applying for leave before joining date.

Applying for more days than available balance.

Overlapping leave requests for the same employee.

Employee not found.

Invalid dates (e.g., end date before start date).

Prevent double approval/rejection of already processed leave.

Assumptions

Each employee starts with a fixed number of annual leaves (e.g., 20).

Leaves can only be applied in full days (no half-day leaves).

Only HR/Admin can approve or reject leave requests.

Weekends and holidays are not considered in this MVP version.

Scaling Considerations (50 → 500 Employees)

Database: Indexing, read replicas, cloud-hosted DB (AWS RDS, PostgreSQL).

Backend: Load balancing, containerization (Docker/Kubernetes), caching (Redis).

Frontend/API: Pagination, filtering, CDN for faster delivery.

Monitoring: Prometheus, Grafana, ELK for centralized logging.

Future-proofing: Microservices design and message queues (Kafka/RabbitMQ).

Potential Improvements :

Implement authentication & role-based access with Spring Security.

Add support for half-day leaves and holidays/weekends.

Provide a UI (React/Angular) for HR and employees.

Integrate email/SMS notifications for leave approvals.


High-Level Design :

Frontend → React/Angular (optional for MVP).

Backend → Spring Boot REST APIs.

Database → PostgreSQL/MySQL (H2 for development).

Architecture → Layered (Controller → Service → Repository → DB).
