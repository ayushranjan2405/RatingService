# RatingService

RatingService is a Spring Boot-based Java microservice designed to manage rating-related data. It allows users to:

- Add ratings with details such as user ID, hotel ID, rating value, and feedback.
- Fetch ratings by rating ID.
- Fetch all ratings or ratings by user or hotel.

## Features

- Create and store rating records in a MongoDB database.
- Retrieve single or multiple ratings via RESTful APIs.
- Built with Spring Boot (Java).
- Uses Spring Data MongoDB for database interactions.

---

## Tech Stack

- Java 17+
- Spring Boot 3.4.9
- Spring Web
- Spring Data MongoDB
- MongoDB
- Maven
- Lombok

---

## Getting Started

### Prerequisites

- Java 17 or later
- Maven
- MongoDB server running locally or in Docker

### Clone the Repository

```bash
git clone https://github.com/ayushranjan2405/RatingService.git
cd RatingService
