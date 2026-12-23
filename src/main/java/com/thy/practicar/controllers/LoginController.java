package com.thy.practicar.controllers;

import java.time.LocalDate;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

import com.thy.practicar.dtos.AlumnoResponseDto;
import com.thy.practicar.dtos.AptitudesRequestDto;
import com.thy.practicar.dtos.ExperienciaRequestDto;
import com.thy.practicar.dtos.FormacionComplementariaRequestDto;
import com.thy.practicar.dtos.FormacionRequestDto;
import com.thy.practicar.entities.Curriculum;
import com.thy.practicar.services.AlumnoService;
import com.thy.practicar.services.AptitudesService;
import com.thy.practicar.services.CurriculumService;
import com.thy.practicar.services.ExperienciaService;
import com.thy.practicar.services.FormacionComplementariaService;
import com.thy.practicar.services.FormacionService;

import jakarta.servlet.http.HttpSession;

@Controller
public class LoginController {
	private AlumnoService alumnoService;
	private CurriculumService curriculumService;
	private AptitudesService aptitudesService;
	private FormacionService formacionService;
	private FormacionComplementariaService formacionComplementariaService;
	private ExperienciaService experienciaService;
	
	public LoginController(AlumnoService alumnoService, CurriculumService curriculumService, AptitudesService aptitudesService, FormacionService formacionService, FormacionComplementariaService formacionComplementariaService, ExperienciaService experienciaService) {
		this.alumnoService = alumnoService;
		this.curriculumService = curriculumService;
		this.aptitudesService = aptitudesService;
		this.formacionService = formacionService;
		this.formacionComplementariaService = formacionComplementariaService;
		this.experienciaService = experienciaService;
	}
	
	@GetMapping("/")
	public String mostrarPantalla(HttpSession sesion) {
		return "redirect: /Login";
	}
	
	@GetMapping("/Login")
	public String cogerDatos(Model modelo) {
		modelo.addAttribute("usuario", "");
		modelo.addAttribute("contrasenia", "");
			return "/Login";
	}
	
	@PostMapping("/Login")
	public String guardarNombre(@RequestParam("usuario") String usuario, @RequestParam("contrasenia") String contrasenia, Model modelo, HttpSession sesion) {
		try {
	        AlumnoResponseDto alumnoCogido = alumnoService.buscarAlumno(usuario, contrasenia);
	        if (alumnoCogido == null) {
	            modelo.addAttribute("error", "Usuario o contraseña no correspondientes.");
	            	return "/Login";
	        }
			Integer idUsuarioCogido = alumnoCogido.getIdUsuario();
			String nombreUsuarioCogido = alumnoCogido.getUsuario();
			String contraseniaUsuarioCogida = alumnoCogido.getContrasenia();
			String dniCogido = alumnoCogido.getAlumnoDni();
			String nombreAlumnoCogido = alumnoCogido.getNombre();
			String apellidosAlumnoCogido = alumnoCogido.getApellidos();
			Integer edadCogida = alumnoCogido.getEdad();
			LocalDate fechaNacimientoCogida = alumnoCogido.getFechaDeNacimiento();
				modelo.addAttribute("dni", dniCogido);
				modelo.addAttribute("usuario", nombreUsuarioCogido);
				modelo.addAttribute("nombre", nombreAlumnoCogido);
				modelo.addAttribute("apellidos", apellidosAlumnoCogido);
				modelo.addAttribute("edad", edadCogida);
				modelo.addAttribute("fechaDeNacimiento", fechaNacimientoCogida);

			if(nombreUsuarioCogido.equals(usuario) && contraseniaUsuarioCogida.equals(contrasenia)){
				Curriculum curriculum = curriculumService.buscarPorAlumnoIdUsuario(idUsuarioCogido);
					Integer idDelCurriculum = curriculum.getIdCurriculum();
						sesion.setAttribute("idUsuario", idUsuarioCogido);
						modelo.addAttribute("aptitudes", aptitudesService.buscarPorCurriculumId(idDelCurriculum));
						modelo.addAttribute("formaciones", formacionService.buscarFormacionesPorIdCurriculum(idDelCurriculum));
						modelo.addAttribute("formacionesComplementarias", formacionComplementariaService.buscarFormacionesComplementariasPorIdCurriculum(idDelCurriculum));
						modelo.addAttribute("experiencias", experienciaService.buscarExperienciasPorIdCurriculum(idDelCurriculum));
							return "/Curriculum";
			}
			else {
				return "/Login";
			}
		} catch (Exception e) {
	        modelo.addAttribute("error", "Usuario o contraseña incorrectos");
	        return "/Login";
	    }
	}
	
