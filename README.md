## Architecture Overview

The application consists of the following components:

- Movie Catalog Service – Acts as the aggregator service responsible for generating the final response returned to clients.
- Ratings Data Service – Stores and provides movie ratings associated with a specific user.
- Movie Info Service – Retrieves movie metadata such as titles and descriptions by consuming an external movie API.
- Eureka Discovery Server – Enables service registration and discovery, allowing services to communicate without hardcoded addresses.

---

## System Architecture
                 +----------------+
                 |     Client     |
                 +--------+-------+
                          |
                          v
              +-----------+------------+
              | Movie Catalog Service  |
              |     (Aggregator)       |
              +-----+-------------+----+
                    |             |
                    |             |
                    v             v
        +-----------+---+   +-----+-------------+
        | Ratings Data |   | Movie Info Service |
        |   Service    |   +----------+---------+
        +-------+------+              |
                |                     |
                |                     v
                |          +----------+----------+
                |          | External Movie API  |
                |          +---------------------+
                |
                v
      Returns movie IDs and ratings

 ---
 
## Request Flow

- The client sends a request to the Movie Catalog Service using a userId.
- The Movie Catalog Service requests ratings from the Ratings Data Service.
- The Ratings Data Service returns a list of movie IDs along with their corresponding ratings.
- For each movie ID, the Movie Catalog Service retrieves movie details from the Movie Info Service.
- The Movie Info Service obtains movie metadata through an external movie API.
- The Movie Catalog Service aggregates the information and returns a consolidated response to the client.

---

## Example Response
[
  {
    "movieName": "Interstellar",
    "description": "A team of explorers travel through a wormhole in space.",
    "rating": 5
  },
  
  {
    "movieName": "Inception",
    "description": "A thief steals information through dream-sharing technology.",
    "rating": 4
  }
]

---
## Resilience

The system utilizes Resilience4j Circuit Breakers to improve fault tolerance. When a dependent service repeatedly fails, the circuit breaker prevents continuous requests from being sent to that service, reducing cascading failures and allowing the system to recover gracefully.
