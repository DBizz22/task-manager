package com.dbizz.taskmanager.dto;

import com.dbizz.taskmanager.entity.Tag;
import com.dbizz.taskmanager.exception.ValidationException;
import com.dbizz.taskmanager.util.DateTimeUtil;
import com.dbizz.taskmanager.util.IDValidator;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Positive;
import lombok.Builder;

@Builder
public record TagDTO(
        @Positive(message = "Invalid ID")
        Long id,

        @NotBlank(message = "Empty Tag Name")
        String name,

        @Pattern(regexp = DateTimeUtil.DateTimeRegex,
                message = "Invalid CreatedAt DateTime Format. Use yyyy-MM-dd HH:mm:ss")
        String createdAt,

        Integer taskCount
) {

//    public static class TagDTOBuilder{
//        private long id;
//        private String createdAt;
//
//        public TagDTOBuilder id(long id) throws ValidationException {
//            IDValidator.validate(id);
//            this.id=id;
//            return this;
//        }
//
//        public TagDTOBuilder updatedAt(String createdAt) throws ValidationException {
//            DateTimeUtil.validate(createdAt);
//            this.createdAt=createdAt;
//            return this;
//        }
//    }

    public static TagDTO fromEntity(Tag tag){
        return TagDTO.builder()
                .id(tag.getId())
                .name(tag.getName())
                .createdAt(DateTimeUtil.convert(tag.getCreatedAt()))
                .build();
    }
}
