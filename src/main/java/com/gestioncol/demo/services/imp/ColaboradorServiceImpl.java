package com.gestioncol.demo.services.imp;

import com.gestioncol.demo.model.Colaborador;
import com.gestioncol.demo.model.ColaboradorPuesto;
import com.gestioncol.demo.model.Puesto;
import com.gestioncol.demo.repository.ColaboradorPuestoRepository;
import com.gestioncol.demo.repository.ColaboradorRepository;
import com.gestioncol.demo.repository.PuestoRepository;
import com.gestioncol.demo.services.ColaboradorService;
import org.springframework.stereotype.Service;
import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

@Service
public class ColaboradorServiceImpl implements ColaboradorService {

    private final ColaboradorRepository repo;
    private final ColaboradorPuestoRepository colaboradorPuestoRepository;
    private final PuestoRepository puestoRepository;

    public ColaboradorServiceImpl(ColaboradorRepository repo,
            ColaboradorPuestoRepository colaboradorPuestoRepository,
            PuestoRepository puestoRepository) {
        this.repo = repo;
        this.colaboradorPuestoRepository = colaboradorPuestoRepository;
        this.puestoRepository = puestoRepository;
    }

    @Override
    public List<Colaborador> listarTodos() {
        return repo.findByEstadoNot("Eliminado");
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

        // Guardar el colaborador primero
        Colaborador colaboradorGuardado = repo.save(c);

        // Crear automáticamente el primer registro en el historial
        if (colaboradorGuardado.getPuesto() != null) {
            // Cargar el puesto completo desde la BD para obtener el área
            Optional<Puesto> puestoCompleto = puestoRepository.findById(colaboradorGuardado.getPuesto().getId());

            ColaboradorPuesto historial = new ColaboradorPuesto();
            historial.setColaborador(colaboradorGuardado);
            historial.setPuesto(colaboradorGuardado.getPuesto());

            // Asignar área desde el puesto completo
            if (puestoCompleto.isPresent() && puestoCompleto.get().getArea() != null) {
                historial.setArea(puestoCompleto.get().getArea());
            }

            historial.setFechaInicio(colaboradorGuardado.getFechaIngreso());
            historial.setFechaFin(null);
            historial.setEstadoPuesto("Activo");
            historial.setSalario(0.0);
            historial.setResponsabilidades("Responsabilidades iniciales del puesto");
            historial.setModalidad(null);

            colaboradorPuestoRepository.save(historial);
        }

        return colaboradorGuardado;
    }

    @Override
    public Colaborador actualizar(Long id, Colaborador c) {
        return repo.findById(id)
                .map(existente -> {
                    // Verificar si cambió el puesto
                    boolean cambioDepuesto = existente.getPuesto() != null &&
                            c.getPuesto() != null &&
                            !existente.getPuesto().getId().equals(c.getPuesto().getId());

                    if (cambioDepuesto) {
                        // Cerrar el registro actual en el historial
                        List<ColaboradorPuesto> historialActual = colaboradorPuestoRepository
                                .findByColaboradorIdOrderByFechaInicioDescIdDesc(id);

                        if (!historialActual.isEmpty()) {
                            ColaboradorPuesto ultimoRegistro = historialActual.get(0);
                            if (ultimoRegistro.getFechaFin() == null) {
                                ultimoRegistro.setFechaFin(LocalDate.now());
                                ultimoRegistro.setEstadoPuesto("Cesado");
                                colaboradorPuestoRepository.save(ultimoRegistro);
                            }
                        }

                        // Crear nuevo registro en el historial
                        // Cargar el puesto completo desde la BD para obtener el área
                        Optional<Puesto> puestoCompleto = puestoRepository.findById(c.getPuesto().getId());

                        ColaboradorPuesto nuevoHistorial = new ColaboradorPuesto();
                        nuevoHistorial.setColaborador(existente);
                        nuevoHistorial.setPuesto(c.getPuesto());

                        // Asignar área desde el puesto completo
                        if (puestoCompleto.isPresent() && puestoCompleto.get().getArea() != null) {
                            nuevoHistorial.setArea(puestoCompleto.get().getArea());
                        }

                        nuevoHistorial.setFechaInicio(LocalDate.now());
                        nuevoHistorial.setFechaFin(null);
                        nuevoHistorial.setEstadoPuesto("Activo");
                        nuevoHistorial.setSalario(0.0);
                        nuevoHistorial.setResponsabilidades("Nuevo puesto asignado");
                        nuevoHistorial.setModalidad(null);

                        colaboradorPuestoRepository.save(nuevoHistorial);
                    }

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
        Colaborador colaborador = repo.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("Colaborador no encontrado"));

        // Soft delete: marcar como Eliminado en lugar de borrar
        colaborador.setEstado("Eliminado");
        repo.save(colaborador);

        // Cerrar el historial activo del colaborador
        List<ColaboradorPuesto> historialActivo = colaboradorPuestoRepository
                .findByColaboradorIdOrderByFechaInicioDescIdDesc(id);

        if (!historialActivo.isEmpty()) {
            ColaboradorPuesto ultimoRegistro = historialActivo.get(0);
            if (ultimoRegistro.getFechaFin() == null) {
                ultimoRegistro.setFechaFin(LocalDate.now());
                ultimoRegistro.setEstadoPuesto("Cesado");
                colaboradorPuestoRepository.save(ultimoRegistro);
            }
        }
    }

    @Override
    public List<Colaborador> listarActivos() {
        return repo.findByEstado("Activo");
    }
}
