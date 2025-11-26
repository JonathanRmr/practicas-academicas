package com.uptc.practicas_academicas.repository;

import com.uptc.practicas_academicas.model.Practica;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface PracticaRepository extends JpaRepository<Practica, Long> {
    
    @Query("SELECT p FROM Practica p WHERE p.docente.numeroIdentificacion = :numeroIdentificacion")
    List<Practica> findByDocenteNumeroIdentificacion(@Param("numeroIdentificacion") String numeroIdentificacion);
    
    List<Practica> findByPeriodoAcademico(String periodoAcademico);
    
    @Query("SELECT p FROM Practica p JOIN FETCH p.empresas WHERE p.docente.numeroIdentificacion = :numeroIdentificacion")
    List<Practica> findByDocenteNumeroIdentificacionWithEmpresas(@Param("numeroIdentificacion") String numeroIdentificacion);
}