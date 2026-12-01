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




/*
    // En Alumno (lado inverso):
    @ManyToMany(mappedBy = "alumnos")
    private Set<Asignatura> asignaturas = new HashSet<>();
*/
    protected Alumno() {}

    public Curso getCurso() {
        return curso;
    }

    public void setCurso(Curso curso) {
        this.curso = curso;
    }

    public Alumno(String nombre, String email, Double notaMedia, LocalDate fechaAlta, Modalidad modalidad, Direccion direccion, boolean seleccionado) {
        this.nombre = nombre;
        this.email = email;
        this.notaMedia = notaMedia;
        this.fechaAlta = fechaAlta;
        this.modalidad = modalidad;
        this.direccion = direccion;
        this.seleccionado = seleccionado;
    }
}

