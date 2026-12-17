package com.gabriel_vf.Models;

import java.time.LocalDate;

import javax.naming.OperationNotSupportedException;

import com.gabriel_vf.Exceptions.TarefaInvalidaException;
import com.gabriel_vf.Strategy.VencimentoPorTempo;
import com.gabriel_vf.Strategy.VencimentoPorUnidade;
import com.gabriel_vf.Strategy.VencimentoPorUnidadeETempo;
import com.gabriel_vf.Strategy.VencimentoStrategy;
import com.gabriel_vf.Strategy.VencimentoStrategy.UltimaManutencao;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;

@Entity
@Table(name = "tarefa")
public class Tarefa {
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private int id;
	@Column(nullable = false)
	private String nome;
	private Double unidade;
	@Column(nullable = true)
	private LocalDate dataVencimento;
	@Column(nullable = true)
	private Integer regraDias;
	@Column(nullable = true)
	private Double regraUnidade;
	private String nomeUnidade; // Ex: km ou m
	@Column(nullable = true)
	private Double vencimentoUnidade;
	@Column(nullable = true)
	private LocalDate dataUltimaManutencao;
	@Column(nullable = true)
	private Double unidadeUltimaManutencao;
	@ManyToOne()
	@JoinColumn(name = "bem_id")
	private Bem bem;

	public Tarefa() {

	}

	public int getId() {
		return id;
	}

	public void setId(int id) {
		this.id = id;
	}

	public String getNome() {
		return nome;
	}

	public void setNome(String nome) {
		this.nome = nome;
	}

	public double getUnidade() {
		if (unidade == null) {
			return 0;
		}
		return unidade;
	}

	public void setUnidade(double u) {
		this.unidade = u;
	}

	public LocalDate getDataVencimento() {
		return dataVencimento;
	}

	public void setDataVencimento(LocalDate vencimentoData) {
		this.dataVencimento = vencimentoData;
	}

	public Double getVencimentoUnidade() {
		if (this.vencimentoUnidade == null) {
			return 0.0;
		}
		return vencimentoUnidade;
	}

	public void setVencimentoUnidade(Double vencimentoUnidade) {
		this.vencimentoUnidade = vencimentoUnidade;
	}

	public Double getRegraUnidade() {
		return regraUnidade;
	}

	public void setRegraUnidade(Double regraUnidade) {
		this.regraUnidade = regraUnidade;
	}

	public Integer getRegraDias() {
		if (regraDias == null) {
			return 0;
		}
		return regraDias;
	}

	public void setRegraDias(Integer regraDias) {
		this.regraDias = regraDias;
	}

	public String getNomeUnidade() {
		if (nomeUnidade == null || nomeUnidade.isEmpty()) {
			return "";
		}
		return nomeUnidade;
	}

	public void setNomeUnidade(String nomeUnidade) {
		this.nomeUnidade = nomeUnidade;
	}

	public void setDataUltimaManutencao(LocalDate dataUltimaManutencao) {
		this.dataUltimaManutencao = dataUltimaManutencao;
	}

	public Double getUnidadeUltimaManutencao() {
		return unidadeUltimaManutencao;
	}

	public void setUnidadeUltimaManutencao(Double unidadeUltimaManutencao) {
		this.unidadeUltimaManutencao = unidadeUltimaManutencao;
	}

	public void updateDataVencimento() throws OperationNotSupportedException {
		if (this.dataVencimento == null) {
			return;
		}
		this.dataVencimento = LocalDate.now().plusDays(regraDias);
		this.dataUltimaManutencao = LocalDate.now();
		System.out.println("Data de vencimento ajustada para " + regraDias + " dias a partir de hoje");
	}

	public void updateVencimentoUnidade() throws OperationNotSupportedException {
		if (this.regraUnidade == null || this.regraUnidade == 0) {
			return;
		}
		
		System.out.println("Vencimento de unidade ajustado para +" + regraUnidade + " a partir do valor atual");
		this.vencimentoUnidade = unidade + regraUnidade;
		this.unidadeUltimaManutencao = unidade;
	}

	public LocalDate getDataUltimaManutencao() {
		return dataUltimaManutencao;
	}

	public VencimentoStrategy getVencimentoStrategy() throws TarefaInvalidaException {
		if (this.regraUnidade != null && this.regraUnidade != 0 && this.regraDias != null && this.regraDias != 0) {
			return new VencimentoPorUnidadeETempo(regraDias);
		}

		if (this.regraDias != null && this.regraDias != 0) {
			return new VencimentoPorTempo();
		}

		if (this.regraUnidade == null && this.regraDias == null) {
			throw new TarefaInvalidaException("Tarefa não tem nenhum vencimento");
		}

		return new VencimentoPorUnidade();
	}

	public StatusVencimento avaliar() throws TarefaInvalidaException {
		return getVencimentoStrategy().avaliar(this,
				new UltimaManutencao(this.getDataUltimaManutencao(), getUnidadeUltimaManutencao()));
	}

	public static class Builder {
		private int id;
		private String nome;
		private double unidade = 0;
		private LocalDate dataVencimento;
		private int regraDias;
		private Double regraUnidade;
		private String nomeUnidade;
		private Double vencimentoUnidade;
		private LocalDate dataUltimaManutencao;
		private Double unidadeUltimaManutencao;

		public Builder id(int id) {
			this.id = id;
			return this;
		}

		public Builder nome(String nome) {
			this.nome = nome;
			return this;
		}

		public Builder unidade(Double unidade) {
			this.unidade = unidade;
			return this;
		}

		public Builder dataVencimento(LocalDate dataVencimento) {
			this.dataVencimento = dataVencimento;
			return this;
		}

		public Builder regraDias(Integer regraDias) {
			this.regraDias = regraDias;
			return this;
		}

		public Builder regraUnidade(Double regraUnidade) {
			this.regraUnidade = regraUnidade;
			return this;
		}

		public Builder nomeUnidade(String nomeUnidade) {
			this.nomeUnidade = nomeUnidade;
			return this;
		}

		public Builder vencimentoUnidade(Double vencimentoUnidade) {
			this.vencimentoUnidade = vencimentoUnidade;
			return this;
		}

		public Builder dataUltimaManutencao(LocalDate dataUltimaManutencao) {
			this.dataUltimaManutencao = dataUltimaManutencao;
			return this;
		}

		public Builder unidadeUltimaManutencao(Double unidadeUltimaManutencao) {
			this.unidadeUltimaManutencao = unidadeUltimaManutencao;
			return this;
		}

		public Tarefa build() throws TarefaInvalidaException {
			Tarefa tarefa = new Tarefa();
			tarefa.id = this.id;
			tarefa.nome = this.nome;
			tarefa.unidade = this.unidade;
			tarefa.dataVencimento = this.dataVencimento;
			tarefa.regraDias = this.regraDias;
			tarefa.regraUnidade = this.regraUnidade;
			tarefa.nomeUnidade = this.nomeUnidade;
			tarefa.vencimentoUnidade = this.vencimentoUnidade;
			tarefa.dataUltimaManutencao = this.dataUltimaManutencao;
			tarefa.unidadeUltimaManutencao = this.unidadeUltimaManutencao;

			try {
				// Verificar validade
				tarefa.getVencimentoStrategy();
			} catch (TarefaInvalidaException e) {
				throw e;
			}
			return tarefa;
		}
	}

	public Bem getBem() {
		return bem;
	}

	public void setBem(Bem bem) {
		this.bem = bem;
	}
}