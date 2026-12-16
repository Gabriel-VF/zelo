package com.gabriel_vf.Exceptions;

public class TarefaInvalidaException extends Exception {
	public TarefaInvalidaException(String err) {
		super("Tarefa criada é inválida: " + err);
	}
}
