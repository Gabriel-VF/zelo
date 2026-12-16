package com.gabriel_vf.Facade;

import java.util.List;

interface Facade<T> {
	public List<T> getAll();
	public T find(int id);
	public void listar();
}
