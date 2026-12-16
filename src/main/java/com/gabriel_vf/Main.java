package com.gabriel_vf;

import com.gabriel_vf.Models.TestEntity;

import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityManagerFactory;
import jakarta.persistence.Persistence;

public class Main {
    public static void main(String[] args) {
        System.out.println("Hello world!");
        TestEntity te = new TestEntity();
        EntityManagerFactory emf = Persistence.createEntityManagerFactory("zeloPU");
        EntityManager em = emf.createEntityManager();
        te.id = 4;
        em.getTransaction().begin();
        em.persist(te);

        em.getTransaction().commit();
        em.close();
        emf.close();
    }
}