	@GetMapping("/Curriculum")
	public String mostrarCurriculum(Model modelo, HttpSession sesion) {
	    Integer idUsuario = (Integer) sesion.getAttribute("idUsuario");
	    System.out.println("ID USUARIO DE LA SESION: " + idUsuario);
	    AlumnoResponseDto alumno = alumnoService.buscarAlumnoPorId(idUsuario);
	    Curriculum curriculum = curriculumService.buscarPorAlumnoIdUsuario(idUsuario);
	    Integer idDelCurriculum = curriculum.getIdCurriculum();
	    	modelo.addAttribute("dni", alumno.getAlumnoDni());
	    	modelo.addAttribute("usuario", alumno.getUsuario());
	    	modelo.addAttribute("nombre", alumno.getNombre());
	    	modelo.addAttribute("apellidos", alumno.getApellidos());
	    	modelo.addAttribute("edad", alumno.getEdad());
	    	modelo.addAttribute("fechaDeNacimiento", alumno.getFechaDeNacimiento());
	    	modelo.addAttribute("aptitudes", aptitudesService.buscarPorCurriculumId(idDelCurriculum));
	    	modelo.addAttribute("formaciones", formacionService.buscarFormacionesPorIdCurriculum(idDelCurriculum));
	    	modelo.addAttribute("formacionesComplementarias", formacionComplementariaService.buscarFormacionesComplementariasPorIdCurriculum(idDelCurriculum));
	    	modelo.addAttribute("experiencias", experienciaService.buscarExperienciasPorIdCurriculum(idDelCurriculum));
	    		return "/Curriculum";
	}
	
	@GetMapping("/mostrarNuevaAptitud")
		public String mostrarNuevaAptitud() {
			return "AptitudesPopup";
	}
	
	@GetMapping("/mostrarEditarAptitud")
	public String mostrarEditarAptitud(@RequestParam("id_aptitudes") Integer id_aptitudes, Model modelo) {
		modelo.addAttribute("aptitud",aptitudesService.buscarAptitudPorId(id_aptitudes));
	    	return "AptitudesEditarPopup";
	}

	@PostMapping("/nuevaAptitud")
	public String nuevaAptitud(@RequestParam("nombreAptitud") String nombreAptitud,HttpSession sesion) {
	    Integer idUsuario = (Integer) sesion.getAttribute("idUsuario");
	    	AptitudesRequestDto datos = new AptitudesRequestDto(nombreAptitud);
		    	aptitudesService.nuevaAptitud(idUsuario, datos);
		    		return "redirect:/Curriculum";
	}
	
	@PostMapping("/editarAptitud")
	public String editarAptitud(@RequestParam("id_aptitudes") Integer id_aptitudes, @RequestParam("nombreAptitud") String nombreAptitud) {
	    AptitudesRequestDto datos = new AptitudesRequestDto(nombreAptitud);
	    	aptitudesService.editarAptitud(id_aptitudes, datos);
	    		return "redirect:/Curriculum";
	}
	
	@GetMapping("/mostrarNuevaFormacion")
	public String mostrarNuevaFormacion() {
		return "FormacionesPopup";
	}
	
	@GetMapping("/mostrarEditarFormacion")
	public String mostrarEditarFormacion(@RequestParam("id_formacion") Integer id_formacion, Model modelo) {
	    modelo.addAttribute("formacion", formacionService.buscarFormacionPorId(id_formacion));
	    	return "FormacionesEditarPopup";
	}
	
	@PostMapping("/nuevaFormacion")
	public String nuevaFormacion(@RequestParam("titulo") String titulo, @RequestParam("lugarCursado") String lugarCursado, @RequestParam("inicioFecha") LocalDate inicioFecha, @RequestParam("finFecha") LocalDate finFecha, HttpSession sesion) {
	    Integer idUsuario = (Integer) sesion.getAttribute("idUsuario");
	    	FormacionRequestDto datos = new FormacionRequestDto(titulo, lugarCursado, inicioFecha, finFecha);
	    		formacionService.nuevaFormacion(datos, idUsuario);
	    			return "redirect:/Curriculum";
	}
	
	@PostMapping("/editarFormacion")
	public String editarFormacion(@RequestParam("id_formacion") Integer id_formacion, @RequestParam("titulo") String titulo, @RequestParam("lugarCursado") String lugarCursado, @RequestParam("inicioFecha") LocalDate inicioFecha, @RequestParam("finFecha") LocalDate finFecha) {
	    FormacionRequestDto datos = new FormacionRequestDto(titulo, lugarCursado, inicioFecha, finFecha);
	    	formacionService.editarFormacion(id_formacion, datos);
	    		return "redirect:/Curriculum";
	}
	
	@GetMapping("/mostrarNuevaFormacionComplementaria")
	public String mostrarNuevaFormacionComplementaria() {
	    return "FormacionesComplementariasPopup";
	}
	
	@GetMapping("/mostrarEditarFormacionComplementaria")
	public String mostrarEditarFormacionComplementaria( @RequestParam("id_formacionComplementaria") Integer id_formacionComplementaria, Model modelo) {
	    modelo.addAttribute("formacionComplementaria", formacionComplementariaService.buscarFormacionComplementariaPorId(id_formacionComplementaria));
	    	return "FormacionesComplementariasEditarPopup";
	}
	
