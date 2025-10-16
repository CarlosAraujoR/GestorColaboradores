package com.gestioncol.demo.model;

import jakarta.persistence.*;

@Entity
@Table(name = "t_modalidad")
public class Modalidad {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "title")
    private String title;

    @Column(name = "description")
    private String descipcion;
}
