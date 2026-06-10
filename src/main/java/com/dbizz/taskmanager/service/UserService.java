package com.dbizz.taskmanager.service;


import com.dbizz.taskmanager.dto.TaskDTO;
import com.dbizz.taskmanager.dto.UserDTO;
import com.dbizz.taskmanager.entity.Task;
import com.dbizz.taskmanager.entity.User;
import com.dbizz.taskmanager.exception.ValidationException;
import com.dbizz.taskmanager.repo.TaskRepo;
import com.dbizz.taskmanager.repo.UserRepo;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import lombok.SneakyThrows;

import java.util.List;

@ApplicationScoped
public class UserService {

    @Inject
    private UserRepo userRepo;

    @Inject
    private TaskRepo taskRepo;

    public UserDTO createUser(UserDTO userDTO) {
        User newUser=User.builder()
                        .username(userDTO.username())
                        .email(userDTO.email())
                        .firstName(userDTO.firstname())
                        .lastName(userDTO.lastname())
                        .build();
        userRepo.save(newUser);
        return UserDTO.fromEntity(newUser);
    }


    @SneakyThrows
    public UserDTO updateUser(Long id,UserDTO userDTO) {
        User userToUpdate = userRepo.findById(id);
        List<Task> tasks = taskRepo.findByUserId(id);
        userToUpdate.setUsername(userDTO.username());
        userToUpdate.setEmail(userDTO.email());
        userToUpdate.setFirstName(userDTO.firstname());
        userToUpdate.setLastName(userDTO.lastname());
        userToUpdate.setTasks(tasks);
        userRepo.update(userToUpdate);
        return UserDTO.fromEntity(userToUpdate);
    }

    @SneakyThrows
    public List<UserDTO> getAllUsers() {
        return userRepo.findAll()
                .stream()
                .map(UserDTO::fromEntity)
                .toList();
    }

    @SneakyThrows
    public UserDTO getUser(long id) {
        User user= userRepo.findById(id);
        return UserDTO.fromEntity(user);
    }

    @SneakyThrows
    public List<TaskDTO> getUserTasks(Long id) {
        return taskRepo.findByUserId(id)
                .stream()
                .map(TaskDTO::fromEntity)
                .toList();
    }
}
