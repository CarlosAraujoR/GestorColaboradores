package com.gestioncol.demo.services.imp;

import com.gestioncol.demo.model.Colaborador;
import com.gestioncol.demo.repository.ColaboradorRepository;
import com.gestioncol.demo.services.ColaboradorService;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class ColaboradorServiceImpl implements ColaboradorService {

    private final ColaboradorRepository repo;

    public ColaboradorServiceImpl(ColaboradorRepository repo) {
        this.repo = repo;
    }

    @Override
    public List<Colaborador> listarTodos() {
        return repo.findAll();
    }

    @Override
    public Colaborador crear(Colaborador c) {
        if (repo.existsByDni(c.getDni())) {
            throw new IllegalArgumentException("Dni ya registrado");
        }
        return repo.save(c);
    }
}