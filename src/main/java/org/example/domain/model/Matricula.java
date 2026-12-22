package org.example.domain.model;

import jakarta.persistence.*;

import java.math.BigDecimal;
import java.util.Objects;

@Entity
@Table(
        name = "matriculas",
        uniqueConstraints = @UniqueConstraint(columnNames = {"alumno_id", "asignatura_id"})
)
public class Matricula {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "alumno_id", nullable = false)
    private Alumno alumno;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "asignatura_id", nullable = false)
    private Asignatura asignatura;

    @Column(precision = 4, scale = 2)
    private BigDecimal nota;

    protected Matricula() {
    }

    public Matricula(Alumno alumno, Asignatura asignatura) {
        this(alumno, asignatura, null);
    }

    public Matricula(Alumno alumno, Asignatura asignatura, BigDecimal nota) {
        this.alumno = Objects.requireNonNull(alumno, "El alumno es obligatorio");
        this.asignatura = Objects.requireNonNull(asignatura, "La asignatura es obligatoria");
        this.nota = nota;
    }

    public Long getId() {
        return id;
    }

    public Alumno getAlumno() {
        return alumno;
    }

    public void setAlumno(Alumno alumno) {
        this.alumno = alumno;
    }

    public Asignatura getAsignatura() {
        return asignatura;
    }

    public void setAsignatura(Asignatura asignatura) {
        this.asignatura = asignatura;
    }

    public BigDecimal getNota() {
        return nota;
    }

    public void setNota(BigDecimal nota) {
        this.nota = nota;
    }

    @Override
    public String toString() {
        return "Matricula{id=" + id + ", nota=" + nota + "}";
    }
}
