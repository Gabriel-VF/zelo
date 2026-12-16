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
import jakarta.persistence.Transient;

@Entity
@Table(name = "tarefa")
public class Tarefa {
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private int id;
	@Column(nullable = false)
	private String nome;
	private double unidade = 0;
	private LocalDate dataVencimento;
	private int regraDias;
	private double regraUnidade;
	@Transient
	private String nomeUnidade; // Ex: km ou m
	private double vencimentoUnidade;
	private LocalDate dataUltimaManutencao;
	private double unidadeUltimaManutencao;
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

	public double getVencimentoUnidade() {
		return vencimentoUnidade;
	}

	public void setVencimentoUnidade(double vencimentoUnidade) {
		this.vencimentoUnidade = vencimentoUnidade;
	}

	public double getRegraUnidade() {
		return regraUnidade;
	}

	public void setRegraUnidade(double regraUnidade) {
		this.regraUnidade = regraUnidade;
	}

	public int getRegraDias() {
		return regraDias;
	}

	public void setRegraDias(int regraData) {
		this.regraDias = regraData;
	}

	public String getNomeUnidade() {
		return nomeUnidade;
	}

	public void setNomeUnidade(String nomeUnidade) {
		this.nomeUnidade = nomeUnidade;
	}

	public void setDataUltimaManutencao(LocalDate dataUltimaManutencao) {
		this.dataUltimaManutencao = dataUltimaManutencao;
	}

	public double getUnidadeUltimaManutencao() {
		return unidadeUltimaManutencao;
	}

	public void setUnidadeUltimaManutencao(double unidadeUltimaManutencao) {
		this.unidadeUltimaManutencao = unidadeUltimaManutencao;
	}

	public LocalDate updateDataVencimento() throws OperationNotSupportedException {
		if (this.dataVencimento == null) {
			throw new OperationNotSupportedException(
					"Tentativa de atualizar data de vencimento, mas tarefa não tem uma!");
		}
		this.dataVencimento = LocalDate.now().plusDays(regraDias);
		this.setVencimentoUnidade(regraUnidade);
		return this.dataVencimento;
	}

	public double updateVencimentoUnidade() throws OperationNotSupportedException {
		if (this.unidade == -1) {
			throw new OperationNotSupportedException("Tentativa de atualizar vencimento de unidade, mas tarefa não tem!");
		}

		this.vencimentoUnidade += unidade + regraUnidade;
		return this.vencimentoUnidade;
	}

	public LocalDate getDataUltimaManutencao() {
		return dataUltimaManutencao;
	}

	public VencimentoStrategy getVencimentoStrategy() throws TarefaInvalidaException {
		if (this.unidade != -1 && this.dataVencimento != null) {
			return new VencimentoPorUnidadeETempo(regraDias);
		}

		if (this.dataVencimento != null) {
			return new VencimentoPorTempo();
		}

		if (this.unidade == -1) {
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
		private double regraUnidade;
		private String nomeUnidade;
		private double vencimentoUnidade;
		private LocalDate dataUltimaManutencao;
		private double unidadeUltimaManutencao;

		public Builder id(int id) {
			this.id = id;
			return this;
		}

		public Builder nome(String nome) {
			this.nome = nome;
			return this;
		}

		public Builder unidade(double unidade) {
			this.unidade = unidade;
			return this;
		}

		public Builder dataVencimento(LocalDate dataVencimento) {
			this.dataVencimento = dataVencimento;
			return this;
		}

		public Builder regraDias(int regraDias) {
			this.regraDias = regraDias;
			return this;
		}

		public Builder regraUnidade(double regraUnidade) {
			this.regraUnidade = regraUnidade;
			return this;
		}

		public Builder nomeUnidade(String nomeUnidade) {
			this.nomeUnidade = nomeUnidade;
			return this;
		}

		public Builder vencimentoUnidade(double vencimentoUnidade) {
			this.vencimentoUnidade = vencimentoUnidade;
			return this;
		}

		public Builder dataUltimaManutencao(LocalDate dataUltimaManutencao) {
			this.dataUltimaManutencao = dataUltimaManutencao;
			return this;
		}

		public Builder unidadeUltimaManutencao(double unidadeUltimaManutencao) {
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