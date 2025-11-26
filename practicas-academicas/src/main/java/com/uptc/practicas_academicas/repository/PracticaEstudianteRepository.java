package com.uptc.practicas_academicas.repository;


import com.uptc.practicas_academicas.model.PracticaEstudiante;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface PracticaEstudianteRepository extends JpaRepository<PracticaEstudiante, Long> {
    
    @Query("SELECT pe FROM PracticaEstudiante pe WHERE pe.practica.id = :practicaId")
    List<PracticaEstudiante> findByPracticaId(@Param("practicaId") Long practicaId);
}