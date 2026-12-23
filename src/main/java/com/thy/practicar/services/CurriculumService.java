package com.thy.practicar.services;

import org.springframework.stereotype.Service;

import com.thy.practicar.entities.Curriculum;
import com.thy.practicar.repositories.CurriculumRepository;

@Service
public class CurriculumService {
	private CurriculumRepository curriculumRepository;

	public CurriculumService(CurriculumRepository curriculumRepository) {
		this.curriculumRepository = curriculumRepository;
	}

	public Curriculum buscarPorAlumnoIdUsuario(Integer idUsuario) {
		Curriculum curriculumEncontrado = curriculumRepository.findByAlumno_IdUsuario(idUsuario).orElseThrow(() -> new RuntimeException("No se encontró un currículum."));
			return curriculumEncontrado;
	}
}
