package com.thy.practicar.services;

import java.util.ArrayList;
import java.util.List;

import org.springframework.stereotype.Service;

import com.thy.practicar.dtos.ExperienciaRequestDto;
import com.thy.practicar.dtos.ExperienciaResponseDto;
import com.thy.practicar.entities.Curriculum;
import com.thy.practicar.entities.Experiencia;
import com.thy.practicar.repositories.ExperienciaRepository;

@Service
public class ExperienciaService {
	private ExperienciaRepository experienciaRepository;
	private CurriculumService curriculumService;
	
	public ExperienciaService(ExperienciaRepository experienciaRepository, CurriculumService curriculumService) {
		this.experienciaRepository = experienciaRepository;
		this.curriculumService = curriculumService;
	}
	
	public List<ExperienciaResponseDto> buscarExperienciasPorIdCurriculum(Integer id_curriculum){
		List<Experiencia> experiencias = experienciaRepository.findByCurriculum_IdCurriculum(id_curriculum);
		List<ExperienciaResponseDto> experienciasConvertidas = new ArrayList<>();
			for(Experiencia experiencia : experiencias) {
				experienciasConvertidas.add(convertirExperienciaCogida(experiencia));
			}
				return experienciasConvertidas;
	}
	
	public void nuevaExperiencia(Integer idUsuario, ExperienciaRequestDto datos) {
	    Curriculum curriculum = curriculumService.buscarPorAlumnoIdUsuario(idUsuario);
	    	Experiencia experiencia = new Experiencia();
			    experiencia.setPuesto(datos.puesto());
			    experiencia.setNombreEmpresa(datos.nombreEmpresa());
			    experiencia.setInicioFecha(datos.inicioFecha());
			    experiencia.setFinFecha(datos.finFecha());
			    experiencia.setCurriculum(curriculum);
			    	experienciaRepository.save(experiencia);
	}
	
	public ExperienciaResponseDto buscarExperienciaPorId(Integer id_experiencia) {
	    Experiencia experiencia = experienciaRepository.findById(id_experiencia).orElseThrow(() -> new RuntimeException("No se encontró la experiencia"));
	    	return convertirExperienciaCogida(experiencia);
	}

	public void editarExperiencia(Integer id_experiencia, ExperienciaRequestDto datos) {
	    Experiencia experiencia = experienciaRepository.findById(id_experiencia).orElseThrow(() -> new RuntimeException("No se encontró la experiencia"));
		    experiencia.setPuesto(datos.puesto());
		    experiencia.setNombreEmpresa(datos.nombreEmpresa());
		    experiencia.setInicioFecha(datos.inicioFecha());
		    experiencia.setFinFecha(datos.finFecha());
		    	experienciaRepository.save(experiencia);
	}
	
	public void eliminarExperiencia(Integer id_experiencia) {
		experienciaRepository.deleteById(id_experiencia);
	}
	
	public ExperienciaResponseDto convertirExperienciaCogida(Experiencia experienciaCogida) {
		return new ExperienciaResponseDto(
				experienciaCogida.getId_experiencia(),
				experienciaCogida.getPuesto(),
				experienciaCogida.getNombreEmpresa(),
				experienciaCogida.getInicioFecha(),
				experienciaCogida.getFinFecha()
		);
	}
}
