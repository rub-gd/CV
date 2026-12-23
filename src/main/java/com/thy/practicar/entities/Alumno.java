package com.thy.practicar.entities;

import java.time.LocalDate;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table(name = "Alumno", schema = "practicar")
public class Alumno {
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	@Column(name = "idUsuario") private Integer idUsuario;
	
	@Column(name = "alumnoDni", unique = true, nullable = false) private String alumnoDni;
	@Column(name = "usuario", nullable = false) private String usuario;
	@Column(name = "contrasenia", nullable = false) private String contrasenia;
	@Column(name = "nombre", length = 40, nullable = false)private String nombre;
	@Column(name = "apellidos", length = 120, nullable = false)private String apellidos;
	@Column(name = "edad", nullable = false)private int edad;
	@Column(name = "fechaDeNacimiento", nullable = false)private LocalDate fechaDeNacimiento;
	
	public Alumno() {
		super();
	}

	public LocalDate getFechaDeNacimiento() {
		return fechaDeNacimiento;
	}

	public void setFechaDeNacimiento(LocalDate fechaDeNacimiento) {
		this.fechaDeNacimiento = fechaDeNacimiento;
	}

	public String getAlumnoDni() {
		return alumnoDni;
	}

	public void setAlumnoDni(String alumnoDni) {
		this.alumnoDni = alumnoDni;
	}

	public String getNombre() {
		return nombre;
	}

	public void setNombre(String nombre) {
		this.nombre = nombre;
	}

	public String getApellidos() {
		return apellidos;
	}

	public void setApellidos(String apellidos) {
		this.apellidos = apellidos;
	}

	public int getEdad() {
		return edad;
	}

	public void setEdad(int edad) {
		this.edad = edad;
	}

	public Integer getIdUsuario() {
		return idUsuario;
	}

	public void setIdUsuario(Integer idUsuario) {
		this.idUsuario = idUsuario;
	}

	public String getUsuario() {
		return usuario;
	}

	public void setUsuario(String usuario) {
		this.usuario = usuario;
	}

	public String getContrasenia() {
		return contrasenia;
	}

	public void setContrasenia(String contrasenia) {
		this.contrasenia = contrasenia;
	}
}
