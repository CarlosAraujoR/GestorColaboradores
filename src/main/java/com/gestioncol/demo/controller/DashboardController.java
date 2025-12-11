package com.gestioncol.demo.controller;

import com.gestioncol.demo.model.Colaborador;
import com.gestioncol.demo.repository.*;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDate;
import java.util.HashMap;
import java.util.List;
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

        // Total de colaboradores (excluyendo eliminados)
        metricas.put("totalColaboradores", colaboradorRepository.findByEstadoNot("Eliminado").size());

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

        // Obtener todos los colaboradores no eliminados
        List<Colaborador> colaboradores = colaboradorRepository.findByEstadoNot("Eliminado");

        // Inicializar todas las áreas con 0
        areaRepository.findAll().forEach(area -> {
            distribucion.put(area.getNombre(), 0L);
        });

        // Contar colaboradores por área (basado en el puesto)
        colaboradores.forEach(colaborador -> {
            if (colaborador.getPuesto() != null && colaborador.getPuesto().getArea() != null) {
                String nombreArea = colaborador.getPuesto().getArea().getNombre();
                distribucion.put(nombreArea, distribucion.getOrDefault(nombreArea, 0L) + 1);
            }
        });

        return ResponseEntity.ok(distribucion);
    }

    @GetMapping("/distribucion-sedes")
    public ResponseEntity<Map<String, Object>> distribucionPorSede() {
        Map<String, Object> distribucion = new HashMap<>();

        // Obtener todos los colaboradores no eliminados
        List<Colaborador> colaboradores = colaboradorRepository.findByEstadoNot("Eliminado");

        // Inicializar todas las sedes con 0
        sedeRepository.findAll().forEach(sede -> {
            Map<String, Object> infoSede = new HashMap<>();
            infoSede.put("total", 0);
            infoSede.put("ciudad", sede.getCiudad());
            distribucion.put(sede.getNombreSede(), infoSede);
        });

        // Contar colaboradores por sede
        colaboradores.forEach(colaborador -> {
            if (colaborador.getSede() != null) {
                String nombreSede = colaborador.getSede().getNombreSede();
                if (distribucion.containsKey(nombreSede)) {
                    @SuppressWarnings("unchecked")
                    Map<String, Object> infoSede = (Map<String, Object>) distribucion.get(nombreSede);
                    infoSede.put("total", (Integer) infoSede.get("total") + 1);
                }
            }
        });

        return ResponseEntity.ok(distribucion);
    }
}
