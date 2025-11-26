package com.uptc.practicas_academicas.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class ResumenPracticaDTO {
    private String periodoAcademico;
    private Long totalPracticas;
    private Long totalEstudiantes;
    private Long totalEmpresas;
    private String primeraPractica;
    private String ultimaPractica;
}