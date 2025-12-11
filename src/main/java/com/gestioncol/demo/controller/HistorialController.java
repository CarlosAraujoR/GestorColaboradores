package com.gestioncol.demo.controller;

import com.gestioncol.demo.model.ColaboradorPuesto;
import com.gestioncol.demo.services.ColaboradorPuestoService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/historial")
@CrossOrigin(origins = "*")
public class HistorialController {

    @Autowired
    private ColaboradorPuestoService colaboradorPuestoService;

    // Listar todo el historial ordenado por fecha
    @GetMapping
    public ResponseEntity<List<ColaboradorPuesto>> listarTodos() {
        List<ColaboradorPuesto> historial = colaboradorPuestoService.listarTodosOrdenados();
        return ResponseEntity.ok(historial);
    }

    // Obtener historial de un colaborador específico
    @GetMapping("/colaborador/{colaboradorId}")
    public ResponseEntity<List<ColaboradorPuesto>> obtenerPorColaborador(@PathVariable Long colaboradorId) {
        List<ColaboradorPuesto> historial = colaboradorPuestoService.obtenerPorColaboradorIdOrdenado(colaboradorId);
        return ResponseEntity.ok(historial);
    }

    // Obtener un registro específico por ID
    @GetMapping("/{id}")
    public ResponseEntity<ColaboradorPuesto> obtenerPorId(@PathVariable Long id) {
        return colaboradorPuestoService.obtenerPorId(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    // Filtrar por estado (Activo/Cesado)
    @GetMapping("/estado/{estado}")
    public ResponseEntity<List<ColaboradorPuesto>> obtenerPorEstado(@PathVariable String estado) {
        List<ColaboradorPuesto> historial = colaboradorPuestoService.obtenerPorEstado(estado);
        return ResponseEntity.ok(historial);
    }

    // Crear nuevo registro de historial
    @PostMapping
    public ResponseEntity<ColaboradorPuesto> crear(@RequestBody ColaboradorPuesto colaboradorPuesto) {
        ColaboradorPuesto nuevoRegistro = colaboradorPuestoService.crear(colaboradorPuesto);
        return ResponseEntity.status(HttpStatus.CREATED).body(nuevoRegistro);
    }

    // Actualizar registro existente
    @PutMapping("/{id}")
    public ResponseEntity<ColaboradorPuesto> actualizar(
            @PathVariable Long id,
            @RequestBody ColaboradorPuesto colaboradorPuesto) {
        try {
            ColaboradorPuesto actualizado = colaboradorPuestoService.actualizar(id, colaboradorPuesto);
            return ResponseEntity.ok(actualizado);
        } catch (RuntimeException e) {
            return ResponseEntity.notFound().build();
        }
    }

    // Eliminar registro
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> eliminar(@PathVariable Long id) {
        try {
            colaboradorPuestoService.eliminar(id);
            return ResponseEntity.noContent().build();
        } catch (RuntimeException e) {
            return ResponseEntity.notFound().build();
        }
    }
}
