package com.gestioncol.demo.model;

import jakarta.persistence.*;

@Entity
@Table(name = "t_area")
public class Area {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name="title", length = 80)
    private String title;

    @Column(name = "sede")
    private String sede;

    
}
