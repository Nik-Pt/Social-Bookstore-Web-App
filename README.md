# 📚 Social Bookstore Web App

A Spring Boot web application designed to facilitate a community-driven marketplace for exchanging books. Users can list books they want to give away, request books from others, and receive personalized recommendations based on their preferences.

---

## 🚀 Features

* **User Authentication**: Secure login and registration system using **Spring Security**.
* **Book Management**: Users can post offers for books they own and request books they need.
* **Smart Search**: Implements the **Strategy Design Pattern** to support multiple search criteria (Exact Match, Approximate Match, Genre-based).
* **Recommendation Engine**: A flexible recommendation system (also using the Strategy Pattern) that suggests books based on favorite authors, categories, or recent activity.
* **User Profiles**: dedicated dashboards for users to manage their offers, requests, and interactions.

---

## 🛠️ Tech Stack

* **Language:** Java 17 or later
* **Framework:** Spring Boot 3.2 (Web, Data JPA, Security)
* **Database:** MySQL
* **Frontend:** Thymeleaf (Server-side rendering), HTML, CSS
* **Build Tool:** Maven

---

## ⚙️ Getting Started

### Prerequisites
* [Java JDK 17](https://www.oracle.com/java/technologies/downloads/)
* [MySQL](https://dev.mysql.com/downloads/installer/)
* [Maven](https://maven.apache.org/) (optional if using the included `mvnw` wrapper)

### Installation

1.  **Clone the repository**
    ```bash
    git clone [https://github.com/Nik-Pt/social_bookstore.git](https://github.com/Nik-Pt/social_bookstore.git)
    cd social_bookstore
    ```

2.  **Configure the Database**
    * Create a MySQL database named `myy803_socialbookstore`.
    * Open `src/main/resources/application.properties` and update your MySQL username and password:
        ```properties
        spring.datasource.username=YOUR_USERNAME
        spring.datasource.password=YOUR_PASSWORD
        ```

3.  **Run the Application**
    You can run the app using the Maven wrapper:
    ```bash
    ./mvnw spring-boot:run
    ```

4.  **Access the App**
    Open your browser and navigate to: `http://localhost:8080`