	@PostMapping("/nuevaFormacionComplementaria")
	public String nuevaFormacionComplementaria(@RequestParam("tituloComplementaria") String tituloComplementaria, @RequestParam("lugarCursadoComplementaria") String lugarCursadoComplementaria, @RequestParam("inicioFechaComplementaria") LocalDate inicioFechaComplementaria, @RequestParam("finFechaComplementaria") LocalDate finFechaComplementaria, HttpSession sesion) {
	    Integer idUsuario = (Integer) sesion.getAttribute("idUsuario");
		    FormacionComplementariaRequestDto datos = new FormacionComplementariaRequestDto(tituloComplementaria, lugarCursadoComplementaria, inicioFechaComplementaria, finFechaComplementaria);
		    	formacionComplementariaService.nuevaFormacionComplementaria(idUsuario, datos);
		    		return "redirect:/Curriculum";
	}
	
	@PostMapping("/editarFormacionComplementaria")
	public String editarFormacionComplementaria(@RequestParam("id_formacionComplementaria") Integer id_formacionComplementaria, @RequestParam("tituloComplementaria") String tituloComplementaria, @RequestParam("lugarCursadoComplementaria") String lugarCursadoComplementaria, @RequestParam("inicioFechaComplementaria") LocalDate inicioFechaComplementaria, @RequestParam("finFechaComplementaria") LocalDate finFechaComplementaria) {
	    FormacionComplementariaRequestDto datos = new FormacionComplementariaRequestDto(tituloComplementaria, lugarCursadoComplementaria, inicioFechaComplementaria, finFechaComplementaria);
	    			formacionComplementariaService.editarFormacionComplementaria(id_formacionComplementaria, datos);
	    				return "redirect:/Curriculum";
	}
	
	@GetMapping("/mostrarNuevaExperiencia")
	public String mostrarNuevaExperiencia() {
	    return "ExperienciasPopup";
	}
	
	@GetMapping("/mostrarEditarExperiencia")
	public String mostrarEditarExperiencia(@RequestParam("id_experiencia") Integer id_experiencia, Model modelo) {
	    modelo.addAttribute("experiencia", experienciaService.buscarExperienciaPorId(id_experiencia));
	    	return "ExperienciasEditarPopup";
	}
	
	@PostMapping("/nuevaExperiencia")
	public String nuevaExperiencia(@RequestParam("puesto") String puesto, @RequestParam("nombreEmpresa") String nombreEmpresa, @RequestParam("inicioFecha") LocalDate inicioFecha, @RequestParam("finFecha") LocalDate finFecha, HttpSession sesion) {
	    Integer idUsuario = (Integer) sesion.getAttribute("idUsuario");
	    	ExperienciaRequestDto datos = new ExperienciaRequestDto(puesto, nombreEmpresa, inicioFecha, finFecha);
	    		experienciaService.nuevaExperiencia(idUsuario, datos);
	    		return "redirect:/Curriculum";
	}
	
	@PostMapping("/editarExperiencia")
	public String editarExperiencia(@RequestParam("id_experiencia") Integer id_experiencia, @RequestParam("puesto") String puesto, @RequestParam("nombreEmpresa") String nombreEmpresa, @RequestParam("inicioFecha") LocalDate inicioFecha, @RequestParam("finFecha") LocalDate finFecha) {
	    ExperienciaRequestDto datos = new ExperienciaRequestDto(puesto, nombreEmpresa, inicioFecha, finFecha);
	    	experienciaService.editarExperiencia(id_experiencia, datos);
	    		return "redirect:/Curriculum";
	}
	
	@PostMapping("/eliminarAptitudes")
	public String eliminarAptitudes(@RequestParam("id_aptitudes") Integer id_aptitudes) {
	    aptitudesService.eliminarAptitud(id_aptitudes);
	    	return "redirect:/Curriculum";
	}

	@PostMapping("/eliminarExperiencia")
	public String eliminarExperiencia(@RequestParam("id_experiencia") Integer id_experiencia) {
	    experienciaService.eliminarExperiencia(id_experiencia);
	    	return "redirect:/Curriculum";
	}

	@PostMapping("/eliminarFormacion")
	public String eliminarFormacion(@RequestParam("id_formacion") Integer id_formacion) {
	    formacionService.eliminarFormacion(id_formacion);
	    	return "redirect:/Curriculum";
	}

	@PostMapping("/eliminarFormacionComplementaria")
	public String eliminarFormacionComplementaria(@RequestParam("id_formacionComplementaria") Integer id_formacionComplementaria) {
	    formacionComplementariaService.eliminarFormacionComplementaria(id_formacionComplementaria);
	    	return "redirect:/Curriculum";
	}
}
