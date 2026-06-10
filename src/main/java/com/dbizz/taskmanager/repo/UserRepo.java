package com.dbizz.taskmanager.repo;

import com.dbizz.taskmanager.entity.User;
import com.dbizz.taskmanager.util.JPAUtil;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityTransaction;

import java.util.List;

@ApplicationScoped
public class UserRepo implements GenericRepo<User>{
    @Override
    public void save(User user) {
        try(EntityManager em = JPAUtil.getEntityManager()){
            EntityTransaction tx = em.getTransaction();
            try{
                tx.begin();
                em.persist(user);
                tx.commit();
            } catch (Exception e) {
                if(tx.isActive())
                    tx.rollback();
                throw e;
            }
        }
    }

    @Override
    public void update(User userToUpdate) {
        try(EntityManager em =JPAUtil.getEntityManager()){
            EntityTransaction tx = em.getTransaction();
            try{
                tx.begin();
                if(!em.contains(userToUpdate))
                    em.merge(userToUpdate);
                tx.commit();
            } catch (Exception e) {
                if(tx.isActive())
                    tx.rollback();
                throw e;
            }
        }

    }

    @Override
    public User findById(Long id) {
        try(EntityManager em =JPAUtil.getEntityManager()){
            return em.find(User.class, id);
        }
    }

    @Override
    public List<User> findAll() {
        try(EntityManager em =JPAUtil.getEntityManager()){
            return em.createQuery("select u from User u order by u.createdAt asc",User.class)
                    .getResultList();
        }
    }

    @Override
    public void delete(Long id) {
        try(EntityManager em =JPAUtil.getEntityManager()){
            EntityTransaction tx = em.getTransaction();
            try{
                tx.begin();
                User user = em.find(User.class, id);
                if(user != null){
                    em.remove(user);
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
            return em.createQuery("select count(u) from User u",Long.class)
                    .getSingleResult();
        }
    }

    public Long taskCountByUser(Long id) {
        try(EntityManager em =JPAUtil.getEntityManager()){
            return em.createQuery("select count(t) from Task t where t.user.id= :id",Long.class)
                    .setParameter("id",id)
                    .getSingleResult();
        }
    }

    public void findByUsername(String username) {
        try(EntityManager em =JPAUtil.getEntityManager()){
            em.createQuery("select u from User u where u.username = :username",User.class)
                    .setParameter("username",username)
                    .getSingleResult();
        }
    }

    public void findByEmail(String email) {
        try(EntityManager em =JPAUtil.getEntityManager()){
            em.createQuery("select u from User u where u.email = :email",User.class)
                    .setParameter("email",email)
                    .getSingleResult();
        }
    }
}
