package com.uptc.practicas_academicas.model;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Table(name = "practica_estudiante")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class PracticaEstudiante {
    
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    
    @ManyToOne
    @JoinColumn(name = "practica_id", nullable = false)
    @JsonIgnoreProperties("practicasEstudiante")
    private Practica practica;
    
    @ManyToOne
    @JoinColumn(name = "estudiante_id", nullable = false)
    @JsonIgnoreProperties("practicasEstudiante")
    private Estudiante estudiante;
    
    @Column(nullable = false)
    private Boolean asistio = false;
    
    @Column(length = 500)
    private String observaciones;
}