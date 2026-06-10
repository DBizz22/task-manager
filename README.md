# Task Manager API

A RESTful task-management API built with **Jakarta EE** (Jakarta REST / Jersey), **CDI (Weld)**, and **Hibernate ORM** on an **H2** in-memory database. It manages tasks along with their users, categories, and tags, and is packaged as a WAR for deployment to a servlet container such as Apache Tomcat.

## Tech stack

| Concern | Technology |
|---|---|
| Language / build | Java 23, Maven (`war` packaging) |
| REST framework | Jakarta REST (JAX-RS) via Jersey 4.x |
| Dependency injection | CDI / Weld SE |
| Persistence | Hibernate ORM 7, JPA (`RESOURCE_LOCAL`) |
| Database | H2 (in-memory, `MODE=PostgreSQL`) |
| JSON | Jackson (`jersey-media-json-jackson`) |
| Validation | Jakarta Bean Validation, Commons Validator |
| Boilerplate | Lombok |

## Project layout

```
src/main/java/com/dbizz/taskmanager
├── rest/        JAX-RS resource classes (HTTP endpoints)
├── service/     Business logic
├── repo/        JPA repositories (EntityManager access)
├── entity/      JPA entities: Task, User, Category, Tag (+ Status, Priority enums)
├── dto/         Request/response records
├── exception/   Custom exceptions + mappers
├── util/        Validators, date/JPA helpers
└── config/      Application configuration
src/main/resources
├── META-INF/persistence.xml   JPA / Hibernate config
├── schema.sql                 DDL (auto-imported)
└── data.sql                   Seed data (auto-imported)
```

The database is recreated on every startup (`hibernate.hbm2ddl.auto=create-drop`) and seeded from `schema.sql` / `data.sql`, so all data resets when the app restarts.

## Prerequisites

- JDK 23
- Apache Tomcat 11 (or another Jakarta EE 10/11-compatible servlet container)
- Maven (the bundled wrapper `mvnw` / `mvnw.cmd` can be used instead)

## Build

```bash
# Windows
./mvnw.cmd clean package -DskipTests

# Linux / macOS
./mvnw clean package -DskipTests
```

This produces `target/task-manager-1.0-SNAPSHOT.war`.

> **Note (JDK 23):** annotation processors are no longer discovered from the
> classpath automatically, so the Maven Compiler Plugin is configured to run
> Lombok explicitly via `annotationProcessorPaths` in `pom.xml`.

## Run

Deploy the WAR to Tomcat:

```bash
cp target/task-manager-1.0-SNAPSHOT.war "$CATALINA_HOME/webapps/task-manager.war"
```

Tomcat auto-deploys it. The API is then available under:

```
http://localhost:8080/task-manager/api
```

> This is a headless REST API — there is no landing page, so the bare context
> path (`/task-manager/`) returns 404. Request a resource path such as
> `/task-manager/api/tasks`.

## API reference

Base path: `http://localhost:8080/task-manager/api`

### Tasks — `/tasks`
| Method | Path | Description |
|---|---|---|
| GET | `/tasks` | List all tasks |
| GET | `/tasks/{id}` | Get a task by id |
| POST | `/tasks` | Create a task |
| PUT | `/tasks/{id}` | Update a task |
| DELETE | `/tasks/{id}` | Delete a task (returns remaining tasks) |
| PATCH | `/tasks/{id}/complete` | Mark a task as completed |
| GET | `/tasks/status/{status}` | Filter by status (`TODO`, `IN_PROGRESS`, `COMPLETED`) |
| GET | `/tasks/priority/{priority}` | Filter by priority (`LOW`, `MEDIUM`, `HIGH`) |
| GET | `/tasks/overdue` | Tasks past their due date and not completed |
| GET | `/tasks/search?q={keyword}` | Search tasks by title |

### Users — `/users`
| Method | Path | Description |
|---|---|---|
| GET | `/users` | List all users |
| GET | `/users/{id}` | Get a user |
| POST | `/users` | Create a user |
| PUT | `/users/{id}` | Update a user |
| GET | `/users/{id}/tasks` | Tasks belonging to a user |

### Categories — `/categories`
| Method | Path | Description |
|---|---|---|
| GET | `/categories` | List all categories |
| GET | `/categories/{id}` | Get a category |
| POST | `/categories` | Create a category |
| PUT | `/categories/{id}` | Update a category |
| DELETE | `/categories/{id}` | Delete a category |
| GET | `/categories/{id}/tasks` | Tasks in a category |

### Tags — `/tags`
| Method | Path | Description |
|---|---|---|
| GET | `/tags` | List all tags |
| GET | `/tags/{id}` | Get a tag |
| POST | `/tags` | Create a tag |
| PUT | `/tags/{id}` | Update a tag |
| DELETE | `/tags/{id}` | Delete a tag |
| GET | `/tags/search?q={keyword}` | Find a tag by name |
| GET | `/tags/popular?limit={n}` | Most-used tags (default limit 10) |
| GET | `/tags/{id}/tasks` | Tasks carrying a tag |

### Example requests

```bash
# List tasks
curl http://localhost:8080/task-manager/api/tasks

# Create a task
curl -X POST http://localhost:8080/task-manager/api/tasks \
  -H "Content-Type: application/json" \
  -d '{
        "userId": 1,
        "title": "Write documentation",
        "description": "Draft the API README",
        "status": "TODO",
        "priority": "MEDIUM",
        "category": "Work",
        "tags": ["docs"]
      }'

# Mark a task complete
curl -X PATCH http://localhost:8080/task-manager/api/tasks/1/complete
```

## License

This project is provided as-is for educational purposes.
