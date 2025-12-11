package com.gestioncol.demo.controller;

import com.gestioncol.demo.model.Modalidad;
import com.gestioncol.demo.services.ModalidadService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/modalidades")
@CrossOrigin(origins = "*")
public class ModalidadController {

    @Autowired
    private ModalidadService modalidadService;

    // Listar todas las modalidades
    @GetMapping
    public ResponseEntity<List<Modalidad>> listarTodas() {
        List<Modalidad> modalidades = modalidadService.listarTodas();
        return ResponseEntity.ok(modalidades);
    }

    // Obtener modalidad por ID
    @GetMapping("/{id}")
    public ResponseEntity<Modalidad> obtenerPorId(@PathVariable Long id) {
        return modalidadService.obtenerPorId(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    // Crear nueva modalidad
    @PostMapping
    public ResponseEntity<Modalidad> crear(@RequestBody Modalidad modalidad) {
        Modalidad nuevaModalidad = modalidadService.crear(modalidad);
        return ResponseEntity.status(HttpStatus.CREATED).body(nuevaModalidad);
    }

    // Actualizar modalidad existente
    @PutMapping("/{id}")
    public ResponseEntity<Modalidad> actualizar(
            @PathVariable Long id,
            @RequestBody Modalidad modalidad) {
        try {
            Modalidad actualizada = modalidadService.actualizar(id, modalidad);
            return ResponseEntity.ok(actualizada);
        } catch (RuntimeException e) {
            return ResponseEntity.notFound().build();
        }
    }

    // Eliminar modalidad
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> eliminar(@PathVariable Long id) {
        try {
            modalidadService.eliminar(id);
            return ResponseEntity.noContent().build();
        } catch (RuntimeException e) {
            return ResponseEntity.notFound().build();
        }
    }
}
