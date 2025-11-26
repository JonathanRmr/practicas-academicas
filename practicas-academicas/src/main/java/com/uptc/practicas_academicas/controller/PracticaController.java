package com.uptc.practicas_academicas.controller;

import com.uptc.practicas_academicas.dto.EstudiantePracticaDTO;
import com.uptc.practicas_academicas.dto.PracticaDocenteDTO;
import com.uptc.practicas_academicas.dto.ResumenPracticaDTO;
import com.uptc.practicas_academicas.model.Practica;
import com.uptc.practicas_academicas.model.PracticaEstudiante;
import com.uptc.practicas_academicas.services.*;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/practicas")
@CrossOrigin(origins = "*")
public class PracticaController {

    @Autowired
    private PracticaService practicaService;
    
    @Autowired
    private GestionPracticaService gestionPracticaService;

    // RF1: Visualizar información de prácticas de un docente
    @GetMapping("/docente/{numeroIdentificacion}")
    public ResponseEntity<List<PracticaDocenteDTO>> obtenerPracticasDocente(
            @PathVariable String numeroIdentificacion) {
        List<PracticaDocenteDTO> practicas = practicaService.obtenerPracticasDocente(numeroIdentificacion);
        return new ResponseEntity<>(practicas, HttpStatus.OK);
    }

    // RF2: Listado de estudiantes que asisten a una práctica
    @GetMapping("/{practicaId}/estudiantes")
    public ResponseEntity<List<EstudiantePracticaDTO>> obtenerEstudiantesPorPractica(
            @PathVariable Long practicaId) {
        List<EstudiantePracticaDTO> estudiantes = practicaService.obtenerEstudiantesPorPractica(practicaId);
        return new ResponseEntity<>(estudiantes, HttpStatus.OK);
    }

    // RF3: Resumen de prácticas para un periodo académico
    @GetMapping("/resumen/{periodoAcademico}")
    public ResponseEntity<ResumenPracticaDTO> obtenerResumenPorPeriodo(
            @PathVariable String periodoAcademico) {
        ResumenPracticaDTO resumen = practicaService.obtenerResumenPorPeriodo(periodoAcademico);
        return new ResponseEntity<>(resumen, HttpStatus.OK);
    }

    // Endpoint para crear una práctica completa
    @PostMapping
    public ResponseEntity<Practica> crearPractica(@RequestBody Map<String, Object> requestBody) {
        try {
            Practica practica = new Practica();
            practica.setFechaSalida(java.time.LocalDate.parse((String) requestBody.get("fechaSalida")));
            practica.setFechaRegreso(java.time.LocalDate.parse((String) requestBody.get("fechaRegreso")));
            practica.setDestino((String) requestBody.get("destino"));
            practica.setDescripcion((String) requestBody.get("descripcion"));
            practica.setPeriodoAcademico((String) requestBody.get("periodoAcademico"));
            
            Long docenteId = Long.valueOf(requestBody.get("docenteId").toString());
            Long cursoId = Long.valueOf(requestBody.get("cursoId").toString());
            List<Long> empresasIds = (List<Long>) requestBody.get("empresasIds");
            
            Practica nuevaPractica = gestionPracticaService.crearPractica(practica, docenteId, cursoId, empresasIds);
            return new ResponseEntity<>(nuevaPractica, HttpStatus.CREATED);
        } catch (Exception e) {
            return new ResponseEntity<>(null, HttpStatus.BAD_REQUEST);
        }
    }

    // Endpoint para agregar un estudiante a una práctica
    @PostMapping("/{practicaId}/estudiantes")
    public ResponseEntity<PracticaEstudiante> agregarEstudianteAPractica(
            @PathVariable Long practicaId,
            @RequestBody Map<String, Object> requestBody) {
        try {
            Long estudianteId = Long.valueOf(requestBody.get("estudianteId").toString());
            Boolean asistio = requestBody.get("asistio") != null ? 
                    (Boolean) requestBody.get("asistio") : false;
            String observaciones = (String) requestBody.get("observaciones");
            
            PracticaEstudiante practicaEstudiante = gestionPracticaService
                    .agregarEstudianteAPractica(practicaId, estudianteId, asistio, observaciones);
            return new ResponseEntity<>(practicaEstudiante, HttpStatus.CREATED);
        } catch (Exception e) {
            return new ResponseEntity<>(null, HttpStatus.BAD_REQUEST);
        }
    }

    // Endpoint adicional: Listar todas las prácticas
    @GetMapping
    public ResponseEntity<List<Practica>> obtenerTodasPracticas() {
        List<Practica> practicas = gestionPracticaService.obtenerTodasPracticas();
        return new ResponseEntity<>(practicas, HttpStatus.OK);
    }

    // Endpoint adicional: Obtener una práctica por ID
    @GetMapping("/{id}")
    public ResponseEntity<Practica> obtenerPracticaPorId(@PathVariable Long id) {
        try {
            Practica practica = gestionPracticaService.obtenerPracticaPorId(id);
            return new ResponseEntity<>(practica, HttpStatus.OK);
        } catch (RuntimeException e) {
            return new ResponseEntity<>(HttpStatus.NOT_FOUND);
        }
    }
}