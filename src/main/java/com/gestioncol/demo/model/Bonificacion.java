package com.gestioncol.demo.model;

import jakarta.persistence.*;

@Entity
@Table(name = "t_bonificacion")
public class Bonificacion {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "bonification_name", nullable = false)
    private String nombre;

    @Column(name = "description", nullable = false)
    private String descripcion;

    @Column(name = "monto", nullable = true)
    private Double monto;
}
