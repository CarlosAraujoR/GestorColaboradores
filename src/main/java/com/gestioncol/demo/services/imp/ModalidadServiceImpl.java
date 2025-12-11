package com.gestioncol.demo.services.imp;

import com.gestioncol.demo.model.Modalidad;
import com.gestioncol.demo.repository.ModalidadRepository;
import com.gestioncol.demo.services.ModalidadService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class ModalidadServiceImpl implements ModalidadService {

    @Autowired
    private ModalidadRepository modalidadRepository;

    @Override
    public List<Modalidad> listarTodas() {
        return modalidadRepository.findAll();
    }

    @Override
    public Optional<Modalidad> obtenerPorId(Long id) {
        return modalidadRepository.findById(id);
    }

    @Override
    public Modalidad crear(Modalidad modalidad) {
        return modalidadRepository.save(modalidad);
    }

    @Override
    public Modalidad actualizar(Long id, Modalidad modalidad) {
        if (modalidadRepository.existsById(id)) {
            modalidad.setId(id);
            return modalidadRepository.save(modalidad);
        }
        throw new RuntimeException("Modalidad no encontrada con ID: " + id);
    }

    @Override
    public void eliminar(Long id) {
        if (modalidadRepository.existsById(id)) {
            modalidadRepository.deleteById(id);
        } else {
            throw new RuntimeException("Modalidad no encontrada con ID: " + id);
        }
    }
}
