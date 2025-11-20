package com.gestioncol.demo.repository;

import com.gestioncol.demo.model.Puesto;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface PuestoRepository extends JpaRepository<Puesto, Long> {
    List<Puesto> findByAreaId(Long areaId);
}
