package com.gestioncol.demo.repository;

import com.gestioncol.demo.model.ColaboradorPuesto;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface ColaboradorPuestoRepository extends JpaRepository<ColaboradorPuesto, Long> {
    
    // Obtener historial de un colaborador específico
    List<ColaboradorPuesto> findByColaboradorId(Long colaboradorId);
    
    // Obtener historial de un colaborador ordenado por fecha de inicio descendente
    List<ColaboradorPuesto> findByColaboradorIdOrderByFechaInicioDesc(Long colaboradorId);
    
    // Filtrar por estado del puesto
    List<ColaboradorPuesto> findByEstadoPuesto(String estadoPuesto);
    
    // Obtener todos los registros ordenados por fecha de inicio descendente
    List<ColaboradorPuesto> findAllByOrderByFechaInicioDesc();
}
