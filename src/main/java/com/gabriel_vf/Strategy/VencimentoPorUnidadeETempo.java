package com.gabriel_vf.Strategy;

import java.time.LocalDate;

import com.gabriel_vf.Models.StatusVencimento;
import com.gabriel_vf.Models.Tarefa;

public class VencimentoPorUnidadeETempo extends VencimentoStrategy {
	private int regraVencimento;

	public VencimentoPorUnidadeETempo(int regraVencimento) {
		this.regraVencimento = regraVencimento;
	}
	
	@Override
	public StatusVencimento avaliar(Tarefa t, UltimaManutencao um) {

		if (t.getUnidade() > t.getVencimentoUnidade()) {
			return StatusVencimento.VENCIDO;
		}
		if (LocalDate.now().isAfter(t.getDataVencimento())) {
			return StatusVencimento.VENCIDO;
		}
		if (LocalDate.now().plusDays(7).isAfter(t.getDataVencimento())) {
			return StatusVencimento.PROXIMA;
		}
		if (t.getUnidade() + t.getRegraUnidade() / 2 > t.getVencimentoUnidade()) {
			return StatusVencimento.PROXIMA;
		}

		return StatusVencimento.EM_DIA;
	}

}
