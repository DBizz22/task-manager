# Task Manager REST API Project

## JPA with Hibernate (Without Spring Boot)

---

## Project Overview

A comprehensive task management system that allows users to create, organize, and track tasks with categories, priorities, and status tracking. This project uses pure Java with JAX-RS for REST APIs, JPA/Hibernate for persistence, and runs on a servlet container like Tomcat or Jetty.

---

## Technology Stack

- **Java 11+** - Core programming language
- **JAX-RS (Jersey)** - REST API framework
- **JPA 2.2** - Persistence specification
- **Hibernate 5.x** - JPA implementation
- **MySQL/PostgreSQL** - Database
- **Tomcat/Jetty** - Servlet container
- **Maven/Gradle** - Build tool
- **Jackson** - JSON serialization
- **HikariCP** - Connection pooling (optional)

---

## Project Structure

```
task-manager/
├── src/main/java/com/taskmanager/
│   ├── entity/
│   │   ├── Task.java
│   │   ├── Category.java
│   │   ├── User.java
│   │   └── TaskTag.java
│   ├── dao/
│   │   ├── GenericDAO.java
│   │   ├── TaskDAO.java
│   │   ├── CategoryDAO.java
│   │   └── UserDAO.java
│   ├── service/
│   │   ├── TaskService.java
│   │   ├── CategoryService.java
│   │   └── UserService.java
│   ├── rest/
│   │   ├── TaskResource.java
│   │   ├── CategoryResource.java
│   │   └── UserResource.java
│   ├── dto/
│   │   ├── TaskDTO.java
│   │   ├── CategoryDTO.java
│   │   └── ErrorResponse.java
│   ├── util/
│   │   ├── JPAUtil.java
│   │   └── DateTimeUtil.java
│   ├── exception/
│   │   ├── ResourceNotFoundException.java
│   │   └── ValidationException.java
│   └── config/
│       └── ApplicationConfig.java
├── src/main/resources/
│   ├── META-INF/
│   │   └── persistence.xml
│   └── application.properties
└── pom.xml (or build.gradle)
```

---

## Entity Design

### 1. **Task Entity**

Primary entity representing a task.

**Attributes:**

- `id` (Long, Primary Key, Auto-generated)
- `title` (String, required, max 100 chars)
- `description` (String, max 500 chars)
- `status` (Enum: TODO, IN_PROGRESS, COMPLETED, CANCELLED)
- `priority` (Enum: LOW, MEDIUM, HIGH, URGENT)
- `createdAt` (LocalDateTime, auto-set)
- `updatedAt` (LocalDateTime, auto-update)
- `dueDate` (LocalDateTime, nullable)
- `completedAt` (LocalDateTime, nullable)

**Relationships:**

- Many-to-One with Category
- Many-to-One with User (task owner)
- Many-to-Many with TaskTag

**Features:**

- Named queries for common operations
- Lifecycle callbacks (@PrePersist, @PreUpdate)
- Validation constraints

---

### 2. **Category Entity**

Organizes tasks into logical groups.

**Attributes:**

- `id` (Long, Primary Key)
- `name` (String, required, unique)
- `description` (String)
- `color` (String, for UI representation)
- `createdAt` (LocalDateTime)

**Relationships:**

- One-to-Many with Task

---

### 3. **User Entity**

Represents task owners.

**Attributes:**

- `id` (Long, Primary Key)
- `username` (String, unique, required)
- `email` (String, unique, required)
- `firstName` (String)
- `lastName` (String)
- `createdAt` (LocalDateTime)

**Relationships:**

- One-to-Many with Task

---

### 4. **TaskTag Entity**

For flexible task categorization and filtering.

**Attributes:**

- `id` (Long, Primary Key)
- `name` (String, unique)
- `createdAt` (LocalDateTime)

**Relationships:**

- Many-to-Many with Task

---

## Data Access Layer (DAO)

### GenericDAO Interface

Base interface with common CRUD operations:

- `save(T entity)`
- `update(T entity)`
- `findById(ID id)`
- `findAll()`
- `delete(ID id)`
- `count()`

### TaskDAO Implementation

Extends GenericDAO with task-specific methods:

