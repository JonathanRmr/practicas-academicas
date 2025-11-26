package com.uptc.practicas_academicas.services;

import com.uptc.practicas_academicas.model.Docente;
import com.uptc.practicas_academicas.repository.DocenteRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Optional;

@Service
public class DocenteService {

    @Autowired
    private DocenteRepository docenteRepository;

    @Transactional
    public Docente crearDocente(Docente docente) {
        if (docenteRepository.existsByNumeroIdentificacion(docente.getNumeroIdentificacion())) {
            throw new RuntimeException("Ya existe un docente con ese número de identificación");
        }
        return docenteRepository.save(docente);
    }

    @Transactional(readOnly = true)
    public List<Docente> obtenerTodos() {
        return docenteRepository.findAll();
    }

    @Transactional(readOnly = true)
    public Optional<Docente> obtenerPorId(Long id) {
        return docenteRepository.findById(id);
    }

    @Transactional(readOnly = true)
    public Optional<Docente> obtenerPorNumeroIdentificacion(String numeroIdentificacion) {
        return docenteRepository.findByNumeroIdentificacion(numeroIdentificacion);
    }

    @Transactional
    public Docente actualizarDocente(Long id, Docente docenteActualizado) {
        return docenteRepository.findById(id)
                .map(docente -> {
                    docente.setNombres(docenteActualizado.getNombres());
                    docente.setApellidos(docenteActualizado.getApellidos());
                    docente.setEmail(docenteActualizado.getEmail());
                    docente.setTelefono(docenteActualizado.getTelefono());
                    return docenteRepository.save(docente);
                })
                .orElseThrow(() -> new RuntimeException("Docente no encontrado"));
    }

    @Transactional
    public void eliminarDocente(Long id) {
        docenteRepository.deleteById(id);
    }
}