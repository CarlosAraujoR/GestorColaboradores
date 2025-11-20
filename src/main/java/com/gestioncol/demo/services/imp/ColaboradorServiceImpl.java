package com.gestioncol.demo.services.imp;

import com.gestioncol.demo.model.Colaborador;
import com.gestioncol.demo.repository.ColaboradorRepository;
import com.gestioncol.demo.services.ColaboradorService;
import org.springframework.stereotype.Service;
import java.util.List;
import java.util.Optional;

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
    public Optional<Colaborador> obtenerPorId(Long id) {
        return repo.findById(id);
    }

    @Override
    public Optional<Colaborador> obtenerPorDni(String dni) {
        return repo.findByDni(dni);
    }

    @Override
    public Colaborador crear(Colaborador c) {
        if (repo.existsByDni(c.getDni())) {
            throw new IllegalArgumentException("DNI ya registrado");
        }
        c.setEstado("Activo"); // Por defecto activo
        return repo.save(c);
    }

    @Override
    public Colaborador actualizar(Long id, Colaborador c) {
        return repo.findById(id)
                .map(existente -> {
                    existente.setNombre(c.getNombre());
                    existente.setApellido(c.getApellido());
                    existente.setTelefono(c.getTelefono());
                    existente.setEmail(c.getEmail());
                    existente.setFechaIngreso(c.getFechaIngreso());
                    existente.setEstado(c.getEstado());
                    existente.setPuesto(c.getPuesto());
                    existente.setSede(c.getSede());
                    existente.setUrlFoto(c.getUrlFoto());
                    return repo.save(existente);
                })
                .orElseThrow(() -> new IllegalArgumentException("Colaborador no encontrado"));
    }

    @Override
    public void eliminar(Long id) {
        if (!repo.existsById(id)) {
            throw new IllegalArgumentException("Colaborador no encontrado");
        }
        repo.deleteById(id);
    }

    @Override
    public List<Colaborador> listarActivos() {
        return repo.findByEstado("Activo");
    }
}