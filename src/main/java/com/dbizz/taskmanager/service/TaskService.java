package com.dbizz.taskmanager.service;

import com.dbizz.taskmanager.dto.TaskDTO;
import com.dbizz.taskmanager.entity.*;
import com.dbizz.taskmanager.exception.ResourceNotFoundException;
import com.dbizz.taskmanager.exception.ValidationException;
import com.dbizz.taskmanager.repo.CategoryRepo;
import com.dbizz.taskmanager.repo.TagRepo;
import com.dbizz.taskmanager.repo.TaskRepo;
import com.dbizz.taskmanager.repo.UserRepo;
import com.dbizz.taskmanager.util.DateTimeUtil;
import com.dbizz.taskmanager.util.IDValidator;
import com.dbizz.taskmanager.util.StringValidator;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;

import java.time.Clock;
import java.time.LocalDateTime;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
import java.util.stream.Collectors;

@ApplicationScoped
public class TaskService {

    @Inject
    private TaskRepo taskRepo;

    @Inject
    private UserRepo userRepo;

    @Inject
    private CategoryRepo categoryRepo;

    @Inject
    private TagRepo tagRepo;

    public TaskDTO create(TaskDTO taskDTO) throws Exception {
        Status status = Status.fromString(taskDTO.status());
        Priority priority = Priority.fromString(taskDTO.priority());
        User user = userRepo.findById(taskDTO.userId());
        Category category = categoryRepo.findByName(taskDTO.category());
        Set<Tag> tags = null;
        if(taskDTO.tags()!=null) {
             tags = taskDTO.tags().stream()
                    .map(tagStr -> tagRepo.findOrCreate(tagStr))
                    .collect(Collectors.toSet());
        }

        Task newTask = Task.builder()
                .title(taskDTO.title())
                .description(taskDTO.description())
                .status(status)
                .priority(priority)
                .user(user)
                .category(category)
                .tags(tags)
                .createdAt(LocalDateTime.now(Clock.systemUTC()))
                .dueDate(DateTimeUtil.convert(taskDTO.dueDate()))
                .build();

        taskRepo.save(newTask);

        return TaskDTO.fromEntity(newTask);
    }

    public TaskDTO updateTask(Long id,TaskDTO taskDTO) throws Exception {
        Task foundTask = taskRepo.findById(id);
        foundTask.setTitle(taskDTO.title());
        foundTask.setDescription(taskDTO.description());

        if (taskDTO.status() != null) {
            Status status = Status.fromString(taskDTO.status());
            foundTask.setStatus(status);
        }

        if (taskDTO.priority() != null) {
            Priority priority = Priority.fromString(taskDTO.priority());
            foundTask.setPriority(priority);
        }

        foundTask.setCompletedAt(DateTimeUtil.convert(taskDTO.completedAt()));;
        foundTask.setDueDate(DateTimeUtil.convert(taskDTO.dueDate()));

        if (taskDTO.category() != null) {
            Category category=categoryRepo.findByName(taskDTO.category());
            foundTask.setCategory(category);
        }

        if (taskDTO.tags() != null) {
            Set<Tag> tags = taskDTO.tags().stream()
                    .map(tagStr -> tagRepo.findOrCreate(tagStr))
                    .collect(Collectors.toSet());
            foundTask.setTags(tags);
        }

        taskRepo.update(foundTask);

        return TaskDTO.fromEntity(foundTask);
    }

    public void deleteTask(Long id){
        taskRepo.delete(id);
    }

    public TaskDTO getTaskById(Long id){
        Task foundTask = taskRepo.findById(id);
        return TaskDTO.fromEntity(foundTask);
    }

    public List<TaskDTO> getAllTasks() {
        List<Task> tasks = taskRepo.findAll();
        return tasks.stream()
                .map(TaskDTO::fromEntity)
                .toList();
    }

    public List<TaskDTO> getTaskByStatus(Status status) {
        List<Task> tasks = taskRepo.findByStatus(status.toString());
        return tasks.stream()
                .map(TaskDTO::fromEntity)
                .toList();
    }

    public List<TaskDTO> getTaskByPriority(Priority priority) {
        List<Task> tasks = taskRepo.findByPriority(priority.toString());

        return tasks.stream()
                .map(TaskDTO::fromEntity)
                .toList();
    }

    public TaskDTO markAsCompleted(Long id) {
        Task foundTask = taskRepo.findById(id);
        foundTask.setUpdatedAt(LocalDateTime.now(Clock.systemUTC()));
        foundTask.setCompletedAt(LocalDateTime.now(Clock.systemUTC()));
        foundTask.setStatus(Status.COMPLETED);
        taskRepo.update(foundTask);
        return TaskDTO.fromEntity(foundTask);
    }

    public TaskDTO assignCategory(Long taskId, Long categoryId)  {
        Task foundTask = taskRepo.findById(taskId);
        Category category = categoryRepo.findById(categoryId);
        foundTask.setCategory(category);
        foundTask.setUpdatedAt(LocalDateTime.now(Clock.systemUTC()));
        taskRepo.update(foundTask);
        return TaskDTO.fromEntity(foundTask);
    }

    public List<TaskDTO> getOverdueTasks() {
        List<Task> tasks = taskRepo.findOverdueTasks();
        return tasks.stream()
                .map(TaskDTO::fromEntity)
                .toList();
    }

    public List<TaskDTO> getTasksByTitle(String title){
        List<Task> tasks = taskRepo.searchByTitle(title);
        return tasks.stream()
                .map(TaskDTO::fromEntity)
                .toList();
    }
}
