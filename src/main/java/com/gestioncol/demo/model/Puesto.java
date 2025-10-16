package com.gestioncol.demo.model;

import jakarta.persistence.*;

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

}
