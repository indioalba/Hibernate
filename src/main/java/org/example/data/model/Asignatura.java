package org.example.data.model;

import jakarta.persistence.*;

import java.util.HashSet;
import java.util.Set;
/*
@Entity
public class Asignatura {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String nombre;

    // Tabla intermedia matriculas(alumno_id, asignatura_id) generada por Hibernate
    @ManyToMany
    @JoinTable(name = "matriculas",
            joinColumns = @JoinColumn(name = "asignatura_id"),
            inverseJoinColumns = @JoinColumn(name = "alumno_id"))
    private Set<Alumno> alumnos = new HashSet<>();
}
*/

