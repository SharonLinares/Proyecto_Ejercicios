package com.sharito.demo.proyecto_ejercicios.enums;

public enum GroupEnum {
	
	TREN_INFERIOR("Tren inferior"),
	BACK("Espalda"),
	TREN_SUPERIOR("Tren superior");
	
	
	private String desc;

	private GroupEnum(String desc) {
		this.desc = desc;
	}


	public String getDesc() {
		return desc;
	}	
	

}
