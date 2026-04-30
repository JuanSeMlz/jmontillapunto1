package com.montilla.jmkrp1.model;

import java.io.Serializable;
import java.util.Objects;

public class Persona implements Serializable  {

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	private Long id;
	private String nombre;
	private String correo; 
	private int edad;
	
	
	
	
	public Persona() {
		super();
	}


	public Persona(Long id, String nombre, String correo, int edad) {
		super();
		this.id = id;
		this.nombre = nombre;
		this.correo = correo;
		this.edad = edad;
	}


	
	public Long getId() {
		return id;
	}


	public void setId(Long id) {
		this.id = id;
	}


	public String getNombre() {
		return nombre;
	}


	public void setNombre(String nombre) {
		this.nombre = nombre;
	}


	public String getCorreo() {
		return correo;
	}


	public void setCorreo(String correo) {
		this.correo = correo;
	}


	public int getEdad() {
		return edad;
	}


	public void setEdad(int edad) {
		this.edad = edad;
	}


	@Override
	public int hashCode() {
		return Objects.hash(correo, edad, id, nombre);
	}


	@Override
	public boolean equals(Object obj) {
		if (this == obj)
			return true;
		if (obj == null)
			return false;
		if (getClass() != obj.getClass())
			return false;
		Persona other = (Persona) obj;
		return Objects.equals(correo, other.correo) && edad == other.edad && Objects.equals(id, other.id)
				&& Objects.equals(nombre, other.nombre);
	}


	@Override
	public String toString() {
		return "Persona [id=" + id + ", nombre=" + nombre + ", correo=" + correo + ", edad=" + edad + "]";
	}
	
	
	
	

}
