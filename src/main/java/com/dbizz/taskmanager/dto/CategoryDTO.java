package com.dbizz.taskmanager.dto;

import com.dbizz.taskmanager.entity.Category;
import com.dbizz.taskmanager.exception.ValidationException;
import com.dbizz.taskmanager.util.DateTimeUtil;
import com.dbizz.taskmanager.util.IDValidator;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Positive;
import lombok.Builder;

import java.util.Date;

@Builder
public record CategoryDTO(
        @Positive(message = "Invalid ID")
        Long id,

        @NotBlank(message = "Empty Category Name")
        String name,

        String description,
        String color,

        @Pattern(regexp = DateTimeUtil.DateTimeRegex,
                message = "Invalid CreatedAt DateTime Format. Use yyyy-MM-dd HH:mm:ss")
        String createdAt,

        Integer taskCount
) {

//    public static class CategoryDTOBuilder{
//        private long id;
//        private String createdAt;
//
//        public CategoryDTOBuilder id(long id) throws ValidationException {
//            IDValidator.validate(id);
//            this.id=id;
//            return this;
//        }
//
//        public CategoryDTOBuilder createdAt(String createdAt) throws ValidationException {
//            DateTimeUtil.validate(createdAt);
//            this.createdAt=createdAt;
//            return this;
//        }
//    }

    public static CategoryDTO fromEntity(Category category){
        return CategoryDTO.builder()
                .id(category.getId())
                .name(category.getName())
                .description(category.getDescription())
                .color(category.getColor())
                .createdAt(DateTimeUtil.convert(category.getCreatedAt()))
                .build();
    }
}
