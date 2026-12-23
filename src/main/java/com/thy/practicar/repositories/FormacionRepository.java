package com.thy.practicar.repositories;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.thy.practicar.entities.Formacion;

@Repository
public interface FormacionRepository extends JpaRepository<Formacion, Integer> {
	List<Formacion> findByCurriculum_IdCurriculum(Integer idCurriculum);
}
