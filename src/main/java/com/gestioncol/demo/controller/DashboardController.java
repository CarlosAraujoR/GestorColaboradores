package com.gestioncol.demo.controller;

import com.gestioncol.demo.repository.*;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDate;
import java.util.HashMap;
import java.util.Map;

@RestController
@RequestMapping("/api/dashboard")
public class DashboardController {

    private final ColaboradorRepository colaboradorRepository;
    private final AsistenciaRepository asistenciaRepository;
    private final AreaRepository areaRepository;
    private final SedeRepository sedeRepository;

    public DashboardController(ColaboradorRepository colaboradorRepository,
            AsistenciaRepository asistenciaRepository,
            AreaRepository areaRepository,
            SedeRepository sedeRepository) {
        this.colaboradorRepository = colaboradorRepository;
        this.asistenciaRepository = asistenciaRepository;
        this.areaRepository = areaRepository;
        this.sedeRepository = sedeRepository;
    }

    @GetMapping("/metricas")
    public ResponseEntity<Map<String, Object>> obtenerMetricas() {
        Map<String, Object> metricas = new HashMap<>();

        // Total de colaboradores
        metricas.put("totalColaboradores", colaboradorRepository.count());

        // Asistencias del día
        Long asistenciasHoy = asistenciaRepository.contarAsistenciasDelDia(LocalDate.now());
        metricas.put("asistenciasHoy", asistenciasHoy);

        // Total de áreas
        metricas.put("totalAreas", areaRepository.count());

        // Total de sedes
        metricas.put("totalSedes", sedeRepository.count());

        return ResponseEntity.ok(metricas);
    }

    @GetMapping("/distribucion-areas")
    public ResponseEntity<Map<String, Long>> distribucionPorArea() {
        Map<String, Long> distribucion = new HashMap<>();

        // Aquí puedes agregar una consulta personalizada para contar colaboradores por
        // área
        // Por ahora retorna las áreas
        areaRepository.findAll().forEach(area -> {
            distribucion.put(area.getNombre(), 0L); // Placeholder, después agregamos query
        });

        return ResponseEntity.ok(distribucion);
    }

    @GetMapping("/distribucion-sedes")
    public ResponseEntity<Map<String, Object>> distribucionPorSede() {
        Map<String, Object> distribucion = new HashMap<>();

        // Aquí puedes agregar una consulta personalizada para contar colaboradores por
        // sede
        sedeRepository.findAll().forEach(sede -> {
            Map<String, Object> infoSede = new HashMap<>();
            infoSede.put("total", 0); // Placeholder
            infoSede.put("ciudad", sede.getCiudad());
            distribucion.put(sede.getNombreSede(), infoSede);
        });

        return ResponseEntity.ok(distribucion);
    }
}
