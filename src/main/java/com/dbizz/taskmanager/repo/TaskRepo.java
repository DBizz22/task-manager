package com.dbizz.taskmanager.repo;

import com.dbizz.taskmanager.entity.Status;
import com.dbizz.taskmanager.entity.Task;
import com.dbizz.taskmanager.util.JPAUtil;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityTransaction;

import java.time.LocalDateTime;
import java.util.List;
import com.dbizz.taskmanager.entity.User;
import com.dbizz.taskmanager.entity.Tag;
import com.dbizz.taskmanager.entity.Category;
import java.util.HashSet;
import java.util.Set;
import java.util.stream.Collectors;

@ApplicationScoped
public class TaskRepo implements GenericRepo<Task>{

    @Override
    public void save(Task task) {
        try(EntityManager em =JPAUtil.getEntityManager()){
            EntityTransaction tx = em.getTransaction();
            try{
                tx.begin();
                // associations are loaded in other persistence contexts, so they
                // arrive here detached; re-attach them before persisting the task
                if(task.getUser() != null)
                    task.setUser(em.merge(task.getUser()));
                if(task.getCategory() != null)
                    task.setCategory(em.merge(task.getCategory()));
                if(task.getTags() != null){
                    Set<Tag> managedTags = task.getTags().stream()
                            .map(em::merge)
                            .collect(Collectors.toSet());
                    task.setTags(managedTags);
                }
                em.persist(task);
                tx.commit();
            } catch (Exception e) {
                if(tx.isActive())
                    tx.rollback();
                throw e;
            }
        }
    }

    @Override
    public void update(Task task) {
        try(EntityManager em =JPAUtil.getEntityManager()){
            EntityTransaction tx = em.getTransaction();
            try{
                tx.begin();
                if(!em.contains(task))
                    em.merge(task);
                tx.commit();
            } catch (Exception e) {
                if(tx.isActive())
                    tx.rollback();
                throw e;
            }
        }
    }

    @Override
    public Task findById(Long id) {
        try(EntityManager em =JPAUtil.getEntityManager()){
            return em.find(Task.class, id);
        }
    }

    @Override
    public List<Task> findAll() {
        try(EntityManager em =JPAUtil.getEntityManager()){
            return em.createQuery("select t from Task t order by t.createdAt asc",Task.class)
                    .getResultList();
        }
    }

    @Override
    public void delete(Long id) {
        try(EntityManager em =JPAUtil.getEntityManager()){
            EntityTransaction tx = em.getTransaction();
            try{
                tx.begin();
                Task task = em.find(Task.class, id);
                if(task != null) {
                    // remove bidirectional references so JPA can clean up join table and parent collections
                    if(task.getUser() != null) {
                        User u = task.getUser();
                        // remove task from user's collection
                        u.getTasks().removeIf(t -> t.getId() != null && t.getId().equals(task.getId()));
                    }

                    if(task.getCategory() != null) {
                        Category c = task.getCategory();
                        c.getTasks().removeIf(t -> t.getId() != null && t.getId().equals(task.getId()));
                    }

                    // For tags, update inverse side as well
                    for(Tag tag : new HashSet<>(task.getTags())){
                        tag.getTasks().removeIf(t -> t.getId() != null && t.getId().equals(task.getId()));
                    }
                    task.getTags().clear();

                    em.remove(task);
                }
                tx.commit();
            } catch (Exception e) {
                if(tx.isActive())
                    tx.rollback();
                throw e;
            }

        }
    }

    @Override
    public Long count() {
        try(EntityManager em =JPAUtil.getEntityManager()){
            return em.createQuery("select count(t) from Task t",Long.class)
                    .getSingleResult();
        }
    }

    public List<Task> findByStatus(String status) {
        try(EntityManager em =JPAUtil.getEntityManager()){
            return em.createQuery("select t from Task t where UPPER(t.status) like :status order by t.createdAt asc",Task.class)
                    .setParameter("status",status)
                    .getResultList();
        }
    }

    public List<Task> findByPriority(String priority) {
        try(EntityManager em =JPAUtil.getEntityManager()){
            return em.createQuery("select t from Task t where UPPER(t.priority) like :priority order by t.createdAt asc",Task.class)
                    .setParameter("priority",priority)
                    .getResultList();
        }
    }

    public List<Task> findByCategoryId(Long categoryId) {
        try(EntityManager em =JPAUtil.getEntityManager()){
            return em.createQuery("select t from Task t where t.category.id = :categoryId order by t.createdAt asc",Task.class)
                    .setParameter("categoryId",categoryId)
                    .getResultList();
        }
    }

    public List<Task> findByTagId(Long tagId) {
        try(EntityManager em =JPAUtil.getEntityManager()){
            return em.createQuery("select t from Task t join t.tags tag where tag.id = :tagId order by t.createdAt asc",Task.class)
                    .setParameter("tagId",tagId)
                    .getResultList();
        }
    }

    public List<Task> findByUserId(Long userId) {
        try(EntityManager em =JPAUtil.getEntityManager()){
            return em.createQuery("select t from Task t where t.user.id = :userId order by t.createdAt asc",Task.class)
                    .setParameter("userId",userId)
                    .getResultList();
        }
    }

    public List<Task> findOverdueTasks() {
        try(EntityManager em =JPAUtil.getEntityManager()){
            return em.createQuery("select t from Task t where t.dueDate < CURRENT_TIMESTAMP and t.status <> 'COMPLETED' order by t.dueDate asc",Task.class)
                    .getResultList();
        }
    }

    public List<Task> findTasksDueToday() {
        try (EntityManager em =JPAUtil.getEntityManager()){
            return em.createQuery("select t from Task t where FUNCTION('DATE', t.dueDate) = FUNCTION('DATE', CURRENT_TIMESTAMP) order by t.dueDate asc",Task.class)
                    .getResultList();
        }
    }

    public List<Task> findByDateRange(LocalDateTime start, LocalDateTime end) {
        try(EntityManager em =JPAUtil.getEntityManager()){
            return em.createQuery("select t from Task t where t.createdAt between :start and :end order by t.createdAt asc",Task.class)
                    .setParameter("start",start)
                    .setParameter("end",end)
                    .getResultList();
        }
    }

    public List<Task> searchByTitle(String title) {
        try(EntityManager em =JPAUtil.getEntityManager()){
            return em.createQuery("select t from Task t where LOWER(t.title) like :title order by t.createdAt asc",Task.class)
                    .setParameter("title","%"+title.toLowerCase()+"%")
                    .getResultList();
        }
    }
}
