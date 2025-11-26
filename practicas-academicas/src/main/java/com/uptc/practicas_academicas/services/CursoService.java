package com.uptc.practicas_academicas.services;

import com.uptc.practicas_academicas.model.Curso;
import com.uptc.practicas_academicas.repository.CursoRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Optional;

@Service
public class CursoService {

    @Autowired
    private CursoRepository cursoRepository;

    @Transactional
    public Curso crearCurso(Curso curso) {
        if (cursoRepository.existsByCodigo(curso.getCodigo())) {
            throw new RuntimeException("Ya existe un curso con ese código");
        }
        return cursoRepository.save(curso);
    }

    @Transactional(readOnly = true)
    public List<Curso> obtenerTodos() {
        return cursoRepository.findAll();
    }

    @Transactional(readOnly = true)
    public Optional<Curso> obtenerPorId(Long id) {
        return cursoRepository.findById(id);
    }

    @Transactional(readOnly = true)
    public Optional<Curso> obtenerPorCodigo(String codigo) {
        return cursoRepository.findByCodigo(codigo);
    }

    @Transactional
    public Curso actualizarCurso(Long id, Curso cursoActualizado) {
        return cursoRepository.findById(id)
                .map(curso -> {
                    curso.setNombre(cursoActualizado.getNombre());
                    curso.setCreditos(cursoActualizado.getCreditos());
                    curso.setPeriodoAcademico(cursoActualizado.getPeriodoAcademico());
                    return cursoRepository.save(curso);
                })
                .orElseThrow(() -> new RuntimeException("Curso no encontrado"));
    }

    @Transactional
    public void eliminarCurso(Long id) {
        cursoRepository.deleteById(id);
    }
}