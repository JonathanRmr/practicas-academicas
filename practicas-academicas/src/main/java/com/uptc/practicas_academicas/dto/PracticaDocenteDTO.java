package com.uptc.practicas_academicas.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDate;
import java.util.List;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class PracticaDocenteDTO {
    private Long id;
    private String destino;
    private LocalDate fechaSalida;
    private LocalDate fechaRegreso;
    private String descripcion;
    private String periodoAcademico;
    private String cursoCodigo;
    private String cursoNombre;
    private List<EmpresaDTO> empresas;
}