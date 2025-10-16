package com.gestioncol.demo.model;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.LocalDate;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor

@Entity
@Table(name = "t_colaborador_puesto")
public class ColaboradorPuesto {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "initial_date")
    private LocalDate fechaIngreso;

    @Column(name = "end_date", nullable = true)
    private LocalDate fechaCese;

    @Column(name = "sueldo_inicial", nullable = false)
    private Double sueldoBase;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "colaborador_id") //colaborador_id es fk
    private Colaborador colaborador;

    @ManyToOne
    private Puesto puesto;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "area_id")
    private Area area;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "modalidad_id")
    private Modalidad modalidad;
}
