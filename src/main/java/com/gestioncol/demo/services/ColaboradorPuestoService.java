package com.gestioncol.demo.services;

import com.gestioncol.demo.model.ColaboradorPuesto;

import java.util.List;
import java.util.Optional;

public interface ColaboradorPuestoService {

    // Listar todo el historial
    List<ColaboradorPuesto> listarTodos();

    // Listar todo el historial ordenado por fecha descendente
    List<ColaboradorPuesto> listarTodosOrdenados();

    // Obtener historial por ID
    Optional<ColaboradorPuesto> obtenerPorId(Long id);

    // Obtener historial de un colaborador específico
    List<ColaboradorPuesto> obtenerPorColaboradorId(Long colaboradorId);

    // Obtener historial de un colaborador ordenado por fecha
    List<ColaboradorPuesto> obtenerPorColaboradorIdOrdenado(Long colaboradorId);

    // Filtrar por estado
    List<ColaboradorPuesto> obtenerPorEstado(String estado);

    // Crear nuevo registro de historial
    ColaboradorPuesto crear(ColaboradorPuesto colaboradorPuesto);

    // Actualizar registro existente
    ColaboradorPuesto actualizar(Long id, ColaboradorPuesto colaboradorPuesto);

    // Eliminar registro
    void eliminar(Long id);
}
