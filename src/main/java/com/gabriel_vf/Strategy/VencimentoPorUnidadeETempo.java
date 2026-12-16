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
		
		if (t.getUnidade() > um.unidade() + regraVencimento) {
			return StatusVencimento.VENCIDO;
		}
		if (LocalDate.now().isAfter(t.getDataVencimento())) {
			return StatusVencimento.VENCIDO;
		}

		return StatusVencimento.EM_DIA;
	}

}
