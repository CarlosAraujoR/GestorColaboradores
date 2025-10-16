package com.gestioncol.demo.model;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.util.List;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor

@Entity
@Table (name = "t_puesto")
public class Puesto {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "charge_name")
    private String nombreDelCargo;

    @Column(name = "description", length = 200)
    private String descripcion;

    @OneToMany (mappedBy = "puesto", targetEntity = ColaboradorPuesto.class,fetch = FetchType.LAZY)
    private List<ColaboradorPuesto> colaboradorPuesto;
}
