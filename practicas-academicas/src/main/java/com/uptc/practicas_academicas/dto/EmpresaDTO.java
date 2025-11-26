package com.uptc.practicas_academicas.dto;


import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class EmpresaDTO {
    private Long id;
    private String nit;
    private String razonSocial;
    private String ciudad;
    private String sector;
}