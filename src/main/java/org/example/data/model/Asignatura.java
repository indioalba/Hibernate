package org.example.data.model;

import jakarta.persistence.*;

import java.util.HashSet;
import java.util.Set;

@Entity
public class Asignatura {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String nombre;

    public Asignatura(String nombre){
        this.nombre = nombre;
    }
    // Tabla intermedia matriculas(alumno_id, asignatura_id) generada por Hibernate
    // Si quisieramos que alumno se persistiera cuando se persiste asignatura,
    // debemos añadir CascadeType al  ManyToMany annotation
    @ManyToMany(cascade = {CascadeType.PERSIST, CascadeType.MERGE})
    @JoinTable(name = "matriculas",
            joinColumns = @JoinColumn(name = "asignatura_id"),
            inverseJoinColumns = @JoinColumn(name = "alumno_id"))
    private Set<Alumno> alumnos = new HashSet<>();

    public Long getId() {
        return id;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public void removeAlumno(Alumno alumno) {
        this.alumnos.remove(alumno);
        alumno.getAsignaturas().remove(this);
    }

    public void addAlumno(Alumno alumno) {
        this.alumnos.add(alumno);
        alumno.getAsignaturas().add(this);
    }
}


