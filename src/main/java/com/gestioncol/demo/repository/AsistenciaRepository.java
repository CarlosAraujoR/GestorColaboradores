package com.gestioncol.demo.repository;

import com.gestioncol.demo.model.Asistencia;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.time.LocalDate;

@Repository
public interface AsistenciaRepository extends JpaRepository<Asistencia, Long> {

    @Query("SELECT COUNT(a) FROM Asistencia a WHERE a.fecha = :fecha")
    Long contarAsistenciasDelDia(LocalDate fecha);
}
