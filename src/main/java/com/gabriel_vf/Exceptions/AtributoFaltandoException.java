package com.gabriel_vf.Exceptions;

public class AtributoFaltandoException extends Exception {
	public AtributoFaltandoException(String nomeClasse, String attr) {
		super("Atributo " + attr + " faltando em classe " + nomeClasse);
	}
}
