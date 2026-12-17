package com.gabriel_vf.Strategy;

import com.gabriel_vf.Models.StatusVencimento;
import com.gabriel_vf.Models.Tarefa;

public class VencimentoPorUnidade extends VencimentoStrategy {

	@Override
	public StatusVencimento avaliar(Tarefa t, UltimaManutencao um) {
		if (t.getUnidade() > t.getVencimentoUnidade()) {
			return StatusVencimento.VENCIDO;
		}

		if (t.getUnidade() + t.getRegraUnidade() / 2 > t.getVencimentoUnidade()) {
			return StatusVencimento.PROXIMA;
		}

		return StatusVencimento.EM_DIA;
	}

}
