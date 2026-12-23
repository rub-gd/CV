package com.thy.practicar.services;

import java.util.ArrayList;
import java.util.List;

import org.springframework.stereotype.Service;

import com.thy.practicar.dtos.AptitudesRequestDto;
import com.thy.practicar.dtos.AptitudesResponseDto;
import com.thy.practicar.entities.Aptitudes;
import com.thy.practicar.entities.Curriculum;
import com.thy.practicar.repositories.AptitudesRepository;

@Service
public class AptitudesService {
	private AptitudesRepository aptitudesRepository;
	private CurriculumService curriculumService;

	public AptitudesService(AptitudesRepository aptitudesRepository, CurriculumService curriculumService) {
		this.aptitudesRepository = aptitudesRepository;
		this.curriculumService = curriculumService;
	}

	public List<AptitudesResponseDto> buscarPorCurriculumId(Integer idCurriculum) {
		List<Aptitudes> aptitudes = aptitudesRepository.findByCurriculum_IdCurriculum(idCurriculum);
		List<AptitudesResponseDto> aptitudesConvertidas = new ArrayList<>();
			for(Aptitudes aptitud : aptitudes) {
				aptitudesConvertidas.add(convertirAptitudCogida(aptitud));
			}
				return aptitudesConvertidas;
	}
	
	public AptitudesResponseDto buscarAptitudPorId(Integer id_aptitud) {
        Aptitudes aptitud = aptitudesRepository.findById(id_aptitud).orElseThrow(() -> new RuntimeException("No se encontró la aptitud"));
        	return convertirAptitudCogida(aptitud);
    }
	
	public void nuevaAptitud(Integer idUsuario, AptitudesRequestDto  datos) {
        Curriculum curriculum = curriculumService.buscarPorAlumnoIdUsuario(idUsuario);
        	Aptitudes aptitud = new Aptitudes();
        		aptitud.setNombreAptitud(datos.nombreAptitud());
        		aptitud.setCurriculum(curriculum);
        			aptitudesRepository.save(aptitud);
    }
	
	public void editarAptitud(Integer id_aptitud, AptitudesRequestDto datos) {
        Aptitudes aptitud = aptitudesRepository.findById(id_aptitud).orElseThrow(() -> new RuntimeException("No se encontró la aptitud"));
        	aptitud.setNombreAptitud(datos.nombreAptitud());
        		aptitudesRepository.save(aptitud);
    }
	
	public void eliminarAptitud(Integer id_aptitud) {
	    aptitudesRepository.deleteById(id_aptitud);
	}

	public AptitudesResponseDto convertirAptitudCogida(Aptitudes convertirAptitud) {
		return new AptitudesResponseDto(
			convertirAptitud.getId_aptitudes(),
			convertirAptitud.getNombreAptitud()
		);
	}
}
