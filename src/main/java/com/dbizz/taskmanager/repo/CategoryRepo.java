package com.dbizz.taskmanager.repo;

import com.dbizz.taskmanager.entity.Category;
import com.dbizz.taskmanager.entity.Task;
import com.dbizz.taskmanager.util.JPAUtil;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityTransaction;
import jakarta.ws.rs.core.Link;

import java.util.HashSet;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

@ApplicationScoped
public class CategoryRepo implements GenericRepo<Category> {


    @Override
    public void save(Category category) {
        try(EntityManager em = JPAUtil.getEntityManager()){
            EntityTransaction tx = em.getTransaction();
            try{
                tx.begin();
                em.persist(category);
                tx.commit();
            } catch (Exception e) {
                if(tx.isActive())
                    tx.rollback();
                throw e;
            }
        }
    }

    @Override
    public void update(Category category) {
        try(EntityManager em =JPAUtil.getEntityManager()){
            EntityTransaction tx = em.getTransaction();
            try{
                tx.begin();
                if(!em.contains(category))
                    em.merge(category);
                tx.commit();
            } catch (Exception e) {
                if(tx.isActive())
                    tx.rollback();
                throw e;
            }
        }
    }

    @Override
    public Category findById(Long id) {
        try(EntityManager em =JPAUtil.getEntityManager()){
            return em.find(Category.class, id);
        }
    }

    @Override
    public List<Category> findAll() {
        try(EntityManager em =JPAUtil.getEntityManager()){
            return em.createQuery("select c from Category c order by c.createdAt asc",Category.class)
                    .getResultList();
        }
    }

    @Override
    public void delete(Long id) {
        try(EntityManager em =JPAUtil.getEntityManager()){
            EntityTransaction tx = em.getTransaction();
            try{
                tx.begin();
                Category category = em.find(Category.class, id);
                if(category != null) {
                    // disassociate tasks from this category to match DB ON DELETE SET NULL
                    for(Task t : new HashSet<>(category.getTasks())){
                        t.setCategory(null);
                        // ensure owning side is updated in persistence context
                        if(!em.contains(t)){
                            em.merge(t);
                        }
                        category.getTasks().remove(t);
                    }
                    em.remove(category);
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
            return em.createQuery("select count(c) from Category c",Long.class)
                    .getSingleResult();
        }
    }

    public Category findByName(String name) {
        try (EntityManager em = JPAUtil.getEntityManager()) {
            return em.createQuery("select c from Category c where c.name = :name", Category.class)
                    .setParameter("name", name)
                    .getSingleResult();
        }
    }

    public Map<String,Long> findCategoriesWithTaskCount(){
        try(EntityManager em = JPAUtil.getEntityManager()){
            return em.createQuery("select c.name, count(t) from Category c left join c.tasks t group by c.name",
                            Object[].class)
                    .getResultList()
                    .stream()
                    .collect(Collectors.toMap(
                            row -> (String) row[0],
                            row -> (Long) row[1],
                            (a, b) -> a,
                            LinkedHashMap::new
                    ));
        }
    }
}
