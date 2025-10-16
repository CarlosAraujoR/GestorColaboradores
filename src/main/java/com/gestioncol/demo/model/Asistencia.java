package com.gestioncol.demo.model;

import jakarta.persistence.*;

import java.time.LocalDate;
import java.time.LocalDateTime;

@Entity
@Table(name = "t_asistencia")
public class Asistencia {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "date", nullable = false)
    private LocalDate fecha;


    @Column(name = "start_time", nullable = false)
    private LocalDateTime horaIngreso;

    @Column(name = "exit_time", nullable = false)
    private LocalDateTime horaSalida;

    /* A revisar
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "colaborador_id", nullable = false)
    private ColaboradorPuesto colaboradorPuesto;

     */

}
