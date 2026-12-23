package com.thy.practicar.dtos;

import java.time.LocalDate;

public class AlumnoResponseDto{
	Integer idUsuario;
	String alumnoDni;
	String usuario;
	String contrasenia;
	String nombre;
	String apellidos;
	int edad;
	LocalDate fechaDeNacimiento;
	
	public AlumnoResponseDto(Integer idUsuario, String alumnoDni, String usuario, String contrasenia, String nombre,
			String apellidos, int edad, LocalDate fechaDeNacimiento) {
		super();
		this.idUsuario = idUsuario;
		this.alumnoDni = alumnoDni;
		this.usuario = usuario;
		this.contrasenia = contrasenia;
		this.nombre = nombre;
		this.apellidos = apellidos;
		this.edad = edad;
		this.fechaDeNacimiento = fechaDeNacimiento;
	}
	
	public AlumnoResponseDto() {
		super();
	}
	
	public Integer getIdUsuario() {
		return idUsuario;
	}
	public void setIdUsuario(Integer idUsuario) {
		this.idUsuario = idUsuario;
	}
	public String getAlumnoDni() {
		return alumnoDni;
	}
	public void setAlumnoDni(String alumnoDni) {
		this.alumnoDni = alumnoDni;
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
	public LocalDate getFechaDeNacimiento() {
		return fechaDeNacimiento;
	}
	public void setFechaDeNacimiento(LocalDate fechaDeNacimiento) {
		this.fechaDeNacimiento = fechaDeNacimiento;
	}
}