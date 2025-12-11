package com.gestioncol.demo.services;

import com.gestioncol.demo.model.Modalidad;

import java.util.List;
import java.util.Optional;

public interface ModalidadService {

    // Listar todas las modalidades
    List<Modalidad> listarTodas();

    // Obtener modalidad por ID
    Optional<Modalidad> obtenerPorId(Long id);

    // Crear nueva modalidad
    Modalidad crear(Modalidad modalidad);

    // Actualizar modalidad existente
    Modalidad actualizar(Long id, Modalidad modalidad);

    // Eliminar modalidad
    void eliminar(Long id);
}
