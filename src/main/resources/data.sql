INSERT INTO users (username, email, firstName, lastName, createdAt)VALUES ('jdoe', 'jdoe@example.com', 'John', 'Doe', CURRENT_TIMESTAMP);

INSERT INTO users (username, email, firstName, lastName, createdAt)VALUES ('asmith', 'asmith@example.com', 'Alice', 'Smith', CURRENT_TIMESTAMP);

INSERT INTO categories (name, description, color, createdAt) VALUES ('Work', 'Work-related tasks', 'blue', CURRENT_TIMESTAMP);

INSERT INTO categories (name, description, color, createdAt) VALUES ('Personal', 'Personal tasks', 'green', CURRENT_TIMESTAMP);

INSERT INTO tags (name, createdAt) VALUES ('urgent', CURRENT_TIMESTAMP);

INSERT INTO tags (name, createdAt) VALUES ('backend', CURRENT_TIMESTAMP);

INSERT INTO tags (name, createdAt) VALUES ('frontend', CURRENT_TIMESTAMP);

INSERT INTO tags (name, createdAt) VALUES ('bug', CURRENT_TIMESTAMP);

INSERT INTO tags (name, createdAt) VALUES ('feature', CURRENT_TIMESTAMP);

INSERT INTO tasks (title, description, status, priority, createdAt, updatedAt, dueDate, completedAt, category_id, user_id) VALUES ('Fix login bug', 'Users cannot log in with special characters in password', 'TODO', 'HIGH', CURRENT_TIMESTAMP, CURRENT_TIMESTAMP, CURRENT_TIMESTAMP + INTERVAL '3' DAY, NULL, 1, 1);

INSERT INTO tasks (title, description, status, priority, createdAt, updatedAt, dueDate, completedAt, category_id, user_id) VALUES ('Implement task filtering', 'Add filters by status and priority', 'IN_PROGRESS', 'MEDIUM', CURRENT_TIMESTAMP, CURRENT_TIMESTAMP, CURRENT_TIMESTAMP + INTERVAL '7' DAY, NULL, 1, 2);

INSERT INTO tasks (title, description, status, priority, createdAt, updatedAt, dueDate, completedAt, category_id, user_id) VALUES ('Buy groceries', 'Milk, eggs, bread', 'COMPLETED', 'LOW', CURRENT_TIMESTAMP, CURRENT_TIMESTAMP, NULL, CURRENT_TIMESTAMP, 2, 1);

INSERT INTO task_tags (task_id, tag_id) SELECT t.id, tg.id FROM tasks t JOIN tags tg ON tg.name = 'urgent'    WHERE t.title = 'Fix login bug';

INSERT INTO task_tags (task_id, tag_id) SELECT t.id, tg.id FROM tasks t JOIN tags tg ON tg.name = 'backend'   WHERE t.title = 'Fix login bug';

INSERT INTO task_tags (task_id, tag_id) SELECT t.id, tg.id FROM tasks t JOIN tags tg ON tg.name = 'bug'       WHERE t.title = 'Fix login bug';

INSERT INTO task_tags (task_id, tag_id) SELECT t.id, tg.id FROM tasks t JOIN tags tg ON tg.name = 'frontend'  WHERE t.title = 'Implement task filtering';

INSERT INTO task_tags (task_id, tag_id) SELECT t.id, tg.id FROM tasks t JOIN tags tg ON tg.name = 'feature'   WHERE t.title = 'Implement task filtering';

INSERT INTO task_tags (task_id, tag_id) SELECT t.id, tg.id FROM tasks t JOIN tags tg ON tg.name = 'urgent'    WHERE t.title = 'Buy groceries';