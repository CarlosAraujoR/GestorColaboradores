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

    @Column(name = "fecha_inicio", nullable = false)
    private LocalDate fechaInicio;

    @Column(name = "fecha_fin")
    private LocalDate fechaFin;

    @Column(name = "salario", nullable = false)
    private Double salario;

    @Column(name = "responsabilidades", length = 500)
    private String responsabilidades;

    @Column(name = "estado_puesto", length = 20)
    private String estadoPuesto; // "Activo", "Cesado"

    // Relación con Colaborador
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "colaborador_id")
    private Colaborador colaborador;

    // Relación con Puesto
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "puesto_id")
    private Puesto puesto;

    // Relación con Área
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "area_id")
    private Area area;

    // Relación con Modalidad
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "modalidad_id")
    private Modalidad modalidad;
}
