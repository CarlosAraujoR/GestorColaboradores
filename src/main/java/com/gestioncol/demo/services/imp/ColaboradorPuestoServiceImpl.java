package com.gestioncol.demo.services.imp;

import com.gestioncol.demo.model.ColaboradorPuesto;
import com.gestioncol.demo.repository.ColaboradorPuestoRepository;
import com.gestioncol.demo.services.ColaboradorPuestoService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class ColaboradorPuestoServiceImpl implements ColaboradorPuestoService {

    @Autowired
    private ColaboradorPuestoRepository colaboradorPuestoRepository;

    @Override
    public List<ColaboradorPuesto> listarTodos() {
        return colaboradorPuestoRepository.findAllByOrderByFechaInicioDescIdDesc();
    }

    @Override
    public List<ColaboradorPuesto> listarTodosOrdenados() {
        return colaboradorPuestoRepository.findAllByOrderByFechaInicioDescIdDesc();
    }

    @Override
    public Optional<ColaboradorPuesto> obtenerPorId(Long id) {
        return colaboradorPuestoRepository.findById(id);
    }

    @Override
    public List<ColaboradorPuesto> obtenerPorColaboradorId(Long colaboradorId) {
        return colaboradorPuestoRepository.findByColaboradorIdOrderByFechaInicioDescIdDesc(colaboradorId);
    }

    @Override
    public List<ColaboradorPuesto> obtenerPorColaboradorIdOrdenado(Long colaboradorId) {
        return colaboradorPuestoRepository.findByColaboradorIdOrderByFechaInicioDescIdDesc(colaboradorId);
    }

    @Override
    public List<ColaboradorPuesto> obtenerPorEstado(String estado) {
        return colaboradorPuestoRepository.findByEstadoPuestoOrderByFechaInicioDescIdDesc(estado);
    }

    @Override
    public ColaboradorPuesto crear(ColaboradorPuesto colaboradorPuesto) {
        return colaboradorPuestoRepository.save(colaboradorPuesto);
    }

    @Override
    public ColaboradorPuesto actualizar(Long id, ColaboradorPuesto colaboradorPuesto) {
        if (colaboradorPuestoRepository.existsById(id)) {
            colaboradorPuesto.setId(id);
            return colaboradorPuestoRepository.save(colaboradorPuesto);
        }
        throw new RuntimeException("Registro de historial no encontrado con ID: " + id);
    }

    @Override
    public void eliminar(Long id) {
        if (colaboradorPuestoRepository.existsById(id)) {
            colaboradorPuestoRepository.deleteById(id);
        } else {
            throw new RuntimeException("Registro de historial no encontrado con ID: " + id);
        }
    }
}
