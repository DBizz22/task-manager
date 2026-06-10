package com.dbizz.taskmanager.repo;


import com.dbizz.taskmanager.entity.Tag;
import com.dbizz.taskmanager.entity.Task;
import com.dbizz.taskmanager.util.JPAUtil;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityTransaction;
import jakarta.persistence.NoResultException;

import java.util.List;

@ApplicationScoped
public class TagRepo implements GenericRepo<Tag> {
    @Override
    public void save(Tag entity) {
        try (EntityManager em= JPAUtil.getEntityManager()){
            EntityTransaction tx=em.getTransaction();
            try {
                tx.begin();
                em.persist(entity);
                tx.commit();
            } catch (Exception e) {
                if(tx.isActive())
                    tx.rollback();
                throw e;
            }
        }

    }

    @Override
    public void update(Tag entity) {
        try(EntityManager em = JPAUtil.getEntityManager()){
            EntityTransaction tx = em.getTransaction();
            try{
                tx.begin();
                if(!em.contains(entity))
                    em.merge(entity);
                tx.commit();
            } catch (Exception e) {
                if(tx.isActive())
                    tx.rollback();
                throw e;
            }
        }
    }

    @Override
    public Tag findById(Long id) {
        try(EntityManager em = JPAUtil.getEntityManager()){
            return em.find(Tag.class,id);
        }
    }

    @Override
    public List<Tag> findAll() {
        try(EntityManager em = JPAUtil.getEntityManager()){
            return em.createQuery("select t from Tag t",Tag.class)
                    .getResultList();
        }
    }

    @Override
    public void delete(Long id) {
        try(EntityManager em = JPAUtil.getEntityManager()){
            EntityTransaction tx = em.getTransaction();
            try{
                tx.begin();;
                Tag tag = em.find(Tag.class,id);
                if(tag!=null)
                    em.remove(tag);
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
        try(EntityManager em = JPAUtil.getEntityManager()){
            return em.createQuery("select count(t) from Tag t",Long.class)
                    .getSingleResult();
        }
    }

    public Tag findByName(String name){
        try(EntityManager em = JPAUtil.getEntityManager()){
            return em.createQuery("select t from Tag t where t.name = :name",Tag.class)
                    .setParameter("name",name)
                    .getSingleResult();
        }
    }

    public List<Tag> findByTask(Long taskId){
        try(EntityManager em = JPAUtil.getEntityManager()){
            return em.createQuery("select t from Tag t join t.tasks task where task.id = :taskId", Tag.class)
                    .setParameter("taskId",taskId)
                    .getResultList();
        }
    }

    public List<Tag> findPopularTags(int limit){
        try(EntityManager em = JPAUtil.getEntityManager()){
            return em.createQuery("select t from Tag t join t.tasks task group by t order by count(task.id) desc", Tag.class)
                    .setMaxResults(limit)
                    .getResultList();
        }
    }

    public Tag findOrCreate(String name){

        try{
            Tag tag = findByName(name);
            return tag;
        }catch (NoResultException e){
            Tag tag = Tag.builder()
                      .name(name)
                      .build();
            save(tag);
            return tag;
        }
    }
}
