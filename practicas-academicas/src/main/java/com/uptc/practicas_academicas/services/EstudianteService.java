package com.uptc.practicas_academicas.services;

import com.uptc.practicas_academicas.model.Estudiante;
import com.uptc.practicas_academicas.repository.EstudianteRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Optional;

@Service
public class EstudianteService {

    @Autowired
    private EstudianteRepository estudianteRepository;

    @Transactional
    public Estudiante crearEstudiante(Estudiante estudiante) {
        if (estudianteRepository.existsByCodigo(estudiante.getCodigo())) {
            throw new RuntimeException("Ya existe un estudiante con ese código");
        }
        return estudianteRepository.save(estudiante);
    }

    @Transactional(readOnly = true)
    public List<Estudiante> obtenerTodos() {
        return estudianteRepository.findAll();
    }

    @Transactional(readOnly = true)
    public Optional<Estudiante> obtenerPorId(Long id) {
        return estudianteRepository.findById(id);
    }

    @Transactional(readOnly = true)
    public Optional<Estudiante> obtenerPorCodigo(String codigo) {
        return estudianteRepository.findByCodigo(codigo);
    }

    @Transactional
    public Estudiante actualizarEstudiante(Long id, Estudiante estudianteActualizado) {
        return estudianteRepository.findById(id)
                .map(estudiante -> {
                    estudiante.setNombres(estudianteActualizado.getNombres());
                    estudiante.setApellidos(estudianteActualizado.getApellidos());
                    estudiante.setEmail(estudianteActualizado.getEmail());
                    estudiante.setPrograma(estudianteActualizado.getPrograma());
                    return estudianteRepository.save(estudiante);
                })
                .orElseThrow(() -> new RuntimeException("Estudiante no encontrado"));
    }

    @Transactional
    public void eliminarEstudiante(Long id) {
        estudianteRepository.deleteById(id);
    }
}