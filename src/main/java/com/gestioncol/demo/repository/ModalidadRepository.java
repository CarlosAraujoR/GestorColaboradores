package com.gestioncol.demo.repository;

import com.gestioncol.demo.model.Modalidad;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface ModalidadRepository extends JpaRepository<Modalidad, Long> {
    // Métodos básicos heredados de JpaRepository
}
