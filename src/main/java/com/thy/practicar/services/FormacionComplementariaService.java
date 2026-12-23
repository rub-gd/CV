package com.thy.practicar.services;

import java.util.ArrayList;
import java.util.List;

import org.springframework.stereotype.Service;

import com.thy.practicar.dtos.FormacionComplementariaRequestDto;
import com.thy.practicar.dtos.FormacionComplementariaResponseDto;
import com.thy.practicar.entities.Curriculum;
import com.thy.practicar.entities.FormacionComplementaria;
import com.thy.practicar.repositories.FormacionComplementariaRepository;

@Service
public class FormacionComplementariaService {
	private FormacionComplementariaRepository formacionComplementariaRepository;
	private CurriculumService curriculumService;
	
	public FormacionComplementariaService(FormacionComplementariaRepository formacionComplementariaRepository, CurriculumService curriculumService) {
		this.formacionComplementariaRepository = formacionComplementariaRepository;
		this.curriculumService = curriculumService;
	}
	
	public List<FormacionComplementariaResponseDto> buscarFormacionesComplementariasPorIdCurriculum(Integer id_curriculum){
		List<FormacionComplementaria> formacionesComplementarias = formacionComplementariaRepository.findByCurriculum_IdCurriculum(id_curriculum);
		List<FormacionComplementariaResponseDto> formacionesComplementariasConvertidas = new ArrayList<>();
			for(FormacionComplementaria formacionComplementaria : formacionesComplementarias) {
				formacionesComplementariasConvertidas.add(convertirFormacionComplementariaCogida(formacionComplementaria));
			}
				return formacionesComplementariasConvertidas;
	}
	
	public void nuevaFormacionComplementaria(Integer idUsuario, FormacionComplementariaRequestDto datos) {
	    Curriculum curriculum = curriculumService.buscarPorAlumnoIdUsuario(idUsuario);
	    	FormacionComplementaria formacionComplementaria = new FormacionComplementaria();
			    formacionComplementaria.setTituloComplementaria(datos.tituloComplementaria());
			    formacionComplementaria.setLugarCursadoComplementaria(datos.lugarCursadoComplementaria());
			    formacionComplementaria.setInicioFechaComplementaria(datos.inicioFechaComplementaria());
			    formacionComplementaria.setFinFechaComplementaria(datos.finFechaComplementaria());
			    formacionComplementaria.setCurriculum(curriculum);
			    	formacionComplementariaRepository.save(formacionComplementaria);
	}
	
	public FormacionComplementariaResponseDto buscarFormacionComplementariaPorId(Integer id_formacionComplementaria) {
		FormacionComplementaria formacionComplementaria = formacionComplementariaRepository.findById(id_formacionComplementaria).orElseThrow(() -> new RuntimeException("No se encontró la formación complementaria"));
	    	return convertirFormacionComplementariaCogida(formacionComplementaria);
	}

	public void editarFormacionComplementaria(Integer id_formacionComplementaria, FormacionComplementariaRequestDto datos) {
	    FormacionComplementaria formacionComplementaria = formacionComplementariaRepository.findById(id_formacionComplementaria).orElseThrow(() -> new RuntimeException("No se encontró la formación complementaria"));
		    formacionComplementaria.setTituloComplementaria(datos.tituloComplementaria());
		    formacionComplementaria.setLugarCursadoComplementaria(datos.lugarCursadoComplementaria());
		    formacionComplementaria.setInicioFechaComplementaria(datos.inicioFechaComplementaria());
		    formacionComplementaria.setFinFechaComplementaria(datos.finFechaComplementaria());
		    	formacionComplementariaRepository.save(formacionComplementaria);
	}
	
	public void eliminarFormacionComplementaria(Integer id_formacionComplementaria) {
		formacionComplementariaRepository.deleteById(id_formacionComplementaria);
	}
	
	public FormacionComplementariaResponseDto convertirFormacionComplementariaCogida(FormacionComplementaria formacionComplementariaCogida) {
		return new FormacionComplementariaResponseDto(
			formacionComplementariaCogida.getId_formacionComplementaria(),
			formacionComplementariaCogida.getTituloComplementaria(),
			formacionComplementariaCogida.getLugarCursadoComplementaria(),
			formacionComplementariaCogida.getInicioFechaComplementaria(),
			formacionComplementariaCogida.getFinFechaComplementaria()
		);
	}
}
