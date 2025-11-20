package com.gestioncol.demo.controller;

import com.gestioncol.demo.model.Sede;
import com.gestioncol.demo.repository.SedeRepository;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/sedes")
public class SedeController {

    private final SedeRepository sedeRepository;

    public SedeController(SedeRepository sedeRepository) {
        this.sedeRepository = sedeRepository;
    }

    @GetMapping
    public ResponseEntity<List<Sede>> listarTodas() {
        return ResponseEntity.ok(sedeRepository.findAll());
    }

    @GetMapping("/{id}")
    public ResponseEntity<Sede> obtenerPorId(@PathVariable Long id) {
        return sedeRepository.findById(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @PostMapping
    public ResponseEntity<Sede> crear(@RequestBody Sede sede) {
        Sede nuevaSede = sedeRepository.save(sede);
        return ResponseEntity.status(201).body(nuevaSede);
    }

    @PutMapping("/{id}")
    public ResponseEntity<Sede> actualizar(@PathVariable Long id, @RequestBody Sede sede) {
        if (!sedeRepository.existsById(id)) {
            return ResponseEntity.notFound().build();
        }
        sede.setId(id);
        return ResponseEntity.ok(sedeRepository.save(sede));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> eliminar(@PathVariable Long id) {
        if (!sedeRepository.existsById(id)) {
            return ResponseEntity.notFound().build();
        }
        sedeRepository.deleteById(id);
        return ResponseEntity.noContent().build();
    }
}
