# Leaderboard Service

## Purpose
The Leaderboard Service is designed to track user scores and rankings within the AI Interview Prep Platform.

## Endpoints

### Add Entry
- **URL**: `/api/leaderboard/add`
- **Method**: `POST`
- **Description**: Adds a new score entry to the leaderboard.
- **Request Body (JSON Example)**:
  ```json
  {
    "username": "user123",
    "score": 100
  }
  ```

### Get Top 10
- **URL**: `/api/leaderboard/top10`
- **Method**: `GET`
- **Description**: Retrieves the top 10 entries from the leaderboard ranked by score.

## Setup Instructions

### Prerequisites
- Java 17 or higher
- PostgreSQL Database

### Database Configuration
1. Create a PostgreSQL database named `leaderboarddb`.
2. Update the `src/main/resources/application.properties` file with your PostgreSQL credentials:
   ```properties
   spring.datasource.url=jdbc:postgresql://localhost:5432/leaderboarddb
   spring.datasource.username=your_username
   spring.datasource.password=your_password
   ```

### Running the Application
1. Navigate to the project root directory.
2. Run the application using Maven:
   ```bash
   ./mvnw spring-boot:run
   ```

## Future Work
- **Redis Caching**: Implement Redis to cache the top 10 leaderboard results for faster retrieval.
- **Dynamic Ranking**: Improve the ranking algorithm to handle real-time updates and tie-breaking more efficiently.
