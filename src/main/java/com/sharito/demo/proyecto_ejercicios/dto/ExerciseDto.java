package com.sharito.demo.proyecto_ejercicios.dto;

import com.sharito.demo.proyecto_ejercicios.enums.GroupEnum;
import com.sharito.demo.proyecto_ejercicios.enums.TargetMuscleEnum;

public class ExerciseDto {

	private Long id;
	private String name;
	private String descripcion;
	private GroupEnum group;
	private TargetMuscleEnum targetMuscle;

	public ExerciseDto() {
		super();
	}

	public ExerciseDto(Long id, String name, String descripcion, GroupEnum group, TargetMuscleEnum targetMuscle) {
		super();
		this.id = id;
		this.name = name;
		this.descripcion = descripcion;
		this.group = group;
		this.targetMuscle = targetMuscle;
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

	public String getDescripcion() {
		return descripcion;
	}

	public void setDescripcion(String descripcion) {
		this.descripcion = descripcion;
	}

	public GroupEnum getGroup() {
		return group;
	}

	public void setGroup(GroupEnum group) {
		this.group = group;
	}

	public TargetMuscleEnum getTargetMuscle() {
		return targetMuscle;
	}

	public void setTargetMuscle(TargetMuscleEnum targetMuscle) {
		this.targetMuscle = targetMuscle;
	}

}
