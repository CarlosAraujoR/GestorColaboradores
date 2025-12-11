package com.gestioncol.demo.repository;

import com.gestioncol.demo.model.ColaboradorPuesto;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface ColaboradorPuestoRepository extends JpaRepository<ColaboradorPuesto, Long> {

    // Obtener historial de un colaborador específico ordenado por fecha e ID
    List<ColaboradorPuesto> findByColaboradorIdOrderByFechaInicioDescIdDesc(Long colaboradorId);

    // Filtrar por estado del puesto ordenado por fecha e ID
    List<ColaboradorPuesto> findByEstadoPuestoOrderByFechaInicioDescIdDesc(String estadoPuesto);

    // Obtener todos los registros ordenados por fecha de inicio e ID descendente
    List<ColaboradorPuesto> findAllByOrderByFechaInicioDescIdDesc();
}
