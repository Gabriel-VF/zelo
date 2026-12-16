package com.gabriel_vf.Models;

import java.util.List;

import jakarta.persistence.Column;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.OneToMany;

public class Bem {
	@Id
	private int id;
	@Column(unique = true)
	private String nome;
	@OneToMany
	@JoinColumn(name = "tarefas")
	private List<Tarefa> tarefas;
	private String local;
	@Column(unique = true, nullable = true)
	private String placa;
}