- `findByStatus(TaskStatus status)`
- `findByPriority(Priority priority)`
- `findByCategory(Long categoryId)`
- `findByUser(Long userId)`
- `findOverdueTasks()`
- `findTasksDueToday()`
- `findByDateRange(LocalDateTime start, LocalDateTime end)`
- `searchByTitle(String keyword)`

### CategoryDAO Implementation

- `findByName(String name)`
- `findCategoriesWithTaskCount()`

### UserDAO Implementation

- `findByUsername(String username)`
- `findByEmail(String email)`

**Key Implementation Details:**

- Use EntityManager for all database operations
- Implement proper transaction management
- Handle exceptions appropriately
- Use try-with-resources or proper resource cleanup

---

## Service Layer

### TaskService

Business logic for task management:

- `createTask(TaskDTO dto)` - Create new task with validation
- `updateTask(Long id, TaskDTO dto)` - Update existing task
- `deleteTask(Long id)` - Soft or hard delete
- `getTaskById(Long id)` - Retrieve single task
- `getAllTasks()` - Retrieve all tasks
- `getTasksByStatus(TaskStatus status)`
- `getTasksByPriority(Priority priority)`
- `markAsCompleted(Long id)` - Update status to completed
- `assignCategory(Long taskId, Long categoryId)`
- `getOverdueTasks()` - Business logic for overdue calculation

### CategoryService

- `createCategory(CategoryDTO dto)`
- `updateCategory(Long id, CategoryDTO dto)`
- `deleteCategory(Long id)` - Check for tasks first
- `getAllCategories()`
- `getCategoryWithTasks(Long id)`

### UserService

- `createUser(UserDTO dto)`
- `updateUser(Long id, UserDTO dto)`
- `getUserTasks(Long userId)`

**Key Responsibilities:**

- Validate input data
- Enforce business rules
- Coordinate between multiple DAOs
- Handle transactional boundaries
- Convert between entities and DTOs

---

## REST API Endpoints

### Task Endpoints (`/api/tasks`)

| Method | Endpoint | Description |
|--------|----------|-------------|
| GET | `/api/tasks` | Get all tasks (with pagination support) |
| GET | `/api/tasks/{id}` | Get task by ID |
| POST | `/api/tasks` | Create new task |
| PUT | `/api/tasks/{id}` | Update task |
| DELETE | `/api/tasks/{id}` | Delete task |
| GET | `/api/tasks/status/{status}` | Get tasks by status |
| GET | `/api/tasks/priority/{priority}` | Get tasks by priority |
| GET | `/api/tasks/overdue` | Get overdue tasks |
| PATCH | `/api/tasks/{id}/complete` | Mark task as completed |
| GET | `/api/tasks/search?q={keyword}` | Search tasks by title |

### Category Endpoints (`/api/categories`)

| Method | Endpoint | Description |
|--------|----------|-------------|
| GET | `/api/categories` | Get all categories |
| GET | `/api/categories/{id}` | Get category by ID |
| POST | `/api/categories` | Create new category |
| PUT | `/api/categories/{id}` | Update category |
| DELETE | `/api/categories/{id}` | Delete category |
| GET | `/api/categories/{id}/tasks` | Get all tasks in category |

### User Endpoints (`/api/users`)

| Method | Endpoint | Description |
|--------|----------|-------------|
| GET | `/api/users` | Get all users |
| GET | `/api/users/{id}` | Get user by ID |
| POST | `/api/users` | Create new user |
| PUT | `/api/users/{id}` | Update user |
| GET | `/api/users/{id}/tasks` | Get user's tasks |

---

## Configuration Files

### persistence.xml

Located in `src/main/resources/META-INF/`

**Configuration includes:**

- Database connection properties (URL, username, password)
- Hibernate dialect
- Show SQL (for development)
- Auto DDL generation (create, update, validate)
- Entity class scanning
- Connection pool settings
- Second-level cache configuration (optional)

### web.xml

Servlet configuration for JAX-RS:

- Jersey servlet mapping
- Application configuration class
- Error page mappings

---

## Key Implementation Features

### 1. EntityManager Management

- Create JPAUtil class for EntityManagerFactory singleton
- Implement proper lifecycle management
- Use ThreadLocal for EntityManager in multi-threaded environments

