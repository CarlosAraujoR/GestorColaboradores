package com.gestioncol.demo.model;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor

@Entity
@Table(name = "t_area")
public class Area {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "nombre", nullable = false, length = 100)
    private String nombre; // Desarrollo, RRHH, Finanzas, Operaciones, etc.

    @Column(name = "descripcion", length = 255)
    private String descripcion; // Ej: "Desarrollo de software y tecnología"

    @Column(name = "icono", length = 50)
    private String icono; // Nombre del icono para el frontend

    @Column(name = "color", length = 20)
    private String color; // Color hexadecimal para representación visual
}
