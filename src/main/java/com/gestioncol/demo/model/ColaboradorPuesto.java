package com.gestioncol.demo.model;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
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
    @ManyToOne(fetch = FetchType.EAGER)
    @JoinColumn(name = "colaborador_id")
    @JsonIgnoreProperties({ "historialPuestos", "puesto", "sede", "hibernateLazyInitializer", "handler" })
    private Colaborador colaborador;

    // Relación con Puesto
    @ManyToOne(fetch = FetchType.EAGER)
    @JoinColumn(name = "puesto_id")
    @JsonIgnoreProperties({ "historialColaboradores", "hibernateLazyInitializer", "handler" })
    private Puesto puesto;

    // Relación con Área
    @ManyToOne(fetch = FetchType.EAGER)
    @JoinColumn(name = "area_id")
    @JsonIgnoreProperties({ "hibernateLazyInitializer", "handler" })
    private Area area;

    // Relación con Modalidad
    @ManyToOne(fetch = FetchType.EAGER)
    @JoinColumn(name = "modalidad_id")
    @JsonIgnoreProperties({ "hibernateLazyInitializer", "handler" })
    private Modalidad modalidad;
}
