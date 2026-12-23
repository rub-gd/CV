package com.thy.practicar.entities;

import java.time.LocalDate;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;

@Entity
@Table(name = "FormacionComplementaria", schema = "practicar")
public class FormacionComplementaria {
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	@Column(name = "id_formacionComplementaria")private Integer id_formacionComplementaria;
	@Column(name = "tituloComplementaria")private String tituloComplementaria;
	@Column(name = "lugarCursadoComplementaria")private String lugarCursadoComplementaria;
	@Column(name = "inicioFechaComplementaria")private LocalDate inicioFechaComplementaria;
	@Column(name = "finFechaComplementaria")private LocalDate finFechaComplementaria;
	@ManyToOne(fetch = FetchType.LAZY)
	@JoinColumn(name = "id_curriculum")private Curriculum curriculum;

	public FormacionComplementaria() {
		
	}

	public Integer getId_formacionComplementaria() {
		return id_formacionComplementaria;
	}

	public void setId_formacionComplementaria(Integer id_formacionComplementaria) {
		this.id_formacionComplementaria = id_formacionComplementaria;
	}

	public String getTituloComplementaria() {
		return tituloComplementaria;
	}

	public void setTituloComplementaria(String tituloComplementaria) {
		this.tituloComplementaria = tituloComplementaria;
	}

	public String getLugarCursadoComplementaria() {
		return lugarCursadoComplementaria;
	}

	public void setLugarCursadoComplementaria(String lugarCursadoComplementaria) {
		this.lugarCursadoComplementaria = lugarCursadoComplementaria;
	}

	public LocalDate getInicioFechaComplementaria() {
		return inicioFechaComplementaria;
	}

	public void setInicioFechaComplementaria(LocalDate inicioFechaComplementaria) {
		this.inicioFechaComplementaria = inicioFechaComplementaria;
	}

	public LocalDate getFinFechaComplementaria() {
		return finFechaComplementaria;
	}

	public void setFinFechaComplementaria(LocalDate finFechaComplementaria) {
		this.finFechaComplementaria = finFechaComplementaria;
	}

	public Curriculum getCurriculum() {
		return curriculum;
	}

	public void setCurriculum(Curriculum curriculum) {
		this.curriculum = curriculum;
	}
}
