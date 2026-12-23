package com.thy.practicar.dtos;

import java.time.LocalDate;

public record FormacionComplementariaRequestDto(
	String tituloComplementaria,
	String lugarCursadoComplementaria,
	LocalDate inicioFechaComplementaria,
	LocalDate finFechaComplementaria
) {}
