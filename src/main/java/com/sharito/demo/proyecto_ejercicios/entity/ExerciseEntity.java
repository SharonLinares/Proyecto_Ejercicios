package com.sharito.demo.proyecto_ejercicios.entity;

import com.sharito.demo.proyecto_ejercicios.enums.GroupEnum;
import com.sharito.demo.proyecto_ejercicios.enums.TargetMuscleEnum;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;

@Entity
public class ExerciseEntity {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long id;

	private String name;
	private String description;

	@Enumerated(EnumType.STRING)
	@Column(name = "exercise_group")
	private GroupEnum group;

	@Enumerated(EnumType.STRING)
	private TargetMuscleEnum muscle;

	public ExerciseEntity() {
		super();
	}

	public ExerciseEntity(Long id, String name, String description, GroupEnum group, TargetMuscleEnum muscle) {
		super();
		this.id = id;
		this.name = name;
		this.description = description;
		this.group = group;
		this.muscle = muscle;
	}

	public Long getId() {
		return id;
	}

	public void setId(Long id) {
		this.id = id;
	}

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	public String getDescription() {
		return description;
	}

	public void setDescription(String description) {
		this.description = description;
	}

	public GroupEnum getGroup() {
		return group;
	}

	public void setGroup(GroupEnum group) {
		this.group = group;
	}

	public TargetMuscleEnum getMuscle() {
		return muscle;
	}

	public void setMuscle(TargetMuscleEnum muscle) {
		this.muscle = muscle;
	}

}
