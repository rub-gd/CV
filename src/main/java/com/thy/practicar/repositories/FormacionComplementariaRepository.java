package com.thy.practicar.repositories;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.thy.practicar.entities.FormacionComplementaria;

public interface FormacionComplementariaRepository extends JpaRepository<FormacionComplementaria, Integer> {
	List<FormacionComplementaria> findByCurriculum_IdCurriculum(Integer idCurriculum);
}
