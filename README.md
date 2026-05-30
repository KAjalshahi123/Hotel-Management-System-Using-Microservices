🏨 Hotel Management System (Microservices)
A scalable, distributed Hotel Management System built using Spring Boot and Microservices architecture. This project demonstrates how independent services communicate and function as a single unit.

🏗️ System Architecture & Data Flow
This project follows a decoupled architecture where each service handles its own domain logic and database.

Code snippet
graph TD
    Client((Client)) --> Gateway[API Gateway]
    Gateway --> Eureka[Service Registry - Eureka]
    Gateway --> HotelSvc[Hotel Service]
    Gateway --> RatingSvc[Rating Service]
    Gateway --> UserSvc[User Service]
    
    UserSvc -.-> |Feigns/REST| RatingSvc
    HotelSvc -.-> |Feigns/REST| RatingSvc
Note: To render the diagram above, you can copy the code block into the Mermaid Live Editor. You can also create a custom diagram using tools like Lucidchart or Draw.io and add the image link here.

🛠️ Tech Stack
Framework: Java 17+, Spring Boot 3.x

Service Discovery: Netflix Eureka Server

API Gateway: Spring Cloud Gateway

Communication: REST APIs & Feign Clients

Database: MySQL / PostgreSQL

Build Tool: Maven

📂 Project Structure
Plaintext
microservice/
├── ServiceRegister/     # Eureka Discovery Server
├── API-Gateway/         # Centralized Request Routing
├── UserService/         # User management logic
├── HotelService/        # Hotel details & management
└── RatingService/       # Rating & feedback processing
🚀 Key Features
Service Isolation: Each microservice manages its own database, ensuring high cohesion and low coupling.

Service Discovery: Automated service registration and discovery using Netflix Eureka.

Centralized Routing: API Gateway provides a single entry point for all client requests.

Resilience: Designed for scalability and ease of maintenance.

⚙️ How to Run Locally
Clone the repository:

Bash
git clone https://github.com/KAjalshahi123/Hotel-Management-System-Using-Microservices.git
2.  **Start the Service Registry:** Navigate to `ServiceRegister` and run `mvn spring-boot:run`.
3.  **Start Microservices:** Run each service (`UserService`, `HotelService`, `RatingService`) independently.
4.  **Access Gateway:** Use the API Gateway port to interact with the endpoints.

---

## 🤝 Contribution
Contributions are what make the open-source community such an amazing place to learn, inspire, and create. Any contributions you make are greatly appreciated!

---

### Pro-Tips for your GitHub profile:
1.  **Add a `.gitignore`:** Before pushing, create a file named `.gitignore` in your `microservice` folder and add these lines to it so that temporary files don't clutter your repo:
    ```text
    .idea/
    target/
    *.log
    .DS_Store
