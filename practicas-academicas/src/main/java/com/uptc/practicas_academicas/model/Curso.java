package com.uptc.practicas_academicas.model;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name = "cursos")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Curso {
    
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    
    @Column(nullable = false, unique = true, length = 20)
    private String codigo;
    
    @Column(nullable = false, length = 150)
    private String nombre;
    
    @Column(nullable = false)
    private Integer creditos;
    
    @Column(nullable = false, length = 20)
    private String periodoAcademico;
    
    @OneToMany(mappedBy = "curso", cascade = CascadeType.ALL)
    @JsonIgnoreProperties("curso")
    private List<Practica> practicas = new ArrayList<>();
}