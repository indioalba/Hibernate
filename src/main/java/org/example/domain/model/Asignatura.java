package org.example.domain.model;

import jakarta.persistence.*;

import java.util.HashSet;
import java.util.Set;

@Entity
@Table(name = "asignaturas")
public class Asignatura {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false, unique = true, length = 80)
    private String nombre;

    @Column(name = "plazas_libres", nullable = false)
    private int plazasLibres;

    @OneToMany(mappedBy = "asignatura")
    private Set<Matricula> matriculas = new HashSet<>();

    @Version
    private Long version;

    protected Asignatura() {
    }

    public Asignatura(String nombre) {
        this(nombre, 0);
    }

    public Asignatura(String nombre, int plazasLibres) {
        this.nombre = nombre;
        this.plazasLibres = plazasLibres;
    }

    public Long getId() {
        return id;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public int getPlazasLibres() {
        return plazasLibres;
    }

    public void setPlazasLibres(int plazasLibres) {
        this.plazasLibres = plazasLibres;
    }

    public Set<Matricula> getMatriculas() {
        return matriculas;
    }

    public void setMatriculas(Set<Matricula> matriculas) {
        this.matriculas = matriculas;
    }

    public Long getVersion() {
        return version;
    }

    @Override
    public String toString() {
        return "Asignatura{id=" + id + ", nombre='" + nombre + "', plazasLibres=" + plazasLibres + "}";
    }
}


