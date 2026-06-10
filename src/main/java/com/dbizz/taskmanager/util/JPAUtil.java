package com.dbizz.taskmanager.util;

import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityManagerFactory;
import jakarta.persistence.Persistence;

public class JPAUtil {

    private static final EntityManagerFactory emf;

    static {
        emf= Persistence.createEntityManagerFactory("myPU");
    }

    public static EntityManager getEntityManager() {
        return emf.createEntityManager();
    }
}
