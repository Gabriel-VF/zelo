package com.gabriel_vf.Models;

import java.util.List;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.OneToMany;
import jakarta.persistence.Table;

@Entity
@Table(name = "bem")
public class Bem {
	@Id
	private int id;
	@Column(unique = true)
	private String nome;
	@OneToMany(mappedBy = "bem", cascade = CascadeType.REMOVE, orphanRemoval = true)
	private List<Tarefa> tarefas;
	private String local;
	@Column(unique = true, nullable = true)
	private String placa;
}
