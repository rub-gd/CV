package com.thy.practicar.services;

import java.util.ArrayList;
import java.util.List;

import org.springframework.stereotype.Service;

import com.thy.practicar.dtos.FormacionRequestDto;
import com.thy.practicar.dtos.FormacionResponseDto;
import com.thy.practicar.entities.Curriculum;
import com.thy.practicar.entities.Formacion;
import com.thy.practicar.repositories.FormacionRepository;

@Service
public class FormacionService {
	private FormacionRepository formacionRepository;
	private CurriculumService curriculumService;
	
	public FormacionService(FormacionRepository formacionRepository, CurriculumService curriculumService) {
		this.formacionRepository = formacionRepository;
		this.curriculumService = curriculumService;
	}
	
	public List<FormacionResponseDto> buscarFormacionesPorIdCurriculum(Integer id_curriculum){
		List<Formacion> formaciones = formacionRepository.findByCurriculum_IdCurriculum(id_curriculum);
		List<FormacionResponseDto> formacionesConvertidas = new ArrayList<>();
			for(Formacion formacion : formaciones) {
				formacionesConvertidas.add(convertirFormacionCogida(formacion));
			}
				return formacionesConvertidas;
	}
	
	public FormacionResponseDto buscarFormacionPorId(Integer id_formacion) {
	    Formacion formacion = formacionRepository.findById(id_formacion).orElseThrow(() -> new RuntimeException("No se encontró la formación"));
	    	return convertirFormacionCogida(formacion);
	}
	
	public void nuevaFormacion(FormacionRequestDto datos, Integer idUsuario) {
	    Curriculum curriculum = curriculumService.buscarPorAlumnoIdUsuario(idUsuario);
	    	Formacion formacion = new Formacion();
			    formacion.setTitulo(datos.titulo());
			    formacion.setLugarCursado(datos.lugarCursado());
			    formacion.setInicioFecha(datos.inicioFecha());
			    formacion.setFinFecha(datos.finFecha());
			    formacion.setCurriculum(curriculum);
			    	formacionRepository.save(formacion);
	}
	
	public void editarFormacion(Integer id_formacion, FormacionRequestDto datos) {
	    Formacion formacion = formacionRepository.findById(id_formacion).orElseThrow(() -> new RuntimeException("No se encontró la formación"));
		    formacion.setTitulo(datos.titulo());
		    formacion.setLugarCursado(datos.lugarCursado());
		    formacion.setInicioFecha(datos.inicioFecha());
		    formacion.setFinFecha(datos.finFecha());
		    	formacionRepository.save(formacion);
	}
	
	public void eliminarFormacion(Integer id_formacion) {
		formacionRepository.deleteById(id_formacion);
	}
	
	public FormacionResponseDto convertirFormacionCogida(Formacion formacionCogida) {
		return new FormacionResponseDto(
			formacionCogida.getId_formacion(),
			formacionCogida.getTitulo(),
			formacionCogida.getLugarCursado(),
			formacionCogida.getInicioFecha(),
			formacionCogida.getFinFecha()
		);
	}
}
