package com.thy.practicar.repositories;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.thy.practicar.entities.Aptitudes;

@Repository
public interface AptitudesRepository extends JpaRepository<Aptitudes, Integer> {
	List<Aptitudes> findByCurriculum_IdCurriculum(Integer idCurriculum);
}
