package com.dbizz.taskmanager.service;

import com.dbizz.taskmanager.dto.TagDTO;
import com.dbizz.taskmanager.dto.TaskDTO;
import com.dbizz.taskmanager.entity.Tag;
import com.dbizz.taskmanager.entity.Task;
import com.dbizz.taskmanager.repo.TagRepo;
import com.dbizz.taskmanager.repo.TaskRepo;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;

import java.util.HashSet;
import java.util.List;
import java.util.Set;
import java.util.stream.Collectors;

@ApplicationScoped
public class TagService {

    @Inject
    private TagRepo tagRepo;

    @Inject
    private TaskRepo taskRepo;

    public TagDTO createTag(TagDTO tagDTO){
        Tag tag = Tag.builder()
                .name(tagDTO.name())
                .build();

        tagRepo.save(tag);
        return TagDTO.fromEntity(tag);
    }

    public TagDTO updateTag(Long id, TagDTO tagDTO){
        Tag tag = tagRepo.findById(id);
        tag.setName(tagDTO.name());
        tagRepo.update(tag);
        return TagDTO.fromEntity(tag);
    }

    public TagDTO getByTagId(Long id){
        Tag tag = tagRepo.findById(id);
        return TagDTO.fromEntity(tag);
    }

    public TagDTO searchTags(String keyword){
        Tag tag = tagRepo.findByName(keyword);
        return TagDTO.fromEntity(tag);
    }

    public List<TagDTO> getAllTags(){
        List<Tag> tags = tagRepo.findAll();
        return tags.stream()
                .map(TagDTO::fromEntity)
                .toList();
    }

    public void deleteTag(Long id){
        tagRepo.delete(id);
    }

    public List<TagDTO> getPopularTags(int limit){
        List<Tag> tags = tagRepo.findPopularTags(limit);
        return tags.stream()
                .map(TagDTO::fromEntity)
                .toList();
    }

    public TagDTO getOrCreateTag(String name){
        Tag tag = tagRepo.findOrCreate(name);
        return TagDTO.fromEntity(tag);
    }

    public List<TaskDTO> getTasksByTag(Long tagId){
        List<Task> tasks = taskRepo.findByTagId(tagId);
        return tasks.stream()
                .map(TaskDTO::fromEntity)
                .toList();
    }
}
