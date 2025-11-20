package com.gestioncol.demo.model;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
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
@Table(name = "t_puesto")
public class Puesto {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "nombre", nullable = false, length = 100)
    private String nombre; // Ej: Desarrollador Senior, Desarrollador Junior

    @Column(name = "descripcion", length = 255)
    private String descripcion;

    // Relación con el área a la que pertenece
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "area_id")
    @JsonIgnoreProperties({ "puestos", "colaboradores", "hibernateLazyInitializer", "handler" })
    private Area area;

    // Historial de colaboradores que han ocupado este puesto
    @OneToMany(mappedBy = "puesto", cascade = CascadeType.ALL, fetch = FetchType.LAZY)
    @JsonIgnoreProperties({ "puesto", "colaborador", "hibernateLazyInitializer", "handler" })
    private List<ColaboradorPuesto> historialColaboradores;
}
