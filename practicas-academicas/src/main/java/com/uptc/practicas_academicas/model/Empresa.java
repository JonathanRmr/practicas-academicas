package com.uptc.practicas_academicas.model;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name = "empresas")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Empresa {
    
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    
    @Column(nullable = false, unique = true, length = 20)
    private String nit;
    
    @Column(nullable = false, length = 200)
    private String razonSocial;
    
    @Column(nullable = false, length = 200)
    private String direccion;
    
    @Column(length = 20)
    private String telefono;
    
    @Column(nullable = false, length = 100)
    private String ciudad;
    
    @Column(length = 100)
    private String sector;
    
    @ManyToMany(mappedBy = "empresas")
    @JsonIgnoreProperties("empresas")
    private List<Practica> practicas = new ArrayList<>();
}