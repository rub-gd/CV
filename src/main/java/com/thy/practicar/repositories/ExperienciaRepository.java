package com.thy.practicar.repositories;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.thy.practicar.entities.Experiencia;

@Repository
public interface ExperienciaRepository extends JpaRepository<Experiencia, Integer> {
	List<Experiencia> findByCurriculum_IdCurriculum(Integer idCurriculum);
}
