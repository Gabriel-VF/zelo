package com.gabriel_vf;

import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityManagerFactory;
import jakarta.persistence.Persistence;

public final class DatabaseConnection {
	private static EntityManagerFactory emf = Persistence.createEntityManagerFactory("zeloPU");
	private static EntityManager em = emf.createEntityManager();

	public static EntityManager getEntityManager() {
		return em;
	}

	public static void save(Object o) {
		em.getTransaction().begin();
		em.persist(o);
		em.getTransaction().commit();
	}

	public static void closeConnection() {
		emf.close();
		em.close();
	}
}
