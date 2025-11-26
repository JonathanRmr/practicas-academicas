package com.uptc.practicas_academicas.dto;


import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class EstudiantePracticaDTO {
    private Long id;
    private String codigo;
    private String nombres;
    private String apellidos;
    private String email;
    private String programa;
    private Boolean asistio;
    private String observaciones;
}