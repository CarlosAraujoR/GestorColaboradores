package com.gestioncol.demo.services;

import com.gestioncol.demo.model.Colaborador;
import java.util.List;
import java.util.Optional;

public interface ColaboradorService {
    List<Colaborador> listarTodos();

    Optional<Colaborador> obtenerPorId(Long id);

    Optional<Colaborador> obtenerPorDni(String dni);

    Colaborador crear(Colaborador c);

    Colaborador actualizar(Long id, Colaborador c);

    void eliminar(Long id);

    List<Colaborador> listarActivos();
}
