package com.uptc.practicas_academicas.services;

import com.uptc.practicas_academicas.dto.EstudiantePracticaDTO;
import com.uptc.practicas_academicas.dto.PracticaDocenteDTO;
import com.uptc.practicas_academicas.dto.ResumenPracticaDTO;
import com.uptc.practicas_academicas.model.*;
import com.uptc.practicas_academicas.repository.*;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class PracticaService {

    @Autowired
    private PracticaRepository practicaRepository;
    
    @Autowired
    private PracticaEstudianteRepository practicaEstudianteRepository;
    
    @Autowired
    private DocenteRepository docenteRepository;

    // RF1: Visualizar prácticas de un docente por número de identificación
    @Transactional(readOnly = true)
    public List<PracticaDocenteDTO> obtenerPracticasDocente(String numeroIdentificacion) {
        List<Practica> practicas = practicaRepository
                .findByDocenteNumeroIdentificacionWithEmpresas(numeroIdentificacion);
        
        return practicas.stream()
                .map(this::convertirAPracticaDocenteDTO)
                .collect(Collectors.toList());
    }

    // RF2: Obtener listado de estudiantes de una práctica
    @Transactional(readOnly = true)
    public List<EstudiantePracticaDTO> obtenerEstudiantesPorPractica(Long practicaId) {
        List<PracticaEstudiante> practicasEstudiante = 
                practicaEstudianteRepository.findByPracticaId(practicaId);
        
        return practicasEstudiante.stream()
                .map(this::convertirAEstudiantePracticaDTO)
                .collect(Collectors.toList());
    }

    // RF3: Resumen de prácticas por periodo académico
    @Transactional(readOnly = true)
    public ResumenPracticaDTO obtenerResumenPorPeriodo(String periodoAcademico) {
        List<Practica> practicas = practicaRepository.findByPeriodoAcademico(periodoAcademico);
        
        ResumenPracticaDTO resumen = new ResumenPracticaDTO();
        resumen.setPeriodoAcademico(periodoAcademico);
        resumen.setTotalPracticas((long) practicas.size());
        
        // Total de estudiantes únicos
        long totalEstudiantes = practicas.stream()
                .flatMap(p -> p.getPracticasEstudiante().stream())
                .map(pe -> pe.getEstudiante().getId())
                .distinct()
                .count();
        resumen.setTotalEstudiantes(totalEstudiantes);
        
        // Total de empresas únicas
        long totalEmpresas = practicas.stream()
                .flatMap(p -> p.getEmpresas().stream())
                .map(Empresa::getId)
                .distinct()
                .count();
        resumen.setTotalEmpresas(totalEmpresas);
        
        // Primera y última práctica
        if (!practicas.isEmpty()) {
            practicas.sort((p1, p2) -> p1.getFechaSalida().compareTo(p2.getFechaSalida()));
            resumen.setPrimeraPractica(practicas.get(0).getFechaSalida().toString());
            resumen.setUltimaPractica(practicas.get(practicas.size() - 1).getFechaRegreso().toString());
        }
        
        return resumen;
    }

    // Métodos de conversión
    private PracticaDocenteDTO convertirAPracticaDocenteDTO(Practica practica) {
        PracticaDocenteDTO dto = new PracticaDocenteDTO();
        dto.setId(practica.getId());
        dto.setDestino(practica.getDestino());
        dto.setFechaSalida(practica.getFechaSalida());
        dto.setFechaRegreso(practica.getFechaRegreso());
        dto.setDescripcion(practica.getDescripcion());
        dto.setPeriodoAcademico(practica.getPeriodoAcademico());
        dto.setCursoCodigo(practica.getCurso().getCodigo());
        dto.setCursoNombre(practica.getCurso().getNombre());
        
        List<com.uptc.practicas_academicas.dto.EmpresaDTO> empresasDTO = practica.getEmpresas().stream()
                .map(e -> new com.uptc.practicas_academicas.dto.EmpresaDTO(
                        e.getId(),
                        e.getNit(),
                        e.getRazonSocial(),
                        e.getCiudad(),
                        e.getSector()
                ))
                .collect(Collectors.toList());
        dto.setEmpresas(empresasDTO);
        
        return dto;
    }

    private EstudiantePracticaDTO convertirAEstudiantePracticaDTO(PracticaEstudiante pe) {
        EstudiantePracticaDTO dto = new EstudiantePracticaDTO();
        dto.setId(pe.getEstudiante().getId());
        dto.setCodigo(pe.getEstudiante().getCodigo());
        dto.setNombres(pe.getEstudiante().getNombres());
        dto.setApellidos(pe.getEstudiante().getApellidos());
        dto.setEmail(pe.getEstudiante().getEmail());
        dto.setPrograma(pe.getEstudiante().getPrograma());
        dto.setAsistio(pe.getAsistio());
        dto.setObservaciones(pe.getObservaciones());
        return dto;
    }
}