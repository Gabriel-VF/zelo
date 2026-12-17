package com.gabriel_vf.Strategy;

import java.time.LocalDate;

import com.gabriel_vf.Models.StatusVencimento;
import com.gabriel_vf.Models.Tarefa;

public abstract class VencimentoStrategy {
	public record UltimaManutencao(LocalDate data, Double unidade) {
	};

	public abstract StatusVencimento avaliar(Tarefa t, UltimaManutencao um);
}
