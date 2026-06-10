package com.dbizz.taskmanager.dto;

import com.dbizz.taskmanager.entity.Category;
import com.dbizz.taskmanager.entity.Priority;
import com.dbizz.taskmanager.entity.Status;
import com.dbizz.taskmanager.entity.Task;
import com.dbizz.taskmanager.exception.ValidationException;
import com.dbizz.taskmanager.util.DateTimeUtil;
import com.dbizz.taskmanager.util.IDValidator;
import com.dbizz.taskmanager.util.StringValidator;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Positive;
import lombok.Builder;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Set;
import java.util.stream.Collectors;


@Builder
public record TaskDTO(
        @Positive(message = "Invalid ID")
        Long id,

        @Positive(message = "Invalid User ID")
        Long userId,

        @Pattern(regexp = StringValidator.TitleRegex,
        message = "Invalid Title")
        String title,

        String description,

        @Pattern(regexp = StringValidator.StatusRegex,
        message = "Invalid Status")
        String status,

        @Pattern(regexp = StringValidator.PriorityRegex,
        message = "Invalid Priority")
        String priority,

        @Pattern(regexp = DateTimeUtil.DateTimeRegex,
                message = "Invalid CreatedAt DateTime Format. Use yyyy-MM-dd HH:mm:ss")
        String createdAt,

        @Pattern(regexp = DateTimeUtil.DateTimeRegex,
                message = "Invalid UpdatedAt DateTime Format. Use yyyy-MM-dd HH:mm:ss")
        String updatedAt,

        @Pattern(regexp = DateTimeUtil.DateTimeRegex,
                message = "Invalid DueDate DateTime Format. Use yyyy-MM-dd HH:mm:ss")
        String dueDate,

        @Pattern(regexp = DateTimeUtil.DateTimeRegex,
                message = "Invalid CompletedAt DateTime Format. Use yyyy-MM-dd HH:mm:ss")
        String completedAt,

        @NotBlank(message = "Empty Category Name")
        String category,

        Set<String> tags
) {

//    public static class TaskDTOBuilder{
//        private long id;
//        private long userId;
//        private String title;
//        private String status;
//        private String priority;
//        private String createdAt;
//        private String updatedAt;
//        private String dueDate;
//        private String completedAt;
//
//        public TaskDTOBuilder id(long id) throws ValidationException {
//            IDValidator.validate(id);
//            this.id=id;
//            return this;
//        }
//
//        public TaskDTOBuilder userId(long userId) throws ValidationException {
//            IDValidator.validate(userId);
//            this.userId=userId;
//            return this;
//        }
//
//        public TaskDTOBuilder title(String title) throws ValidationException {
//            StringValidator.validateTitle(title);
//            this.title=title;
//            return this;
//        }
//
//        public TaskDTOBuilder status(String status) throws ValidationException {
//            try{
//                Status.fromString(status);
//            }catch (IllegalArgumentException e){
//                throw new ValidationException("Invalid Status : "+status);
//            }
//            this.status=status;
//            return this;
//        }
//
//        public TaskDTOBuilder priority(String priority) throws ValidationException {
//            try{
//                Priority.fromString(priority);
//            }catch (IllegalArgumentException e){
//                throw new ValidationException("Invalid Priority : "+priority);
//            }
//            this.priority=priority;
//            return this;
//        }
//
//        public TaskDTOBuilder createdAt(String createdAt) throws ValidationException {
//            DateTimeUtil.validate(createdAt);
//            this.createdAt=createdAt;
//            return this;
//        }
//
//        public TaskDTOBuilder updatedAt(String updatedAt) throws ValidationException {
//            DateTimeUtil.validate(updatedAt);
//            this.updatedAt=updatedAt;
//            return this;
//        }
//
//        public TaskDTOBuilder completedAt(String completedAt) throws ValidationException {
//            DateTimeUtil.validate(completedAt);
//            this.completedAt=completedAt;
//            return this;
//        }
//
//        public TaskDTOBuilder dueDate(String dueDate) throws ValidationException {
//            DateTimeUtil.validate(dueDate);
//            this.dueDate=dueDate;
//            return this;
//        }
//    }

    public static TaskDTO fromEntity(Task task){
        Set<String> tags = task.getTags()
                .stream()
                .map(Object::toString)
                .collect(Collectors.toSet());
        return TaskDTO.builder()
                .id(task.getId())
                .userId(task.getUser().getId())
                .title(task.getTitle())
                .description(task.getDescription())
                .status(task.getStatus().toString())
                .priority(task.getPriority().toString())
                .category(task.getCategory().toString())
                .tags(tags)
                .createdAt(DateTimeUtil.convert(task.getCreatedAt()))
                .updatedAt(DateTimeUtil.convert(task.getUpdatedAt()))
                .dueDate(DateTimeUtil.convert(task.getDueDate()))
                .completedAt(DateTimeUtil.convert(task.getCompletedAt()))
                .build();
    }
}