### 2. Transaction Management

- Manual transaction handling with begin/commit/rollback
- Implement transaction wrapper utility
- Proper exception handling and rollback

### 3. DTO Pattern

- Separate DTOs from entities
- Prevent circular references in JSON
- Control what data is exposed via API
- Implement mapping utilities

### 4. Exception Handling

- Custom exception classes
- Global exception mapper for JAX-RS
- Proper HTTP status codes
- Structured error responses

### 5. Validation

- Bean Validation (JSR-303) annotations
- Manual validation in service layer
- Return meaningful validation error messages

### 6. Pagination and Filtering

- Implement query parameters for pagination
- Support for sorting
- Dynamic query building for filters

---

## Database Schema

### Tasks Table

```
tasks (
  id BIGINT PRIMARY KEY AUTO_INCREMENT,
  title VARCHAR(100) NOT NULL,
  description VARCHAR(500),
  status VARCHAR(20) NOT NULL,
  priority VARCHAR(20) NOT NULL,
  created_at TIMESTAMP NOT NULL,
  updated_at TIMESTAMP,
  due_date TIMESTAMP,
  completed_at TIMESTAMP,
  category_id BIGINT,
  user_id BIGINT,
  FOREIGN KEY (category_id) REFERENCES categories(id),
  FOREIGN KEY (user_id) REFERENCES users(id)
)
```

### Categories Table

```
categories (
  id BIGINT PRIMARY KEY AUTO_INCREMENT,
  name VARCHAR(50) NOT NULL UNIQUE,
  description VARCHAR(200),
  color VARCHAR(20),
  created_at TIMESTAMP NOT NULL
)
```

### Users Table

```
users (
  id BIGINT PRIMARY KEY AUTO_INCREMENT,
  username VARCHAR(50) NOT NULL UNIQUE,
  email VARCHAR(100) NOT NULL UNIQUE,
  first_name VARCHAR(50),
  last_name VARCHAR(50),
  created_at TIMESTAMP NOT NULL
)
```

### Task_Tags Table (Join Table)

```
task_tags (
  task_id BIGINT,
  tag_id BIGINT,
  PRIMARY KEY (task_id, tag_id),
  FOREIGN KEY (task_id) REFERENCES tasks(id),
  FOREIGN KEY (tag_id) REFERENCES tags(id)
)
```

---

## Maven Dependencies (Key Ones)

- `hibernate-core` - JPA implementation
- `hibernate-entitymanager` - EntityManager support
- `jersey-server` - JAX-RS implementation
- `jersey-container-servlet` - Servlet integration
- `jersey-media-json-jackson` - JSON support
- `mysql-connector-java` or `postgresql` - Database driver
- `javax.persistence-api` - JPA API
- `javax.ws.rs-api` - JAX-RS API
- `hibernate-validator` - Bean validation

---

## Advanced Features to Implement

1. **Soft Delete** - Mark tasks as deleted instead of removing
2. **Audit Trail** - Track who modified what and when
3. **Task History** - Log status changes
4. **Reminder System** - Tasks due soon
5. **Subtasks** - Self-referencing relationship
6. **Task Comments** - One-to-Many relationship
7. **File Attachments** - Store metadata
8. **Statistics API** - Count tasks by status, priority
9. **Bulk Operations** - Update multiple tasks
10. **Export/Import** - JSON/CSV format

---

## Testing Strategy

- Unit tests for DAO layer
- Integration tests for service layer
- REST API tests using Jersey Test Framework
- Use H2 in-memory database for testing
- Mock EntityManager for unit testing

---

## Deployment

1. Build WAR file using Maven/Gradle
2. Deploy to Tomcat webapps directory
3. Ensure database is running and accessible
4. Configure persistence.xml for production
5. Access API at `http://localhost:8080/task-manager/api/`

---

## Learning Objectives

By completing this project, you'll practice:

- JPA entity mappings (One-to-Many, Many-to-One, Many-to-Many)
- JPQL and Criteria API queries
- Transaction management without Spring
- EntityManager lifecycle
- REST API design principles
- DAO and Service layer patterns
- DTO pattern implementation
- Exception handling in REST APIs
- JSON serialization/deserialization
- Database schema design and relationshi
