package com.gestioncol.demo.repository;

import com.gestioncol.demo.model.Colaborador;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface ColaboradorRepository extends JpaRepository<Colaborador, Long> {
    boolean existsByDni(String dni);

    Optional<Colaborador> findByDni(String dni);

    List<Colaborador> findByEstado(String estado);

    // Listar todos excepto los eliminados
    List<Colaborador> findByEstadoNot(String estado);
}
