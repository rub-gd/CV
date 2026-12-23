package com.thy.practicar.services;

import org.springframework.stereotype.Service;

import com.thy.practicar.dtos.AlumnoResponseDto;
import com.thy.practicar.entities.Alumno;
import com.thy.practicar.repositories.AlumnoRepository;

@Service
public class AlumnoService {
	private AlumnoRepository alumnoRepository;

	public AlumnoService(AlumnoRepository alumnoRepository) {
		this.alumnoRepository = alumnoRepository;
	}
	

	public AlumnoResponseDto buscarAlumno(String usuario, String contrasenia) {
		Alumno usuarioEncontrado = alumnoRepository.findByUsuarioAndContrasenia(usuario, contrasenia).orElseThrow(() -> new RuntimeException("Usuario no encontrado."));
			return convertirUsuarioCogido(usuarioEncontrado);
	}

	public AlumnoResponseDto buscarAlumnoPorId(Integer idUsuario) {
	    Alumno alumnoEncontrado = alumnoRepository.findById(idUsuario).orElseThrow(() -> new RuntimeException("Alumno no encontrado."));
	    	return convertirUsuarioCogido(alumnoEncontrado);
	}
	
	public AlumnoResponseDto convertirUsuarioCogido(Alumno convertirAlumno){
		return new AlumnoResponseDto(
			convertirAlumno.getIdUsuario(),
			convertirAlumno.getAlumnoDni(),
			convertirAlumno.getUsuario(),
			convertirAlumno.getContrasenia(),
			convertirAlumno.getNombre(),
			convertirAlumno.getApellidos(),
			convertirAlumno.getEdad(),
			convertirAlumno.getFechaDeNacimiento()
		);
	}
}