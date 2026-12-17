package com.gabriel_vf.Facade;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;

import com.gabriel_vf.DatabaseConnection;
import com.gabriel_vf.Models.Prestador;

import jakarta.persistence.EntityManager;

public class PrestadorFacade implements Facade<Prestador> {
	private static EntityManager em = DatabaseConnection.getEntityManager();

	@Override
	public List<Prestador> getAll() {
		return em.createNativeQuery("SELECT * FROM prestador", Prestador.class).getResultList();

	}

	@Override
	public Prestador find(int id) {
		return em.find(Prestador.class, id);
	}

	public Prestador find(String nome) {
		return em.find(Prestador.class,
				em.createNativeQuery("SELECT * FROM prestador WHERE nome = " + nome, Prestador.class).getFirstResult());
	}

	public List<Prestador> sortMaisProximo() {
		List<Prestador> l = getAll();
		l.sort(Comparator.comparingDouble(Prestador::calcularDistancia));

		return l;
	}

	public List<Prestador> sortMaisProximo(List<Prestador> l) {
		l.sort(Comparator.comparingDouble(Prestador::calcularDistancia));

		return l;
	}

	public List<Prestador> sortNotas() {
		List<Prestador> l = getAll();
		l.sort(Comparator.comparingDouble(Prestador::getNota));

		return l;
	}

	public List<Prestador> sortNotas(List<Prestador> l) {
		l.sort(Comparator.comparingDouble(Prestador::getNota));

		return l;
	}

	public List<Prestador> sortNomes() {
		return em.createNativeQuery("SELECT * FROM prestador ORDER BY nome", Prestador.class).getResultList();
	}

	public List<Prestador> getPrestadoresProximos(double raioMaximo) {
		List<Prestador> l = getAll();
		List<Prestador> prestadoresProximos = new ArrayList<>();
		for (Prestador p : l) {
			if (p.calcularDistancia() == null) {
				continue;
			}
			if (p.calcularDistancia() <= raioMaximo) {
				prestadoresProximos.add(p);
			}
		}

		return prestadoresProximos;
	}

	public List<Prestador> getPrestadoresFavoritos() {
		return em.createNativeQuery("SELECT * FROM prestador WHERE favorito = TRUE", Prestador.class).getResultList();
	}

	@Override
	public void listar() {
		List<Prestador> l = getAll();
		for (int i = 0; i < l.size(); i++) {
			System.out.println("| Prestador[" + l.get(i).getId() + "]: " + l.get(i).getNome());
		}
	}
}
