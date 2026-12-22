package org.example.service;

import org.example.data.dao.AsignaturaDAO;
import org.example.data.dao.ConsultasDAO;
import org.example.data.dao.CursoDAO;
import org.example.data.dao.MatriculaDAO;
import org.example.domain.model.Alumno;
import org.example.domain.model.Asignatura;
import org.example.domain.model.Curso;
import org.example.domain.model.Direccion;
import org.example.domain.model.Matricula;
import org.example.domain.model.Modalidad;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;
import java.util.Objects;

public class InstitutoServiceImpl implements InstitutoService {

    private final CursoDAO cursoDAO;
    private final AsignaturaDAO asignaturaDAO;
    private final MatriculaDAO matriculaDAO;
    private final ConsultasDAO consultasDAO;

    public InstitutoServiceImpl(
            CursoDAO cursoDAO,
            AsignaturaDAO asignaturaDAO,
            MatriculaDAO matriculaDAO,
            ConsultasDAO consultasDAO
    ) {
        this.cursoDAO = Objects.requireNonNull(cursoDAO);
        this.asignaturaDAO = Objects.requireNonNull(asignaturaDAO);
        this.matriculaDAO = Objects.requireNonNull(matriculaDAO);
        this.consultasDAO = Objects.requireNonNull(consultasDAO);
    }

    @Override
    public void cargarDatosEjemplo() {
        Direccion dirEjemplo = new Direccion("C/ Islas Filipinas", "Madrid", "28028");
        LocalDate hoy = LocalDate.now();

        Curso dam = new Curso("DAM");
        Curso daw = new Curso("DAW");
        Curso asir = new Curso("ASIR");

        Alumno ana = new Alumno("Ana López", "ana@instituto.es", 8.50, hoy, Modalidad.PRESENCIAL, dirEjemplo, false);
        Alumno bruno = new Alumno("Bruno Martín", "bruno@instituto.es", 6.50, hoy, Modalidad.PRESENCIAL, dirEjemplo, false);
        Alumno carla = new Alumno("Carla Ruiz", "carla@instituto.es", 9.00, hoy, Modalidad.DISTANCIA, dirEjemplo, false);
        Alumno diego = new Alumno("Diego Pérez", "diego@instituto.es", 5.50, hoy, Modalidad.PRESENCIAL, dirEjemplo, false);
        Alumno elena = new Alumno("Elena García", "elena@instituto.es", 7.50, hoy, Modalidad.DISTANCIA, dirEjemplo, false);
        Alumno fatima = new Alumno("Fatima Torres", "fatima@instituto.es", 6.00, hoy, Modalidad.PRESENCIAL, dirEjemplo, false);

        dam.addAlumno(ana);
        dam.addAlumno(bruno);
        dam.addAlumno(carla);
        daw.addAlumno(diego);
        daw.addAlumno(elena);
        asir.addAlumno(fatima);

        cursoDAO.guardar(dam);
        cursoDAO.guardar(daw);
        cursoDAO.guardar(asir);

        Asignatura programacion = new Asignatura("Programación", 0);
        Asignatura basesDeDatos = new Asignatura("Bases de Datos", 1);
        Asignatura sistemas = new Asignatura("Sistemas", 3);
        Asignatura lenguajesDeMarcas = new Asignatura("Lenguajes de Marcas", 2);

        asignaturaDAO.guardar(programacion);
        asignaturaDAO.guardar(basesDeDatos);
        asignaturaDAO.guardar(sistemas);
        asignaturaDAO.guardar(lenguajesDeMarcas);

        matriculaDAO.guardar(new Matricula(ana, programacion, new BigDecimal("8.50")));
        matriculaDAO.guardar(new Matricula(ana, basesDeDatos, new BigDecimal("7.00")));
        matriculaDAO.guardar(new Matricula(bruno, programacion, new BigDecimal("6.50")));
        matriculaDAO.guardar(new Matricula(bruno, sistemas, null));
        matriculaDAO.guardar(new Matricula(carla, programacion, new BigDecimal("9.00")));
        matriculaDAO.guardar(new Matricula(carla, basesDeDatos, new BigDecimal("8.00")));
        matriculaDAO.guardar(new Matricula(diego, basesDeDatos, null));
        matriculaDAO.guardar(new Matricula(diego, lenguajesDeMarcas, new BigDecimal("5.50")));
        matriculaDAO.guardar(new Matricula(elena, sistemas, new BigDecimal("7.50")));
        matriculaDAO.guardar(new Matricula(fatima, lenguajesDeMarcas, null));
    }

