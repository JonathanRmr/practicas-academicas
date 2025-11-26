package com.uptc.practicas_academicas.services;

import com.uptc.practicas_academicas.model.*;
import com.uptc.practicas_academicas.repository.*;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
public class GestionPracticaService {

    @Autowired
    private PracticaRepository practicaRepository;
    
    @Autowired
    private DocenteRepository docenteRepository;
    
    @Autowired
    private CursoRepository cursoRepository;
    
    @Autowired
    private EmpresaRepository empresaRepository;
    
    @Autowired
    private EstudianteRepository estudianteRepository;
    
    @Autowired
    private PracticaEstudianteRepository practicaEstudianteRepository;

    @Transactional
    public Practica crearPractica(Practica practica, Long docenteId, Long cursoId, List<Long> empresasIds) {
        // Buscar docente
        Docente docente = docenteRepository.findById(docenteId)
                .orElseThrow(() -> new RuntimeException("Docente no encontrado"));
        
        // Buscar curso
        Curso curso = cursoRepository.findById(cursoId)
                .orElseThrow(() -> new RuntimeException("Curso no encontrado"));
        
        // Buscar empresas
        List<Empresa> empresas = empresaRepository.findAllById(empresasIds);
        if (empresas.size() != empresasIds.size()) {
            throw new RuntimeException("Algunas empresas no fueron encontradas");
        }
        
        // Asignar relaciones
        practica.setDocente(docente);
        practica.setCurso(curso);
        practica.setEmpresas(empresas);
        
        return practicaRepository.save(practica);
    }

    @Transactional
    public PracticaEstudiante agregarEstudianteAPractica(Long practicaId, Long estudianteId, Boolean asistio, String observaciones) {
        Practica practica = practicaRepository.findById(practicaId)
                .orElseThrow(() -> new RuntimeException("Práctica no encontrada"));
        
        Estudiante estudiante = estudianteRepository.findById(estudianteId)
                .orElseThrow(() -> new RuntimeException("Estudiante no encontrado"));
        
        PracticaEstudiante practicaEstudiante = new PracticaEstudiante();
        practicaEstudiante.setPractica(practica);
        practicaEstudiante.setEstudiante(estudiante);
        practicaEstudiante.setAsistio(asistio != null ? asistio : false);
        practicaEstudiante.setObservaciones(observaciones);
        
        return practicaEstudianteRepository.save(practicaEstudiante);
    }

    @Transactional(readOnly = true)
    public List<Practica> obtenerTodasPracticas() {
        return practicaRepository.findAll();
    }

    @Transactional(readOnly = true)
    public Practica obtenerPracticaPorId(Long id) {
        return practicaRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Práctica no encontrada"));
    }
}