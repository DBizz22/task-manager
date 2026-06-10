package com.dbizz.taskmanager.dto;

import com.dbizz.taskmanager.entity.User;
import com.dbizz.taskmanager.exception.ValidationException;
import com.dbizz.taskmanager.util.DateTimeUtil;
import com.dbizz.taskmanager.util.IDValidator;
import com.dbizz.taskmanager.util.StringValidator;
import jakarta.validation.constraints.*;
import lombok.Builder;

@Builder
public record UserDTO(
        @Positive(message = "Invalid ID")
        Long id,

        @Pattern(regexp = StringValidator.UsernameRegex,message = "Invalid Username")
        @NotBlank(message = "Empty Username")
        String username,

        @Email(message = "Invalid Email")
        String email,

        @NotBlank(message = "Empty Firstname")
        String firstname,

        @NotBlank(message = "Empty Lastname")
        String lastname,

//        @Pattern(regexp = DateTimeUtil.DateTimeRegex,
//        message = "Invalid CreatedAt DateTime Format. Use yyyy-MM-dd HH:mm:ss")
        String createdAt,

        Integer taskCount
) {

//    public static class UserDTOBuilder{
//
//        private long id;
//        private String email;
//        private String createdAt;
//        private String firstname;
//        private String lastname;
//
//        public UserDTOBuilder id(long id) throws ValidationException {
//            IDValidator.validate(id);
//            this.id=id;
//            return this;
//        }
//
//        public UserDTOBuilder username(String username) throws ValidationException{
//            StringValidator.validateUsername(username);
//            this.username=username;
//            return this;
//        }
//
//        public UserDTOBuilder email(String email)throws ValidationException{
//            StringValidator.validateEmail(email);
//            this.email=email;
//            return this;
//        }
//
//        public UserDTOBuilder firstname(String firstname)throws ValidationException{
//            if(firstname==null||firstname.isBlank())
//                throw new ValidationException("Empty Firstname");
//            this.firstname=firstname;
//            return this;
//        }
//
//        public UserDTOBuilder lastname(String lastname)throws ValidationException{
//            if(lastname==null||lastname.isBlank())
//                throw new ValidationException("Empty Lastname");
//            this.lastname=lastname;
//            return this;
//        }
//
//        public UserDTOBuilder createdAt(String createdAt) throws ValidationException {
//            DateTimeUtil.validate(createdAt);
//            this.createdAt=createdAt;
//            return this;
//        }
//
//    }

    public static UserDTO fromEntity(User user){
        return UserDTO.builder()
                .id(user.getId())
                .username(user.getUsername())
                .email(user.getEmail())
                .firstname(user.getFirstName())
                .lastname(user.getLastName())
                .createdAt(DateTimeUtil.convert(user.getCreatedAt()))
                .build();
    }
}
