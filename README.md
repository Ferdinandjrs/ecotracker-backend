# ecotracker-backend

EcoTracker Web – Backend

A simple Spring Boot REST API that powers the EcoTracker Web project.
The backend processes user input related to daily activities (transportation, energy, and food), calculates the corresponding carbon footprint, and provides structured data for the frontend to visualize.

🚀 Features

User input endpoints:

1. Transportation (car, bus, bike)
2. Energy consumption (electricity in kWh)
3. Food intake (meat, vegetables, etc.)
4. Carbon footprint calculation engine
5. REST API to store and fetch activity history
6. JSON-based responses for easy frontend integration

Designed with Spring Boot + MySQL

🛠️ Tech Stack

Backend: Spring Boot (Java 17)
Database: PostgreSQL
Build Tool: Maven
REST API: JSON responses



⚙️ Installation & Setup
1. Clone the repository
git clone https://github.com/Ferdinandjrs/ecotracker-backend.git
cd ecotracker-backend

2. Configure Database (MySQL)
Edit src/main/resources/application.properties:

3. Run the Application
   For Windows
   mvn spring-boot:run
