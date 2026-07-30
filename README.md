# Car Management Web Application 🚗

This is a complete, full-stack MVC web application designed to manage a car inventory system. It allows users to perform standard CRUD (Create, Read, Update, Delete) operations through a clean, server-side rendered user interface. 

The application utilizes Spring Boot for the backend architecture, seamlessly integrating with a relational database to handle persistent data storage, while Thymeleaf powers the dynamic HTML front-end.

## 🛠️ Tech Stack & Tools
* **Backend:** Java, Spring Boot, Spring Web MVC
* **Frontend:** HTML5, Thymeleaf 
* **Database Management:** Spring Data JPA, Hibernate, SQL
* **Build Tool:** Maven 
* **IDE:** Eclipse

## ✨ Features
* **Create:** Add new cars to the database with details like Brand, Color, and Price.
* **Read:** View a formatted table of all cars currently in the database.
* **Update:** Select a specific car and dynamically load its data into an editable form to make changes.
* **Delete:** Permanently remove a car from the database by its ID.
* **Error Handling:** Safe URL routing and form validation that prevents crashes if a requested Car ID does not exist.

## 🚀 How to Run
1. Clone this repository to your local machine.
2. Open the project in your preferred IDE (e.g., Eclipse).
3. Ensure your local database is running and update the `application.properties` file with your specific database URL, username, and password.
4. Run the Spring Boot application as a Java Application.
5. Open your web browser and navigate to `http://localhost:8080/Retrive`.
