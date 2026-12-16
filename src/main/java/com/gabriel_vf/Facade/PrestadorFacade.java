package com.gabriel_vf.Facade;

import com.gabriel_vf.DatabaseConnection;

import jakarta.persistence.EntityManager;

public class PrestadorFacade {
	private static EntityManager em = DatabaseConnection.getEntityManager();
	
}
