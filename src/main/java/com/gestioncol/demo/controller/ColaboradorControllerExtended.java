package com.gestioncol.demo.controller;

import com.gestioncol.demo.model.Colaborador;
import com.gestioncol.demo.model.ColaboradorPuesto;
import com.gestioncol.demo.model.Modalidad;
import com.gestioncol.demo.repository.ColaboradorPuestoRepository;
import com.gestioncol.demo.repository.ModalidadRepository;
import com.gestioncol.demo.services.ColaboradorService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/colaboradores")
@CrossOrigin(origins = "*")
public class ColaboradorControllerExtended {

    @Autowired
    private ColaboradorService colaboradorService;

    @Autowired
    private ColaboradorPuestoRepository colaboradorPuestoRepository;

    @Autowired
    private ModalidadRepository modalidadRepository;

    // DTO para recibir datos completos del colaborador
    public static class ColaboradorConHistorialDTO {
        public Long id;
        public String nombre;
        public String apellido;
        public String dni;
        public String telefono;
        public String email;
        public String fechaIngreso;
        public String estado;
        public Long puestoId;
        public Long sedeId;
        public Double salario;
        public Long modalidadId;
        public String responsabilidades;
    }

    @PostMapping("/con-historial")
    public ResponseEntity<Colaborador> crearConHistorial(@RequestBody ColaboradorConHistorialDTO dto) {
        // Crear el colaborador básico
        Colaborador colaborador = new Colaborador();
        colaborador.setNombre(dto.nombre);
        colaborador.setApellido(dto.apellido);
        colaborador.setDni(dto.dni);
        colaborador.setTelefono(dto.telefono);
        colaborador.setEmail(dto.email);
        colaborador.setFechaIngreso(java.time.LocalDate.parse(dto.fechaIngreso));
        colaborador.setEstado(dto.estado != null ? dto.estado : "Activo");

        if (dto.puestoId != null) {
            com.gestioncol.demo.model.Puesto puesto = new com.gestioncol.demo.model.Puesto();
            puesto.setId(dto.puestoId);
            colaborador.setPuesto(puesto);
        }

        if (dto.sedeId != null) {
            com.gestioncol.demo.model.Sede sede = new com.gestioncol.demo.model.Sede();
            sede.setId(dto.sedeId);
            colaborador.setSede(sede);
        }

        // Guardar colaborador (esto creará el historial automáticamente)
        Colaborador guardado = colaboradorService.crear(colaborador);

        // Actualizar el historial con salario, modalidad y responsabilidades
        if (guardado.getPuesto() != null
                && (dto.salario != null || dto.modalidadId != null || dto.responsabilidades != null)) {
            List<ColaboradorPuesto> historial = colaboradorPuestoRepository
                    .findByColaboradorIdOrderByFechaInicioDescIdDesc(guardado.getId());

            if (!historial.isEmpty()) {
                ColaboradorPuesto ultimoRegistro = historial.get(0);

                if (dto.salario != null && dto.salario > 0) {
                    ultimoRegistro.setSalario(dto.salario);
                }

                if (dto.modalidadId != null) {
                    Modalidad modalidad = new Modalidad();
                    modalidad.setId(dto.modalidadId);
                    ultimoRegistro.setModalidad(modalidad);
                }

                if (dto.responsabilidades != null && !dto.responsabilidades.trim().isEmpty()) {
                    ultimoRegistro.setResponsabilidades(dto.responsabilidades);
                }

                colaboradorPuestoRepository.save(ultimoRegistro);
            }
        }

        return ResponseEntity.status(HttpStatus.CREATED).body(guardado);
    }
}
