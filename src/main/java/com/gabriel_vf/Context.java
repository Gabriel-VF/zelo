package com.gabriel_vf;

import com.gabriel_vf.Models.Prestador;

public abstract class Context {
	public static final double lat = -6.0010;
	public static final double lon = -40.2960;

	// Memória de prestadores favoritados ou desfavoritados
	public static Prestador ultimoPrestadorModificado;
	public static Boolean ultimoValorAlterado;
}
