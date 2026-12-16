package com.gabriel_vf.Strategy;

import java.time.LocalDate;

import com.gabriel_vf.Models.StatusVencimento;
import com.gabriel_vf.Models.Tarefa;

public class VencimentoPorUnidade extends VencimentoStrategy {
	private int regraVencimento;

	public VencimentoPorUnidade(int regraVencimento) {
		this.regraVencimento = regraVencimento;
	}

	@Override
	public StatusVencimento avaliar(Tarefa t, UltimaManutencao um) {
		if (t.getUnidade() > t.getVencimentoUnidade()) {
			return StatusVencimento.VENCIDO;
		}

		return StatusVencimento.EM_DIA;
	}
	
}
