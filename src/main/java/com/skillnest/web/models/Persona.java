package com.skillnest.web.models;

public class Persona {
	private String Nombre;
	private int edad;
	
	

	public Persona() {
		super();
	}
	
	public Persona(String nombre, int edad) {
		super();
		Nombre = nombre;
		this.edad = edad;
	}

	public String getNombre() {
		return Nombre;
	}

	public void setNombre(String nombre) {
		Nombre = nombre;
	}

	public int getEdad() {
		return edad;
	}

	public void setEdad(int edad) {
		this.edad = edad;
	}

	
}
