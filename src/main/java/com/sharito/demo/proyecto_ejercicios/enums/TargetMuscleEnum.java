package com.sharito.demo.proyecto_ejercicios.enums;

public enum TargetMuscleEnum {
	
	BICEPS("Biceps"),
	TRICEPS("triceps"),
	GLUTEOS("gluteos"),
	CUADRICEPS("cuadriceps"),
	ABDUCTOR("abductor"),
	FEMORAL("femoral"),
	GEMELOS("gemelos"),
	DORSAL("dorsal"),
	HOMBROS("hombros"),
	TRAPECIOS("tracepcios"),
	DELTORIDES("deltoides"),
	ANTEBRAZOS("antebrazos");
	
	
	private String description;

	private TargetMuscleEnum(String description) {
		this.description = description;
	}

	public String getDescription() {
		return description;
	}

}
