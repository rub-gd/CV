package com.thy.practicar.dtos;

import java.time.LocalDate;

public record FormacionComplementariaResponseDto(
		Integer id_formacionComplementaria,
		String tituloComplementaria,
		String lugarCursadoComplementaria,
		LocalDate inicioFechaComplementaria,
		LocalDate finFechaComplementaria
		) {}
