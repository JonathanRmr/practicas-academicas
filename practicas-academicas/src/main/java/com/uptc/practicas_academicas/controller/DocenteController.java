package com.uptc.practicas_academicas.controller;

import com.uptc.practicas_academicas.model.Docente;
import com.uptc.practicas_academicas.services.DocenteService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/docentes")
@CrossOrigin(origins = "*")
public class DocenteController {

    @Autowired
    private DocenteService docenteService;

    @PostMapping
    public ResponseEntity<Docente> crearDocente(@RequestBody Docente docente) {
        try {
            Docente nuevoDocente = docenteService.crearDocente(docente);
            return new ResponseEntity<>(nuevoDocente, HttpStatus.CREATED);
        } catch (RuntimeException e) {
            return new ResponseEntity<>(null, HttpStatus.BAD_REQUEST);
        }
    }

    @GetMapping
    public ResponseEntity<List<Docente>> obtenerTodos() {
        List<Docente> docentes = docenteService.obtenerTodos();
        return new ResponseEntity<>(docentes, HttpStatus.OK);
    }

    @GetMapping("/{id}")
    public ResponseEntity<Docente> obtenerPorId(@PathVariable Long id) {
        return docenteService.obtenerPorId(id)
                .map(docente -> new ResponseEntity<>(docente, HttpStatus.OK))
                .orElse(new ResponseEntity<>(HttpStatus.NOT_FOUND));
    }

    @GetMapping("/identificacion/{numeroIdentificacion}")
    public ResponseEntity<Docente> obtenerPorNumeroIdentificacion(@PathVariable String numeroIdentificacion) {
        return docenteService.obtenerPorNumeroIdentificacion(numeroIdentificacion)
                .map(docente -> new ResponseEntity<>(docente, HttpStatus.OK))
                .orElse(new ResponseEntity<>(HttpStatus.NOT_FOUND));
    }

    @PutMapping("/{id}")
    public ResponseEntity<Docente> actualizarDocente(@PathVariable Long id, @RequestBody Docente docente) {
        try {
            Docente docenteActualizado = docenteService.actualizarDocente(id, docente);
            return new ResponseEntity<>(docenteActualizado, HttpStatus.OK);
        } catch (RuntimeException e) {
            return new ResponseEntity<>(HttpStatus.NOT_FOUND);
        }
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> eliminarDocente(@PathVariable Long id) {
        docenteService.eliminarDocente(id);
        return new ResponseEntity<>(HttpStatus.NO_CONTENT);
    }
}