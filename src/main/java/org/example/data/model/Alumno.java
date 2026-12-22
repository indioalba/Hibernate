package org.example.data.model;
import jakarta.persistence.*;
import java.time.LocalDate;
import java.util.HashSet;
import java.util.Set;

@Entity                                   // es una entidad persistente
@Table(name = "alumnos")                  // tabla (por defecto, el nombre de la clase)
public class Alumno {

    @Id                                    // clave primaria
    @GeneratedValue(strategy = GenerationType.IDENTITY)   // AUTO_INCREMENT
    private Long id;

    @Column(nullable = false, length = 60)
    private String nombre;

    @Column(nullable = false, unique = true, length = 100)
    private String email;

    @Column(name = "nota_media", precision = 4)
    private Double notaMedia;

    @Column(name = "fecha_alta")
    private LocalDate fechaAlta = LocalDate.now();         // java.time se mapea solo

    @Enumerated(EnumType.STRING)          // guarda "PRESENCIAL" en lugar de 0
    private Modalidad modalidad = Modalidad.PRESENCIAL;

    @Embedded                             // sus campos van en columnas de esta tabla
    private Direccion direccion;

    @Transient                            // no se guarda
    private boolean seleccionado;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "curso_id")        // clave foránea
    private Curso curso;

    @OneToMany(mappedBy = "alumno")
    private Set<Matricula> matriculas = new HashSet<>();

    protected Alumno() {}

    public Alumno(String nombre, String email, Double notaMedia, LocalDate fechaAlta, Modalidad modalidad, Direccion direccion, boolean seleccionado) {
        this.nombre = nombre;
        this.email = email;
        this.notaMedia = notaMedia;
        this.fechaAlta = fechaAlta;
        this.modalidad = modalidad;
        this.direccion = direccion;
        this.seleccionado = seleccionado;
    }

    public Set<Matricula> getMatriculas() {
        return matriculas;
    }

    public void setMatriculas(Set<Matricula> matriculas) {
        this.matriculas = matriculas;
    }

    public Curso getCurso() {
        return curso;
    }

    public void setCurso(Curso curso) {
        this.curso = curso;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public Double getNotaMedia() {
        return notaMedia;
    }

    public void setNotaMedia(Double notaMedia) {
        this.notaMedia = notaMedia;
    }

    public LocalDate getFechaAlta() {
        return fechaAlta;
    }

    public void setFechaAlta(LocalDate fechaAlta) {
        this.fechaAlta = fechaAlta;
    }

    public Modalidad getModalidad() {
        return modalidad;
    }

    public void setModalidad(Modalidad modalidad) {
        this.modalidad = modalidad;
    }

    public Direccion getDireccion() {
        return direccion;
    }

    public void setDireccion(Direccion direccion) {
        this.direccion = direccion;
    }

    public boolean isSeleccionado() {
        return seleccionado;
    }

    public void setSeleccionado(boolean seleccionado) {
        this.seleccionado = seleccionado;
    }

    @Override
    public String toString() {
        return "Alumno{id=" + id
                + ", nombre='" + nombre + "'"
                + ", email='" + email + "'"
                + ", notaMedia=" + notaMedia
                + ", modalidad=" + modalidad + "}";
    }
}

