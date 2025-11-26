package com.uptc.practicas_academicas.model;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name = "practicas")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Practica {
    
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    
    @Column(nullable = false)
    private LocalDate fechaSalida;
    
    @Column(nullable = false)
    private LocalDate fechaRegreso;
    
    @Column(nullable = false, length = 200)
    private String destino;
    
    @Column(length = 500)
    private String descripcion;
    
    @Column(nullable = false, length = 20)
    private String periodoAcademico;
    
    @ManyToOne
    @JoinColumn(name = "docente_id", nullable = false)
    @JsonIgnoreProperties("practicas")
    private Docente docente;
    
    @ManyToOne
    @JoinColumn(name = "curso_id", nullable = false)
    @JsonIgnoreProperties("practicas")
    private Curso curso;
    
    @ManyToMany
    @JoinTable(
        name = "practica_empresa",
        joinColumns = @JoinColumn(name = "practica_id"),
        inverseJoinColumns = @JoinColumn(name = "empresa_id")
    )
    @JsonIgnoreProperties("practicas")
    private List<Empresa> empresas = new ArrayList<>();
    
    @OneToMany(mappedBy = "practica", cascade = CascadeType.ALL, orphanRemoval = true)
    @JsonIgnoreProperties("practica")
    private List<PracticaEstudiante> practicasEstudiante = new ArrayList<>();
}