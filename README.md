# SyncWave
### Real-Time Communication & Collaboration Backend

![Java](https://img.shields.io/badge/Java-21-orange)
![Spring Boot](https://img.shields.io/badge/Spring%20Boot-4.2.0-brightgreen)
![Spring Security](https://img.shields.io/badge/Spring%20Security-6.x-green)
![Database](https://img.shields.io/badge/Database-Microsoft%20SQL%20Server-red)
![AI](https://img.shields.io/badge/AI-Spring%20AI-blue)
![Cloud](https://img.shields.io/badge/Cloud-AWS-orange)
![Build](https://img.shields.io/badge/Build-Maven-blue)
![Status](https://img.shields.io/badge/Status-In%20Development-yellow)

SyncWave is a backend-focused, real-time communication and collaboration platform built using Java and Spring Boot.

The project aims to provide the core backend capabilities of modern communication platforms such as Discord, Slack, and Google Meet.

It focuses on understanding and implementing production-oriented backend engineering concepts, including dependency injection, application security, OAuth2, WebSockets, concurrency, distributed messaging, cloud storage, microservices concepts, and AI integration.

This project is being developed as a deep learning and engineering project, with an emphasis on understanding how frameworks and infrastructure work internally rather than simply using prebuilt abstractions.

---

# 1. Project Vision

The primary objective of SyncWave is to build a scalable backend platform that supports real-time communication between users.

The platform will eventually support:

- One-to-one messaging.
- Group conversations.
- Real-time message delivery.
- Online/offline presence.
- Typing indicators.
- Message delivery and read receipts.
- File sharing.
- Voice and video call signaling.
- Collaborative editing.
- Notifications.
- AI-powered conversation assistance.

The project will initially be developed as a modular monolith using Spring Boot.

After the core application becomes stable, selected components can be extracted into independent services to explore microservices architecture and distributed systems.

**Development philosophy:** Understand the fundamentals, implement the functionality, test it, and then optimize and scale it.

# 2. Project Objectives

The main learning and engineering objectives are:

1. Understand Spring Framework internals.
2. Understand Spring Boot auto-configuration and application startup.
3. Implement REST APIs using Spring MVC.
4. Understand IoC, Dependency Injection, and Bean Lifecycle.
5. Implement OAuth 2.0 and OpenID Connect authentication.
6. Understand Spring Security's filter chain and authorization mechanisms.
7. Understand Hibernate and JPA internals.
8. Integrate Microsoft SQL Server.
9. Build real-time communication using WebSockets.
10. Understand concurrency and multithreading.
11. Implement asynchronous event processing.
12. Understand Redis and distributed caching.
13. Explore Kafka or RabbitMQ for message distribution.
14. Integrate AWS services while controlling cloud costs.
15. Integrate Spring AI for intelligent conversation processing.
16. Implement automated testing and production monitoring.
17. Understand deployment, scalability, and distributed system failures.

# 3. Technology Stack

## Core Backend

| Technology | Purpose |
|---|---|
| Java 21 | Primary programming language |
| Spring Framework | Core application framework |
| Spring Boot | Application configuration and startup |
| Maven | Dependency and build management |
| Spring MVC | REST API development |
| Spring WebSocket | Real-time communication |
| Spring Security | Authentication and authorization |
| Spring Data JPA | Database access |
| Hibernate | ORM implementation |
| Jakarta Validation | Input validation |
| Lombok | Boilerplate reduction |

## Authentication and Security

| Technology | Purpose |
|---|---|
| OAuth 2.0 | Delegated authorization |
| OpenID Connect | Authentication and identity |
| Spring Security OAuth2 Client | External identity provider integration |
| Spring Security Resource Server | Bearer-token validation |
| JWT | Token representation where appropriate |
| HTTPS | Secure communication |

OAuth2 Authorization Code Flow with PKCE will be used for supported user-facing login clients.

OpenID Connect will provide the identity layer.

The application will distinguish between access tokens, ID tokens, refresh tokens, scopes, and user identity.

## Database and Storage

| Technology | Purpose |
|---|---|
| Microsoft SQL Server | Primary relational database |
| Spring Data JPA | Database abstraction |
| Hibernate | Object-relational mapping |
| SQL Server JDBC Driver | Database connectivity |
| AWS S3 | File storage |
| Redis | Caching and distributed presence |

## Real-Time Communication

| Technology | Purpose |
|---|---|
| WebSocket | Persistent bidirectional communication |
| STOMP | Messaging protocol over WebSocket |
| WebRTC | Voice/video media communication |
| Redis Pub/Sub | Cross-instance event distribution |
| Kafka / RabbitMQ | Asynchronous messaging |

## Artificial Intelligence

| Technology | Purpose |
|---|---|
| Spring AI | AI integration |
| LLM APIs | Natural language processing |
| Embeddings | Semantic representation |
| Vector Database | Semantic retrieval |
| Retrieval-Augmented Generation | Context-aware AI responses |
| MCP | Model Context Protocol integration |

## DevOps and Monitoring

| Technology | Purpose |
|---|---|
| Docker | Containerization |
| AWS | Cloud infrastructure |
| Git and GitHub | Version control |
| JUnit 5 | Unit testing |
| Mockito | Mocking |
| Testcontainers | Integration testing |
| Postman | API testing |
| Spring Boot Actuator | Application health and metrics |
| Micrometer | Metrics collection |
| Prometheus | Metrics monitoring |
| Grafana | Monitoring dashboards |
| OpenTelemetry | Distributed tracing |

*Dependency versions will be selected for compatibility with the chosen Spring Boot release. The technology list is the target stack, not a requirement to add every dependency at project initialization.*

# 4. System Architecture

The initial architecture will follow a modular monolithic design.

Each major feature will have its own package and responsibilities.

```text
                   CLIENT APPLICATIONS
                 Web / Mobile / Desktop
                           |
                           |
                     HTTP / WebSocket
                           |
                           v
                  SPRING BOOT BACKEND
                           |
        +------------------+------------------+
        |                  |                  |
        v                  v                  v
   Authentication      Messaging         User Service
      Module             Module
        |                  |                  |
        +------------------+------------------+
                           |
                 +---------+---------+
                 |                   |
                 v                   v
           Microsoft SQL         Redis
              Server
                 |
                 v
              AWS S3

          Additional Infrastructure
          --------------------------
          Kafka / RabbitMQ
          WebRTC Signaling
          Spring AI
          Monitoring and Logging
```

## Architectural Principles

- Separation of responsibilities.
- Feature-based package organization.
- Constructor-based dependency injection.
- Stateless HTTP APIs where appropriate.
- Secure authentication and authorization.
- Persistent message storage.
- Reliable event processing.
- Controlled external service integration.
- Testable and maintainable code.
- Gradual introduction of distributed architecture.

# 5. Project Package Structure

The intended package structure:

```text
com.syncwave
│
├── SyncwaveApplication.java
│
├── auth/
│   ├── controller/
│   ├── service/
│   ├── dto/
│   ├── entity/
│   └── repository/
│
├── user/
│   ├── controller/
│   ├── service/
│   ├── entity/
│   ├── repository/
│   └── dto/
│
├── conversation/
│   ├── controller/
│   ├── service/
│   ├── entity/
│   ├── repository/
│   └── dto/
│
├── message/
│   ├── controller/
│   ├── service/
│   ├── entity/
│   ├── repository/
│   ├── dto/
│   └── websocket/
│
├── notification/
│   ├── controller/
│   ├── service/
│   ├── event/
│   └── dto/
│
├── presence/
│   ├── service/
│   ├── websocket/
│   └── redis/
│
├── storage/
│   ├── controller/
│   ├── service/
│   ├── s3/
│   └── dto/
│
├── call/
│   ├── controller/
│   ├── service/
│   ├── signaling/
│   └── dto/
│
├── collaboration/
│   ├── service/
│   ├── websocket/
│   └── dto/
│
├── ai/
│   ├── controller/
│   ├── service/
│   ├── rag/
│   ├── tools/
│   └── dto/
│
├── security/
│   ├── config/
│   ├── oauth2/
│   ├── jwt/
│   └── handler/
│
├── config/
│
├── exception/
│
└── common/
    ├── response/
    ├── enums/
    └── util/
```

This structure will evolve as the project grows.

# 6. Main Functional Modules

## Module 1: Authentication and Authorization

The authentication module will provide secure user authentication.

Features:

- OAuth2 login.
- OpenID Connect integration.
- Google login.
- GitHub login.
- Access-token handling.
- Refresh-token handling where supported by the chosen provider and client architecture.
- JWT validation.
- Role-based authorization.
- Scope-based authorization.
- Secure logout and session handling.
- Account linking.
- Authentication failure handling.

Learning objectives:

- Spring Security architecture.
- SecurityFilterChain.
- Authentication and Authorization.
- AuthenticationProvider.
- SecurityContextHolder.
- OAuth2 Client.
- OAuth2 Resource Server.
- JWT structure and validation.
- OpenID Connect.
- OAuth2 Authorization Code Flow with PKCE.
- Security filters.
- CORS and CSRF.
- Password and credential security.

## Module 2: User Management

Features:

- User profiles.
- User identity information.
- User search.
- User status.
- Account preferences.
- Profile updates.
- User blocking.
- Account settings.

## Module 3: Conversations

Features:

- One-to-one conversations.
- Group conversations.
- Conversation membership.
- Adding members.
- Removing members.
- Conversation history.
- Private conversation authorization.

## Module 4: Messaging

Features:

- Send messages.
- Receive messages.
- Edit messages.
- Delete messages.
- Message reactions.
- Message history.
- Message pagination.
- Message delivery status.
- Read receipts.
- Message timestamps.
- Message ordering.

Important engineering concepts:

- WebSocket lifecycle.
- STOMP messaging.
- Message acknowledgements.
- Concurrent requests.
- Transaction boundaries.
- Duplicate message prevention.
- Idempotency.
- Message ordering.
- Connection recovery.

## Module 5: Real-Time Presence

Features:

- Online/offline status.
- Last seen.
- Typing indicators.
- Active connections.
- Multiple device sessions.
- Reconnection handling.

Redis will eventually be used to maintain distributed presence information.

## Module 6: Notifications

Features:

- New message notifications.
- Mention notifications.
- Group activity notifications.
- Missed call notifications.
- Notification preferences.
- Email notifications.
- Push notification integration.

Asynchronous processing will be explored using Spring events and a message broker.

## Module 7: File Sharing

Features:

- Upload files.
- Download files.
- Share files in conversations.
- Large file handling.
- File metadata.
- File size validation.
- File type validation.
- Temporary download links.
- Access control.
- AWS S3 integration.

Files will be stored in AWS S3 rather than the relational database.

Microsoft SQL Server will store file metadata and ownership information.

## Module 8: Voice and Video Signaling

Features:

- Call invitations.
- Accept and reject calls.
- Call sessions.
- Join and leave events.
- Signaling messages.
- ICE candidate exchange.
- Connection recovery.

WebRTC will handle actual audio/video media transport.

Spring Boot will handle signaling, authentication, and session coordination.

## Module 9: Collaborative Editing

Features:

- Shared documents.
- Collaborative text editing.
- Real-time updates.
- Cursor positions.
- User presence.
- Concurrent modification handling.
- Conflict resolution.

Advanced synchronization techniques such as Operational Transformation or CRDTs will be explored.

## Module 10: Spring AI Integration

Features:

- Conversation summarization.
- Natural-language conversation search.
- Action-item extraction.
- Technical discussion explanations.
- Meeting transcript summarization.
- Context-aware AI assistant.
- Semantic search.
- RAG-based retrieval.
- Tool calling.

Learning objectives:

- Spring AI ChatClient.
- Prompt templates.
- Structured output.
- Embeddings.
- Vector stores.
- Retrieval-Augmented Generation.
- Conversation memory.
- Tool calling.
- MCP integration.
- AI evaluation and safety.

AI retrieval must respect the permissions of the user requesting the information.

# 7. Database Design

Microsoft SQL Server will be the primary relational database.

The initial database design will include the following entities:

| Entity | Responsibility |
|---|---|
| AppUser | User account information |
| UserIdentity | External OAuth2/OIDC identity associations |
| Conversation | Conversation information |
| ConversationMember | Conversation membership |
| Message | Message information |
| MessageAttachment | File attachment metadata |
| MessageReaction | Message reactions |
| ReadReceipt | Message read status |
| Notification | Notification records |
| CallSession | Call session metadata |
| SharedDocument | Collaborative documents |
| DocumentMember | Document access |
| AIConversation | AI conversation metadata |
| AIMessage | AI conversation history |

Database implementation will cover:

- Primary keys.
- Foreign keys.
- Unique constraints.
- Indexes.
- Relationships.
- One-to-one mapping.
- One-to-many mapping.
- Many-to-many mapping.
- Entity lifecycle.
- Transactions.
- Lazy and eager fetching.
- N+1 query problems.
- Pagination.
- Database migrations.
- SQL Server query optimization.

# 8. Complete Development Roadmap

Development will follow these phases.

## Phase 1: Project Initialization

- Create Spring Boot project.
- Configure Maven.
- Understand project structure.
- Understand dependencies.
- Configure Java 21.
- Run the application.
- Understand the main application class.

Completion criteria:

- Application starts successfully.
- Maven build succeeds.
- Project dependencies are understood.

## Phase 2: Spring Core

- Inversion of Control.
- Dependency Injection.
- BeanFactory.
- ApplicationContext.
- BeanDefinition.
- Bean lifecycle.
- Bean scopes.
- Constructor injection.
- Setter injection.
- Field injection.
- Component scanning.
- @Component.
- @Service.
- @Repository.
- @Controller.
- @RestController.
- @Configuration.
- @Bean.
- @Autowired.
- @Qualifier.
- @Primary.
- @Lazy.
- Circular dependencies.
- BeanPostProcessor.
- ApplicationContext events.

Completion criteria:

- Understand how Spring creates and manages beans.
- Implement dependency injection.
- Understand bean creation and initialization.

## Phase 3: Spring Boot Internals

- SpringApplication.
- SpringApplication.run().
- ApplicationContext initialization.
- Auto-configuration.
- Conditional annotations.
- Starter dependencies.
- Component scanning.
- Configuration properties.
- Profiles.
- Externalized configuration.
- Environment abstraction.
- Application events.
- Application runners.
- Embedded Tomcat.
- Startup lifecycle.
- Actuator.
- Custom auto-configuration.

Completion criteria:

- Understand the application startup sequence.
- Understand why Spring Boot automatically configures components.

## Phase 4: REST API Development

- HTTP fundamentals.
- REST principles.
- Controllers.
- RequestMapping.
- GetMapping.
- PostMapping.
- PutMapping.
- PatchMapping.
- DeleteMapping.
- RequestBody.
- PathVariable.
- RequestParam.
- ResponseEntity.
- DTOs.
- Validation.
- Exception handling.
- Global exception handlers.
- API response structure.
- HTTP status codes.
- Pagination.
- Filtering.
- Sorting.

First actual application functionality will be implemented in this phase.

## Phase 5: Database Integration

- SQL Server installation and configuration.
- JDBC fundamentals.
- JDBC Driver.
- DataSource.
- Connection pooling.
- Spring Data JPA.
- Hibernate internals.
- Entity lifecycle.
- Entity relationships.
- Repository interfaces.
- JPQL.
- Native SQL.
- Transactions.
- EntityManager.
- Persistence context.
- First-level cache.
- Second-level cache.
- Lazy loading.
- N+1 query problem.
- Database migrations.
- SQL Server indexing and optimization.

## Phase 6: Spring Security and OAuth2

- Servlet filters.
- SecurityFilterChain.
- Authentication.
- Authorization.
- AuthenticationManager.
- AuthenticationProvider.
- UserDetails.
- SecurityContext.
- SecurityContextHolder.
- OAuth 2.0 fundamentals.
- OpenID Connect.
- Authorization Code Flow.
- PKCE.
- OAuth2 Client.
- OAuth2 Resource Server.
- JWT validation.
- Token expiration.
- Refresh-token handling.
- Scopes.
- Roles.
- Method-level security.
- CORS.
- CSRF.
- Security testing.

## Phase 7: Real-Time Messaging

- WebSocket fundamentals.
- HTTP upgrade handshake.
- STOMP.
- Message broker configuration.
- WebSocket authentication.
- WebSocket authorization.
- Connection lifecycle.
- Message broadcasting.
- Private messaging.
- Group messaging.
- Message persistence.
- Delivery acknowledgements.
- Read receipts.
- Typing indicators.
- Reconnection handling.
- Message ordering.

## Phase 8: Concurrency and Asynchronous Processing

- Java threads.
- Runnable and Callable.
- ExecutorService.
- Thread pools.
- CompletableFuture.
- Synchronization.
- Locks.
- Race conditions.
- Deadlocks.
- Concurrent collections.
- Spring asynchronous execution.
- @Async.
- Application events.
- Transactional event listeners.
- Scheduling.
- Backpressure fundamentals.

## Phase 9: Redis and Distributed Messaging

- Redis fundamentals.
- Redis data structures.
- Caching.
- Cache expiration.
- Cache invalidation.
- Distributed presence.
- Redis Pub/Sub.
- Message brokers.
- RabbitMQ or Kafka.
- Producers and consumers.
- Message acknowledgements.
- Retry policies.
- Dead-letter queues.
- Event-driven architecture.
- Delivery guarantees.
- Idempotent consumers.
- Event ordering.

## Phase 10: File Storage and AWS

- AWS account setup.
- AWS Free Tier and applicable credits.
- IAM fundamentals.
- IAM users and roles.
- EC2.
- S3.
- S3 permissions.
- S3 presigned URLs.
- File upload.
- File download.
- Secure file access.
- RDS pricing evaluation.
- Cloud deployment.
- Environment variables.
- Cloud monitoring.
- Cost monitoring.

AWS resources will be selected based on current free-tier eligibility and pricing. No service will be assumed to be free simply because the account is new.

## Phase 11: Voice and Video Signaling

- WebRTC architecture.
- Signaling.
- STUN.
- TURN.
- SDP.
- ICE candidates.
- Call session management.
- WebSocket signaling.
- Connection recovery.
- Secure signaling.

## Phase 12: Spring AI

- LLM fundamentals.
- Spring AI architecture.
- ChatClient.
- Prompt engineering.
- Prompt templates.
- Structured output.
- Tool calling.
- Embeddings.
- Vector databases.
- Document ingestion.
- Chunking.
- RAG.
- Conversation memory.
- Semantic search.
- MCP.
- AI evaluation.
- Security and authorization of AI tools.

## Phase 13: Testing

- JUnit.
- Mockito.
- Unit testing.
- Integration testing.
- Spring Boot Test.
- MockMvc.
- WebSocket testing.
- Testcontainers.
- Database testing.
- Security testing.
- OAuth2 testing.
- API testing.
- Performance testing.
- Load testing.

## Phase 14: Deployment and Monitoring

- Docker fundamentals.
- Dockerfiles.
- Docker Compose.
- Container networking.
- AWS deployment.
- CI/CD.
- Logging.
- Metrics.
- Spring Boot Actuator.
- Micrometer.
- Prometheus.
- Grafana.
- OpenTelemetry.
- Distributed tracing.
- Health checks.
- Production configuration.

## Phase 15: Advanced Architecture

- Modular monolith.
- Microservices.
- API Gateway.
- Service discovery.
- Load balancing.
- Circuit breakers.
- Retry strategies.
- Bulkheads.
- Distributed transactions.
- Saga pattern.
- Eventual consistency.
- Horizontal scaling.
- Distributed WebSocket messaging.
- Fault tolerance.
- System design.

# 9. API Development Plan

The API design will evolve with implementation.

Initial planned endpoints:

### Authentication

| Method | Endpoint | Purpose |
|---|---|---|
| GET | /oauth2/authorization/google | Initiate Google login |
| GET | /oauth2/authorization/github | Initiate GitHub login |
| GET | /login/oauth2/code/google | Google callback |
| GET | /login/oauth2/code/github | GitHub callback |

Actual callback handling will be managed by Spring Security's OAuth2 login configuration.

### Users

| Method | Endpoint | Purpose |
|---|---|---|
| GET | /api/users/me | Current user |
| GET | /api/users/{id} | Retrieve user |
| PATCH | /api/users/me | Update profile |
| GET | /api/users/search | Search users |

### Conversations

| Method | Endpoint | Purpose |
|---|---|---|
| POST | /api/conversations | Create conversation |
| GET | /api/conversations | List conversations |
| GET | /api/conversations/{id} | Retrieve conversation |
| POST | /api/conversations/{id}/members | Add member |
| DELETE | /api/conversations/{id}/members/{userId} | Remove member |

### Messages

| Method | Endpoint | Purpose |
|---|---|---|
| POST | /api/conversations/{id}/messages | Send message |
| GET | /api/conversations/{id}/messages | Retrieve messages |
| PATCH | /api/messages/{id} | Edit message |
| DELETE | /api/messages/{id} | Delete message |
| POST | /api/messages/{id}/reactions | Add reaction |

### File Sharing

| Method | Endpoint | Purpose |
|---|---|---|
| POST | /api/files | Upload file |
| GET | /api/files/{id} | Retrieve metadata |
| GET | /api/files/{id}/download | Download file |
| DELETE | /api/files/{id} | Delete file |

These endpoints are planned contracts and may change as security, authorization, and domain requirements become clearer.

# 10. Security Principles

Security will be considered throughout development.

The following principles will be followed:

- Never hardcode credentials.
- Never commit secrets to GitHub.
- Use environment variables for sensitive configuration.
- Use HTTPS in production.
- Validate all incoming data.
- Enforce conversation membership authorization.
- Restrict file access to authorized users.
- Validate OAuth2 tokens correctly.
- Apply appropriate CORS and CSRF policies.
- Avoid exposing sensitive information in logs.
- Validate uploaded file types and sizes.
- Apply rate limits to sensitive endpoints.
- Restrict AI tools to authorized operations.
- Follow the principle of least privilege for AWS IAM.

# 11. AWS Cost Strategy

The project will use an AWS account with free-tier benefits and any applicable credits.

Cost-conscious development is a major requirement.

Planned services:

| AWS Service | Planned Use |
|---|---|
| EC2 | Backend deployment |
| S3 | File storage |
| IAM | Access control |
| RDS | Database only if economically feasible |
| CloudWatch | Logs and monitoring where affordable |

Important cost rules:

1. Check current Free Tier eligibility before creating resources.
2. Check whether the account uses legacy Free Tier or the newer Free Plan.
3. Check regional pricing.
4. Set AWS Budgets and billing alerts.
5. Stop or delete unused resources.
6. Avoid expensive always-on services.
7. Do not assume NAT Gateways, load balancers, databases, or data transfer are free.
8. Prefer local development for services that do not need to run in the cloud.
9. Never expose AWS access keys in application code.

Microsoft SQL Server will initially run locally during development. The production database hosting decision will be made after evaluating the cost of SQL Server-compatible hosting.

# 12. Testing Strategy

Testing will be performed continuously.

### Unit Testing

Test individual services and business logic independently.

### Integration Testing

Test interactions between:

- Spring Boot and SQL Server.
- Spring Security and OAuth2.
- REST controllers and services.
- WebSocket messaging.
- Redis and messaging infrastructure.

### API Testing

Postman will be used to verify:

- Request and response structures.
- Authentication.
- Authorization.
- Error responses.
- HTTP status codes.
- Message functionality.
- File operations.

### Performance Testing

Later, load testing will measure:

- Request throughput.
- Response latency.
- Concurrent connections.
- Message delivery latency.
- Database performance.
- Resource utilization.

# 13. Development Environment

Required software:

| Software | Purpose |
|---|---|
| JDK 21 | Java development |
| IntelliJ IDEA | IDE |
| Apache Maven | Build system |
| Git | Version control |
| GitHub | Source control hosting |
| Postman | API testing |
| Microsoft SQL Server | Database |
| SQL Server Management Studio | Database administration |
| Docker Desktop | Containerization |
| AWS Account | Cloud infrastructure |

# 14. Running the Project

## Clone the repository

```bash
git clone https://github.com/USERNAME/SyncWave.git
```

## Enter the project directory

```bash
cd SyncWave
```

## Verify Java and Maven

```bash
java -version
mvn -version
```

The intended Java version is 21.

## Build the project

```bash
mvn clean package
```

During early development, if generated tests are not yet configured:

```bash
mvn clean package -DskipTests
```

Skipping tests is a temporary diagnostic or development measure, not the final testing strategy.

## Run the application

```bash
mvn spring-boot:run
```

Alternatively:

```bash
java -jar target/syncwave-0.0.1-SNAPSHOT.jar
```

Default development address:

```text
http://localhost:8080
```

# 15. Configuration Management

Application configuration will be maintained outside source code wherever appropriate.

Example future configuration:

```properties
spring.application.name=syncwave

server.port=8080

spring.datasource.url=${DB_URL}
spring.datasource.username=${DB_USERNAME}
spring.datasource.password=${DB_PASSWORD}

spring.jpa.hibernate.ddl-auto=validate
```

The database configuration above is a future example. JPA and SQL Server dependencies are intentionally postponed during the initial Spring Core learning phase.

OAuth2 credentials will also be supplied through secure environment variables or an appropriate secret-management mechanism.

Never commit real credentials or `.env` files.

# 16. Git Branching Strategy

The repository will use feature-oriented branches.

Example:

```text
main
│
├── feature/project-setup
├── feature/spring-core
├── feature/user-module
├── feature/oauth2-authentication
├── feature/conversation-module
├── feature/messaging
├── feature/websocket
├── feature/redis-presence
├── feature/file-sharing
├── feature/ai-assistant
└── feature/aws-deployment
```

Each completed feature should be committed with a meaningful message.

Example:

```bash
git add .
git commit -m "feat: implement OAuth2 authentication"
```

# 17. Definition of Done

A feature will be considered complete only when:

- The underlying concepts are understood.
- The implementation is complete.
- Dependencies and responsibilities are clear.
- Input validation is implemented where needed.
- Error handling is implemented.
- Security requirements are satisfied.
- Relevant tests pass.
- API behavior is verified.
- Documentation is updated.
- Changes are committed to Git.

# 18. Learning Methodology

SyncWave is not intended to be built by copying code without understanding it.

Every major topic will follow this process:

1. Understand the problem.
2. Understand the underlying concept.
3. Understand how Spring handles it internally.
4. Study the relevant annotations and interfaces.
5. Implement the feature.
6. Examine the execution flow.
7. Test the implementation.
8. Debug failures.
9. Review the design.
10. Document the completed feature.

Special attention will be given to understanding:

- What Spring does behind the scenes.
- How dependency injection works.
- How requests travel through the application.
- How filters and interceptors work.
- How transactions operate.
- How Hibernate communicates with SQL Server.
- How WebSocket connections are maintained.
- How concurrent requests are handled.
- How distributed events are delivered.
- How Spring AI communicates with LLMs.

# 19. Current Project Status

| Area | Status |
|---|---|
| Project initialization | Completed |
| Maven configuration | Initial setup completed |
| Spring Core learning | In progress |
| Spring Boot internals | Planned |
| REST API implementation | Pending |
| SQL Server integration | Pending |
| OAuth2/OIDC | Pending |
| Messaging | Pending |
| WebSocket | Pending |
| Redis | Pending |
| AWS S3 | Pending |
| WebRTC | Pending |
| Spring AI | Pending |
| Testing | Pending |
| Deployment | Pending |

# 20. Final Goal

The final objective is to develop SyncWave into a functional, secure, real-time communication backend with:

- OAuth2/OIDC-based authentication.
- Persistent conversations and messaging.
- Real-time communication.
- Distributed presence.
- Reliable asynchronous processing.
- Secure cloud file storage.
- Voice/video signaling.
- AI-powered conversation assistance.
- Automated testing.
- Containerized deployment.
- Monitoring and observability.

The most important outcome is not simply completing the application.

It is developing a deep understanding of Java, Spring Framework, Spring Boot, Spring Security, Spring AI, databases, networking, concurrency, distributed systems, and cloud infrastructure through a single substantial engineering project.

---

**Project Name:** SyncWave  
**Primary Language:** Java 21  
**Backend Framework:** Spring Boot  
**Database:** Microsoft SQL Server  
**Authentication:** OAuth 2.0 / OpenID Connect  
**Cloud Platform:** AWS  
**AI Framework:** Spring AI  
**Development Approach:** Backend-first, modular monolith, gradual distributed-system evolution

**Status:** In Development