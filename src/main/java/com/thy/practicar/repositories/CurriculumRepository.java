package com.thy.practicar.repositories;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.thy.practicar.entities.Curriculum;

@Repository
public interface CurriculumRepository extends JpaRepository<Curriculum, Integer> {
	Optional<Curriculum> findByAlumno_IdUsuario(Integer idUsuario);
}
