package com.gabriel_vf.Models;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table(name = "test_entity")
public class TestEntity {
	@Id
	@Column(name = "id")
	public int id;

	public TestEntity() {

	}
}
