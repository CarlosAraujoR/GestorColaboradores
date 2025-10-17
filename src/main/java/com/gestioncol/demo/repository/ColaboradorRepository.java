package com.gestioncol.demo.repository;

import com.gestioncol.demo.model.Colaborador;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ColaboradorRepository extends JpaRepository<Colaborador, Long>{
    boolean existsByDni(String dni);
}
