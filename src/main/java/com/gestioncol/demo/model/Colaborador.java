package com.gestioncol.demo.model;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import org.springframework.cglib.core.Local;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.Date;
import java.util.HashSet;
import java.util.List;

@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter

@Entity
@Table(name = "t_colaboradores")
public class Colaborador {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "dni", unique = true, nullable = false, length = 8)
    private String dni;

    @Column(name = "first_name", nullable = false, length = 100)
    private String primerNombre;

    @Column(name = "sur_name", nullable = true, length = 100)
    private String Segundonombre;

    @Column(name = "last_name", nullable = false, length = 100)
    private String apellido;

    @Column(name = "second_last_name", nullable = true, length = 100)
    private String secondLastName;

    @Column(name = "born_date")
    private LocalDate fechaNacimiento;

    @Column(name = "personal_email", nullable = false, length = 50)
    private String emailPersonal;

    @Column(name = "profesional_email", nullable = false, length = 50)
    private String emailCorporativo;

    @Column(name = "adress", nullable = false, length = 100)
    private String direccion;

    @Column(name = "cellphone", nullable = true, length = 9)
    private String telefono;

    @Column(name = "initial_date")
    private LocalDate fechaIngreso;

    @Column(name = "end_date", nullable = true)
    private LocalDate fechaCese;

    @Column(name = "status")
    //@Enumerated(Enum)
    private String estado;

    @Column(name = "url_foto", length = 500)
    private String urlFoto;

    @OneToMany(mappedBy = "colaborador", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<Asistencia> asistencias = new ArrayList<>();

    @OneToMany(mappedBy = "colaborador", cascade = CascadeType.ALL)
    private List<HistorialCargo> historialCargos = new ArrayList<>();

    @OneToMany(mappedBy = "colaborador", cascade = CascadeType.ALL)
    private List<SolicitudAusencia> solicitudes = new ArrayList<>();

    @ManyToMany(fetch = FetchType.EAGER)
    @JoinTable(
            name = "colaboradores_roles",
            joinColumns = @JoinColumn(name = "colaborador_id"),
            inverseJoinColumns = @JoinColumn(name = "rol_id")
    )
    private Set<Rol> roles = new HashSet<>();

}
