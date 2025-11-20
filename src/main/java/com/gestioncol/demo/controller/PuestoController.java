package com.gestioncol.demo.controller;

import com.gestioncol.demo.model.Puesto;
import com.gestioncol.demo.repository.PuestoRepository;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/puestos")
public class PuestoController {

    private final PuestoRepository puestoRepository;

    public PuestoController(PuestoRepository puestoRepository) {
        this.puestoRepository = puestoRepository;
    }

    @GetMapping
    public ResponseEntity<List<Puesto>> listarTodos() {
        return ResponseEntity.ok(puestoRepository.findAll());
    }

    @GetMapping("/{id}")
    public ResponseEntity<Puesto> obtenerPorId(@PathVariable Long id) {
        return puestoRepository.findById(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @GetMapping("/area/{areaId}")
    public ResponseEntity<List<Puesto>> listarPorArea(@PathVariable Long areaId) {
        return ResponseEntity.ok(puestoRepository.findByAreaId(areaId));
    }

    @PostMapping
    public ResponseEntity<Puesto> crear(@RequestBody Puesto puesto) {
        Puesto nuevoPuesto = puestoRepository.save(puesto);
        return ResponseEntity.status(201).body(nuevoPuesto);
    }

    @PutMapping("/{id}")
    public ResponseEntity<Puesto> actualizar(@PathVariable Long id, @RequestBody Puesto puesto) {
        if (!puestoRepository.existsById(id)) {
            return ResponseEntity.notFound().build();
        }
        puesto.setId(id);
        return ResponseEntity.ok(puestoRepository.save(puesto));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> eliminar(@PathVariable Long id) {
        if (!puestoRepository.existsById(id)) {
            return ResponseEntity.notFound().build();
        }
        puestoRepository.deleteById(id);
        return ResponseEntity.noContent().build();
    }
}
