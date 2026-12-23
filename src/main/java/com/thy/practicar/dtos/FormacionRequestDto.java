package com.thy.practicar.dtos;

import java.time.LocalDate;

public record FormacionRequestDto(
	String titulo,
	String lugarCursado,
	LocalDate inicioFecha,
	LocalDate finFecha
) {}
