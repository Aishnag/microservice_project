Microservices Architecture Project — Spring Boot | Eureka | Config Server | Resilience4j

This project is a microservices-based architecture built using Spring Boot and Java 21.
It demonstrates centralized configuration, service discovery, inter-service communication using Feign Client, and resilience using Resilience4j circuit breaker + fallback.

🧩 Services in the Project

| Service              | Role                                                                          |
| -------------------- | ----------------------------------------------------------------------------- |
| **config-server**    | Loads configurations from GitHub YAML files and shares them with all services |
| **eureka-server**    | Service discovery & registry                                                  |
| **customer-service** | Exposes customer APIs and calls Order Service                                 |
| **order-service**    | Exposes order APIs                                                            |

🚀 Tech Stack

Java 21 (hands-on experience in Java 8 as well)
Spring Boot 4.0.1
Spring Cloud Config Server
Eureka Discovery Server
Spring Web (REST APIs)
OpenFeign (service communication)
Resilience4j (fallback + circuit breaker)
Maven

🏗️ Architecture Overview

GitHub Config Repo
        ↓
 Config Server  →  Provides centralized configuration
        ↓
 Eureka Server  →  Registers all services
        ↓
 Customer Service  ⇄  Order Service
        (Feign + Resilience4j)

👩‍💻 Author

Aishwarya Nagare
Java | Spring Boot | Microservices | Kafka | Redis | Cloud


