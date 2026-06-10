package com.dbizz.taskmanager.service;

import com.dbizz.taskmanager.dto.CategoryDTO;
import com.dbizz.taskmanager.dto.TaskDTO;
import com.dbizz.taskmanager.entity.Category;
import com.dbizz.taskmanager.entity.Task;
import com.dbizz.taskmanager.repo.CategoryRepo;
import com.dbizz.taskmanager.repo.TaskRepo;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import lombok.SneakyThrows;

import java.util.HashSet;
import java.util.List;
import java.util.Set;

@ApplicationScoped
public class CategoryService {

    @Inject
    private CategoryRepo categoryRepo;

    @Inject
    private TaskRepo taskRepo;

    public CategoryDTO createCategory(CategoryDTO categoryDTO){
        Category category = Category.builder()
                            .name(categoryDTO.name())
                            .description(categoryDTO.description())
                            .color(categoryDTO.color())
                            .build();
        categoryRepo.save(category);
        return CategoryDTO.fromEntity(category);
    }

    public CategoryDTO updateCategory(Long id,CategoryDTO categoryDTO){
        Category category = categoryRepo.findById(id);
        category.setName(categoryDTO.name());
        category.setDescription(categoryDTO.description());
        category.setColor(categoryDTO.color());
        categoryRepo.update(category);
        return CategoryDTO.fromEntity(category);
    }

    public List<CategoryDTO> getAllCategories(){
        return categoryRepo.findAll()
                           .stream()
                           .map(CategoryDTO::fromEntity)
                           .toList();
    }

    public CategoryDTO getCategory(Long id){
        Category category = categoryRepo.findById(id);
        return CategoryDTO.fromEntity(category);
    }

    public List<TaskDTO> getCategoryWithTasks(long id){
        return taskRepo.findByCategoryId(id)
                .stream()
                .map(TaskDTO::fromEntity)
                .toList();
    }

    public void deleteCategory(long id){
        categoryRepo.delete(id);
    }
}
