package com.gestioncol.demo.services;

import com.gestioncol.demo.model.Colaborador;
import java.util.List;

public interface ColaboradorService {
    List<Colaborador> listarTodos();
    Colaborador crear(Colaborador c);
}
