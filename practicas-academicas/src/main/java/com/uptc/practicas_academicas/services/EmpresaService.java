package com.uptc.practicas_academicas.services;

import com.uptc.practicas_academicas.model.Empresa;
import com.uptc.practicas_academicas.repository.EmpresaRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Optional;

@Service
public class EmpresaService {

    @Autowired
    private EmpresaRepository empresaRepository;

    @Transactional
    public Empresa crearEmpresa(Empresa empresa) {
        if (empresaRepository.existsByNit(empresa.getNit())) {
            throw new RuntimeException("Ya existe una empresa con ese NIT");
        }
        return empresaRepository.save(empresa);
    }

    @Transactional(readOnly = true)
    public List<Empresa> obtenerTodas() {
        return empresaRepository.findAll();
    }

    @Transactional(readOnly = true)
    public Optional<Empresa> obtenerPorId(Long id) {
        return empresaRepository.findById(id);
    }

    @Transactional(readOnly = true)
    public Optional<Empresa> obtenerPorNit(String nit) {
        return empresaRepository.findByNit(nit);
    }

    @Transactional
    public Empresa actualizarEmpresa(Long id, Empresa empresaActualizada) {
        return empresaRepository.findById(id)
                .map(empresa -> {
                    empresa.setRazonSocial(empresaActualizada.getRazonSocial());
                    empresa.setDireccion(empresaActualizada.getDireccion());
                    empresa.setTelefono(empresaActualizada.getTelefono());
                    empresa.setCiudad(empresaActualizada.getCiudad());
                    empresa.setSector(empresaActualizada.getSector());
                    return empresaRepository.save(empresa);
                })
                .orElseThrow(() -> new RuntimeException("Empresa no encontrada"));
    }

    @Transactional
    public void eliminarEmpresa(Long id) {
        empresaRepository.deleteById(id);
    }
}