    @Override
    public void matricular(Long alumnoId, List<Long> asignaturaIds) {
        Objects.requireNonNull(alumnoId, "El alumno es obligatorio");
        if (asignaturaIds == null || asignaturaIds.isEmpty()) {
            throw new IllegalArgumentException("Debe indicar al menos una asignatura");
        }
        matriculaDAO.matricular(alumnoId, asignaturaIds);
    }

    @Override public List<Alumno> buscarAlumnosAprobadosPresencial(String nombreAsignatura) { return consultasDAO.buscarAlumnosAprobadosPresencial(nombreAsignatura); }
    @Override public List<Alumno> buscarAlumnosConFiltros(String nombreFiltro, Double notaMinima, String nombreAsignatura) { return consultasDAO.buscarAlumnosConFiltros(nombreFiltro, notaMinima, nombreAsignatura); }
    @Override public List<Alumno> obtenerTodosAlumnos() { return consultasDAO.obtenerTodosAlumnos(); }
    @Override public List<Curso> obtenerTodosCursos() { return consultasDAO.obtenerTodosCursos(); }
    @Override public List<Asignatura> obtenerTodasAsignaturas() { return consultasDAO.obtenerTodasAsignaturas(); }
    @Override public List<Matricula> obtenerTodasMatriculas() { return consultasDAO.obtenerTodasMatriculas(); }
    @Override public List<Object[]> obtenerNombreYEmailAlumnos() { return consultasDAO.obtenerNombreYEmailAlumnos(); }
    @Override public List<Object[]> obtenerNombreYNotaMediaAlumnos() { return consultasDAO.obtenerNombreYNotaMediaAlumnos(); }
    @Override public List<Alumno> obtenerAlumnosConNotaMediaMayorA(double nota) { return consultasDAO.obtenerAlumnosConNotaMediaMayorA(nota); }
    @Override public List<Alumno> obtenerAlumnosPorModalidad(Modalidad modalidad) { return consultasDAO.obtenerAlumnosPorModalidad(modalidad); }
    @Override public List<Alumno> obtenerAlumnosPorNombreLike(String patron) { return consultasDAO.obtenerAlumnosPorNombreLike(patron); }
    @Override public List<Alumno> obtenerAlumnosOrdenadosPorNombre() { return consultasDAO.obtenerAlumnosOrdenadosPorNombre(); }
    @Override public List<Alumno> obtenerAlumnosConNotaMediaEntre(double min, double max) { return consultasDAO.obtenerAlumnosConNotaMediaEntre(min, max); }
    @Override public List<Alumno> obtenerAlumnosPorCurso(String nombreCurso) { return consultasDAO.obtenerAlumnosPorCurso(nombreCurso); }
    @Override public List<Alumno> obtenerAlumnosPorCursoYModalidad(String nombreCurso, Modalidad modalidad) { return consultasDAO.obtenerAlumnosPorCursoYModalidad(nombreCurso, modalidad); }
    @Override public List<Matricula> obtenerMatriculasConNotaMayorA(BigDecimal nota) { return consultasDAO.obtenerMatriculasConNotaMayorA(nota); }
    @Override public List<Matricula> obtenerMatriculasConNotaMayorOIgualA(BigDecimal nota) { return consultasDAO.obtenerMatriculasConNotaMayorOIgualA(nota); }
    @Override public List<Matricula> obtenerMatriculasConNotaMenorA(BigDecimal nota) { return consultasDAO.obtenerMatriculasConNotaMenorA(nota); }
    @Override public List<Matricula> obtenerMatriculasSinNota() { return consultasDAO.obtenerMatriculasSinNota(); }
    @Override public List<Matricula> obtenerMatriculasEvaluadas() { return consultasDAO.obtenerMatriculasEvaluadas(); }
    @Override public List<Matricula> obtenerMatriculasOrdenadasPorNotaDesc() { return consultasDAO.obtenerMatriculasOrdenadasPorNotaDesc(); }
    @Override public List<Asignatura> obtenerAsignaturasOrdenadasPorPlazasLibresDesc() { return consultasDAO.obtenerAsignaturasOrdenadasPorPlazasLibresDesc(); }
    @Override public List<Object[]> obtenerAlumnosConNombreCurso() { return consultasDAO.obtenerAlumnosConNombreCurso(); }
    @Override public List<Alumno> obtenerAlumnosMatriculadosEn(String nombreAsignatura) { return consultasDAO.obtenerAlumnosMatriculadosEn(nombreAsignatura); }
    @Override public List<Asignatura> obtenerAsignaturasDeAlumno(String nombreAlumno) { return consultasDAO.obtenerAsignaturasDeAlumno(nombreAlumno); }
    @Override public List<Matricula> obtenerMatriculasDeAlumno(String nombreAlumno) { return consultasDAO.obtenerMatriculasDeAlumno(nombreAlumno); }
    @Override public List<Alumno> obtenerAlumnosDeCursoConMatricula(String nombreCurso) { return consultasDAO.obtenerAlumnosDeCursoConMatricula(nombreCurso); }
    @Override public List<Alumno> obtenerAlumnosConMatriculaPendiente() { return consultasDAO.obtenerAlumnosConMatriculaPendiente(); }
    @Override public List<Asignatura> obtenerAsignaturasConMatriculas() { return consultasDAO.obtenerAsignaturasConMatriculas(); }
    @Override public List<Asignatura> obtenerAsignaturasSinMatriculas() { return consultasDAO.obtenerAsignaturasSinMatriculas(); }
    @Override public List<Object[]> obtenerResumenBasicoMatriculas() { return consultasDAO.obtenerResumenBasicoMatriculas(); }
    @Override public Long contarAlumnos() { return consultasDAO.contarAlumnos(); }
    @Override public Long contarMatriculas() { return consultasDAO.contarMatriculas(); }
    @Override public Long contarMatriculasConNota() { return consultasDAO.contarMatriculasConNota(); }
    @Override public Double calcularNotaMediaMatriculasEvaluadas() { return consultasDAO.calcularNotaMediaMatriculasEvaluadas(); }
    @Override public BigDecimal obtenerNotaMaximaMatriculas() { return consultasDAO.obtenerNotaMaximaMatriculas(); }
    @Override public BigDecimal obtenerNotaMinimaMatriculas() { return consultasDAO.obtenerNotaMinimaMatriculas(); }
    @Override public Long sumarPlazasLibres() { return consultasDAO.sumarPlazasLibres(); }
    @Override public Long contarMatriculasDeAlumno(String nombreAlumno) { return consultasDAO.contarMatriculasDeAlumno(nombreAlumno); }
    @Override public Double calcularNotaMediaMatriculasDeAlumno(String nombreAlumno) { return consultasDAO.calcularNotaMediaMatriculasDeAlumno(nombreAlumno); }
    @Override public Long contarMatriculasPendientes() { return consultasDAO.contarMatriculasPendientes(); }
    @Override public List<Object[]> contarAlumnosPorCurso() { return consultasDAO.contarAlumnosPorCurso(); }
    @Override public List<Object[]> contarMatriculasPorAsignatura() { return consultasDAO.contarMatriculasPorAsignatura(); }
    @Override public List<Object[]> calcularNotaMediaPorAsignatura() { return consultasDAO.calcularNotaMediaPorAsignatura(); }
    @Override public List<Object[]> calcularNotaMediaMatriculasPorAlumno() { return consultasDAO.calcularNotaMediaMatriculasPorAlumno(); }
    @Override public List<Object[]> contarMatriculasPorAlumno() { return consultasDAO.contarMatriculasPorAlumno(); }
    @Override public List<Object[]> obtenerAsignaturasConMasDeNMatriculas(long minMatriculas) { return consultasDAO.obtenerAsignaturasConMasDeNMatriculas(minMatriculas); }
    @Override public List<Object[]> obtenerCursosConMasDeNAlumnos(long minAlumnos) { return consultasDAO.obtenerCursosConMasDeNAlumnos(minAlumnos); }
    @Override public List<Object[]> obtenerAsignaturasConNotaMediaMayorA(double nota) { return consultasDAO.obtenerAsignaturasConNotaMediaMayorA(nota); }
    @Override public List<Object[]> obtenerAlumnosConNotaMediaMatriculasMayorA(double nota) { return consultasDAO.obtenerAlumnosConNotaMediaMatriculasMayorA(nota); }
    @Override public List<Object[]> obtenerAsignaturasConMatriculasPendientes() { return consultasDAO.obtenerAsignaturasConMatriculasPendientes(); }
    @Override public List<Alumno> obtenerAlumnosConAlgunaMatricula() { return consultasDAO.obtenerAlumnosConAlgunaMatricula(); }
    @Override public List<Alumno> obtenerAlumnosSinMatriculas() { return consultasDAO.obtenerAlumnosSinMatriculas(); }
    @Override public List<Asignatura> obtenerAsignaturasSinMatriculasSubconsulta() { return consultasDAO.obtenerAsignaturasSinMatriculasSubconsulta(); }
    @Override public List<Matricula> obtenerMatriculasSobreLaMedia() { return consultasDAO.obtenerMatriculasSobreLaMedia(); }
    @Override public List<Matricula> obtenerMatriculasConNotaMaxima() { return consultasDAO.obtenerMatriculasConNotaMaxima(); }
    @Override public List<Alumno> obtenerAlumnosMatriculadosEnSubconsultaIn(String nombreAsignatura) { return consultasDAO.obtenerAlumnosMatriculadosEnSubconsultaIn(nombreAsignatura); }
    @Override public List<Alumno> obtenerAlumnosConMatriculaPendienteExists() { return consultasDAO.obtenerAlumnosConMatriculaPendienteExists(); }
    @Override public List<Asignatura> obtenerAsignaturasConAlgunaMatriculaAprobada(BigDecimal notaAprobado) { return consultasDAO.obtenerAsignaturasConAlgunaMatriculaAprobada(notaAprobado); }
    @Override public List<Alumno> obtenerAlumnosSinMatriculasPendientes() { return consultasDAO.obtenerAlumnosSinMatriculasPendientes(); }
    @Override public List<Alumno> obtenerAlumnosMatriculadosEnAsignaturaConPlazasLibres() { return consultasDAO.obtenerAlumnosMatriculadosEnAsignaturaConPlazasLibres(); }
    @Override public List<Object[]> obtenerDetalleCompletoMatriculas() { return consultasDAO.obtenerDetalleCompletoMatriculas(); }
    @Override public List<Object[]> obtenerNotasDeAlumnosPorCurso(String nombreCurso) { return consultasDAO.obtenerNotasDeAlumnosPorCurso(nombreCurso); }
    @Override public List<Object[]> calcularNotaMediaAsignaturasSoloEvaluadas() { return consultasDAO.calcularNotaMediaAsignaturasSoloEvaluadas(); }
    @Override public List<Object[]> obtenerAsignaturasOrdenadasPorNotaMediaDesc() { return consultasDAO.obtenerAsignaturasOrdenadasPorNotaMediaDesc(); }
    @Override public List<Alumno> obtenerAlumnosConNotaMaxima() { return consultasDAO.obtenerAlumnosConNotaMaxima(); }
    @Override public List<Alumno> obtenerAlumnosConTodasEvaluadasAprobadas(BigDecimal notaAprobado) { return consultasDAO.obtenerAlumnosConTodasEvaluadasAprobadas(notaAprobado); }
    @Override public List<Object[]> clasificarMatriculasPorNota() { return consultasDAO.clasificarMatriculasPorNota(); }
    @Override public List<Object[]> clasificarAsignaturasPorPlazasLibres() { return consultasDAO.clasificarAsignaturasPorPlazasLibres(); }
    @Override public List<Object[]> obtenerResumenCompletoPorAsignatura() { return consultasDAO.obtenerResumenCompletoPorAsignatura(); }
}
