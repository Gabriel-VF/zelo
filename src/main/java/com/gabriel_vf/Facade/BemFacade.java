package com.gabriel_vf.Facade;

import java.util.ArrayList;
import java.util.List;

import com.gabriel_vf.DatabaseConnection;
import com.gabriel_vf.Models.Bem;

import jakarta.persistence.EntityManager;

public class BemFacade implements Facade<Bem> {
	private static EntityManager em = DatabaseConnection.getEntityManager();

	@Override
	public List<Bem> getAll() {
		return em.createNativeQuery("SELECT * FROM bem", Bem.class).getResultList();

	}

	@Override
	public Bem find(int id) {
		return em.find(Bem.class, id);
	}

	@Override
	public void listar() {
		List<Bem> l = getAll();
		for (int i = 0; i < l.size(); i++) {
			System.out.println("  > Bem " + i + ": " + l.get(i));
		}
	}
}
