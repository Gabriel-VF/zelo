package com.gabriel_vf.Facade;

import java.util.List;

import com.gabriel_vf.DatabaseConnection;
import com.gabriel_vf.Models.Bem;
import com.gabriel_vf.Models.Tarefa;

import jakarta.persistence.EntityManager;

public class TarefaFacade implements Facade<Tarefa> {
	private static EntityManager em = DatabaseConnection.getEntityManager();

	@Override
	public List<Tarefa> getAll() {
		return em.createNativeQuery("SELECT * FROM tarefa", Tarefa.class).getResultList();
	}

	@Override
	public Tarefa find(int id) {
		return em.find(Tarefa.class, id);
	}

	public Tarefa find(String nome) {
		return em.find(Tarefa.class, em.createNativeQuery("SELECT * FROM tarefa WHERE nome = " + nome, Tarefa.class).getFirstResult());
	}

	@Override
	public void listar() {
		List<Tarefa> l = getAll();
		for (int i = 0; i < l.size(); i++) {
			System.out.println("  > Tarefa " + i + ": " + l.get(i));
		}
	}

}
