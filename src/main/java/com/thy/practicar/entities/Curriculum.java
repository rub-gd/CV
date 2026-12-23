package com.thy.practicar.entities;

import java.util.List;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.OneToMany;
import jakarta.persistence.OneToOne;
import jakarta.persistence.Table;

@Entity
@Table (name = "Curriculum", schema = "practicar")
public class Curriculum {
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	@Column(name = "id_curriculum")private Integer idCurriculum;
	@OneToMany(fetch = FetchType.LAZY, mappedBy = "curriculum")private List<Experiencia> experiencia;
	@OneToMany(fetch = FetchType.LAZY, mappedBy = "curriculum")private List<Formacion> formacion;
	@OneToMany(fetch = FetchType.LAZY, mappedBy = "curriculum")private List<Aptitudes> aptitudes;
	@OneToMany(fetch = FetchType.LAZY, mappedBy = "curriculum")private List<FormacionComplementaria> formacionComplementaria;
	@OneToOne(fetch = FetchType.LAZY)
	@JoinColumn(name = "id_alumno") private Alumno alumno;
	
	public Curriculum() {
		
	}

	public Integer getIdCurriculum() {
		return idCurriculum;
	}

	public void setIdCurriculum(Integer idCurriculum) {
		this.idCurriculum = idCurriculum;
	}


	public List<Experiencia> getExperiencia() {
		return experiencia;
	}

	public void setExperiencia(List<Experiencia> experiencia) {
		this.experiencia = experiencia;
	}

	public List<Formacion> getFormacion() {
		return formacion;
	}

	public void setFormacion(List<Formacion> formacion) {
		this.formacion = formacion;
	}

	public List<Aptitudes> getAptitudes() {
		return aptitudes;
	}

	public void setAptitudes(List<Aptitudes> aptitudes) {
		this.aptitudes = aptitudes;
	}

	public List<FormacionComplementaria> getFormacionComplementaria() {
		return formacionComplementaria;
	}

	public void setFormacionComplementaria(List<FormacionComplementaria> formacionComplementaria) {
		this.formacionComplementaria = formacionComplementaria;
	}

	public Alumno getAlumno() {
		return alumno;
	}

	public void setAlumno(Alumno alumno) {
		this.alumno = alumno;
	}
}