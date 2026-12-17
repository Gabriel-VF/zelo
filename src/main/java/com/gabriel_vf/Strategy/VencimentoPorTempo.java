package com.gabriel_vf.Strategy;

import java.time.LocalDate;

import com.gabriel_vf.Models.StatusVencimento;
import com.gabriel_vf.Models.Tarefa;

public class VencimentoPorTempo extends VencimentoStrategy {

	@Override
	public StatusVencimento avaliar(Tarefa t, UltimaManutencao um) {
		if (LocalDate.now().isAfter(t.getDataVencimento())){
			return StatusVencimento.VENCIDO;
		}

		if (LocalDate.now().plusDays(7).isAfter(t.getDataVencimento())) {
			return StatusVencimento.PROXIMA;
		}

		return StatusVencimento.EM_DIA;
	}
	
}
