package com.gestioncol.demo.model;

import jakarta.persistence.*;

import java.time.LocalDate;

@Entity
@Table(name = "t_colaborador_puesto")
public class ColaboradorPuesto {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;


    private LocalDate fechaIngreso;
    private LocalDate fechaFinalizacion;
    private String motivo;
    private String descripcion;
    private Double sueldoBase;
    private Byte id_modalidad;
}
