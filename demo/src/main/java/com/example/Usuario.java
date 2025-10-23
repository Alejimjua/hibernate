package com.example;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
 
 
 
@Entity
//@Table(name="usuario2")
public class Usuario {
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private int id;
	
	//@Column(name="nombre")
	private String nombre;
	
	private String clave;
	
	public Usuario() {
		nombre = "";
		clave = "";
	}
	
	public Usuario(int id) {
		this.id = id;
	}
 
 
 
	public Usuario(String nombre, String clave) {
		this.nombre = nombre;
		this.clave = clave;
	}
 
	public Usuario(int id, String nombre, String clave) {
		this.id = id;
		this.nombre = nombre;
		this.clave = clave;
	}
 
	public int getId() {
		return id;
	}
 
	public void setId(int id) {
		this.id = id;
	}
 
	public String getNombre() {
		return nombre;
	}
 
	public void setNombre(String nombre) {
		this.nombre = nombre;
	}
 
	public String getClave() {
		return clave;
	}
 
	public void setClave(String clave) {
		this.clave = clave;
	}
}
