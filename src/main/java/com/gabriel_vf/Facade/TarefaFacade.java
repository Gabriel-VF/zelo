package com.gabriel_vf.Facade;

import java.time.LocalDate;
import java.time.temporal.ChronoUnit;
import java.util.List;

import com.gabriel_vf.DatabaseConnection;
import com.gabriel_vf.Exceptions.TarefaInvalidaException;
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
		return em.find(Tarefa.class,
				em.createNativeQuery("SELECT * FROM tarefa WHERE nome = " + nome, Tarefa.class).getFirstResult());
	}

	@Override
	public void listar() {
		List<Tarefa> l = getAll();
		for (int i = 0; i < l.size(); i++) {
			System.out.println("| Tarefa[" + l.get(i).getId() + "]: " + l.get(i).getNome());
		}
	}

	public void apresentarTarefa(Tarefa t) throws TarefaInvalidaException {
		long diferencaTemporal = 0;
		if (t.getDataVencimento() != null) {
			diferencaTemporal = ChronoUnit.DAYS.between(LocalDate.now(), t.getDataVencimento());
		}
		String format = "Tarefa: %s\n\tStatus: %s\n\tVencimento (data) em: %s (%s dias)\n\tA cada: %s dias\n\tUnidade atual: %s\n\tVencimento (unidade) em: %s (faltam %s)\n\tA cada: %s unidades\n\tRelativo ao bem: %s\n";
		System.out.println(
				String.format(format, t.getNome(), t.avaliar().toString(), t.getDataVencimento(), diferencaTemporal,
						t.getRegraDias(), t.getUnidade(), t.getVencimentoUnidade(),
						t.getVencimentoUnidade() - t.getUnidade(),
						t.getRegraUnidade(),
						t.getBem().getNome()));

	} // -5.994930241616725, -40.29308559676611
}