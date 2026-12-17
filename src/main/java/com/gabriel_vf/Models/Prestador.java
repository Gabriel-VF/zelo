package com.gabriel_vf.Models;

import com.gabriel_vf.Context;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table(name = "prestador")
public class Prestador {
	public int getId() {
		return id;
	}

	public String getNome() {
		return nome;
	}

	public String getCategoria() {
		return categoria;
	}

	public void setCategoria(String categoria) {
		this.categoria = categoria;
	}

	public void setId(int id) {
		this.id = id;
	}

	public void setNome(String nome) {
		this.nome = nome;
	}

	public void setTelefone(String telefone) {
		this.telefone = telefone;
	}

	public void setLatitude(Double latitude) {
		this.latitude = latitude;
	}

	public void setLongitude(Double longitude) {
		this.longitude = longitude;
	}

	public void setNota(Double nota) {
		this.nota = nota;
	}

	public String getTelefone() {
		return telefone;
	}

	public double getLatitude() {
		return latitude;
	}

	public double getLongitude() {
		return longitude;
	}

	public double getNota() {
		return nota;
	}

	public boolean isFavorito() {
		return favorito;
	}

	public void setFavorito(boolean favorito) {
		this.favorito = favorito;
	}

	public void toggleFavorito() {
		if (this.favorito == null) {
			this.favorito = true;
		}
		this.favorito = !this.favorito;
	}

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private int id;
	@Column(nullable = false, unique = true)
	private String nome;
@	Column(nullable = true)
	private String categoria;
	@Column(nullable = true)
	private String telefone;
	@Column(nullable = true)
	private Double latitude;
	@Column(nullable = true)
	private Double longitude;
	@Column(nullable = true)
	private Double nota;
	@Column(nullable = true)
	private Boolean favorito = false;

	public Double calcularDistancia() {
		if (longitude == null || latitude == null) {
			return null;
		}
		return haversine(latitude, longitude, Context.lat, Context.lon);
	}

	// Credito: geeksforgeeks
	private static double haversine(double lat1, double lon1,
			double lat2, double lon2) {
		// distance between latitudes and longitudes
		double dLat = Math.toRadians(lat2 - lat1);
		double dLon = Math.toRadians(lon2 - lon1);

		// convert to radians
		lat1 = Math.toRadians(lat1);
		lat2 = Math.toRadians(lat2);

		// apply formulae
		double a = Math.pow(Math.sin(dLat / 2), 2) +
				Math.pow(Math.sin(dLon / 2), 2) *
						Math.cos(lat1) *
						Math.cos(lat2);
		double rad = 6371;
		double c = 2 * Math.asin(Math.sqrt(a));
		return rad * c;
	}
}

 // -50.994930241616725, -40.29308559676611