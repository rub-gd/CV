package com.thy.practicar.dtos;

import java.time.LocalDate;

public record AlumnoRequestDto(
	String alumnoDni,
	String usuario,
	String contrasenia,
	String nombre,
	String apellidos,
	int edad,
	LocalDate fechaDeNacimiento
) {}
