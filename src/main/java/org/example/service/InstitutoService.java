package org.example.service;

import org.example.domain.model.Alumno;
import org.example.domain.model.Asignatura;
import org.example.domain.model.Curso;
import org.example.domain.model.Matricula;
import org.example.domain.model.Modalidad;

import java.math.BigDecimal;
import java.util.List;

public interface InstitutoService {

    void cargarDatosEjemplo();
    void matricular(Long alumnoId, List<Long> asignaturaIds);

    List<Alumno> buscarAlumnosAprobadosPresencial(String nombreAsignatura);
    List<Alumno> buscarAlumnosConFiltros(String nombreFiltro, Double notaMinima, String nombreAsignatura);

    List<Alumno> obtenerTodosAlumnos();
    List<Curso> obtenerTodosCursos();
    List<Asignatura> obtenerTodasAsignaturas();
    List<Matricula> obtenerTodasMatriculas();
    List<Object[]> obtenerNombreYEmailAlumnos();
    List<Object[]> obtenerNombreYNotaMediaAlumnos();
    List<Alumno> obtenerAlumnosConNotaMediaMayorA(double nota);
    List<Alumno> obtenerAlumnosPorModalidad(Modalidad modalidad);
    List<Alumno> obtenerAlumnosPorNombreLike(String patron);
    List<Alumno> obtenerAlumnosOrdenadosPorNombre();

    List<Alumno> obtenerAlumnosConNotaMediaEntre(double min, double max);
    List<Alumno> obtenerAlumnosPorCurso(String nombreCurso);
    List<Alumno> obtenerAlumnosPorCursoYModalidad(String nombreCurso, Modalidad modalidad);
    List<Matricula> obtenerMatriculasConNotaMayorA(BigDecimal nota);
    List<Matricula> obtenerMatriculasConNotaMayorOIgualA(BigDecimal nota);
    List<Matricula> obtenerMatriculasConNotaMenorA(BigDecimal nota);
    List<Matricula> obtenerMatriculasSinNota();
    List<Matricula> obtenerMatriculasEvaluadas();
    List<Matricula> obtenerMatriculasOrdenadasPorNotaDesc();
    List<Asignatura> obtenerAsignaturasOrdenadasPorPlazasLibresDesc();

    List<Object[]> obtenerAlumnosConNombreCurso();
    List<Alumno> obtenerAlumnosMatriculadosEn(String nombreAsignatura);
    List<Asignatura> obtenerAsignaturasDeAlumno(String nombreAlumno);
    List<Matricula> obtenerMatriculasDeAlumno(String nombreAlumno);
    List<Alumno> obtenerAlumnosDeCursoConMatricula(String nombreCurso);
    List<Alumno> obtenerAlumnosConMatriculaPendiente();
    List<Asignatura> obtenerAsignaturasConMatriculas();
    List<Asignatura> obtenerAsignaturasSinMatriculas();
    List<Object[]> obtenerResumenBasicoMatriculas();

    Long contarAlumnos();
    Long contarMatriculas();
    Long contarMatriculasConNota();
    Double calcularNotaMediaMatriculasEvaluadas();
    BigDecimal obtenerNotaMaximaMatriculas();
    BigDecimal obtenerNotaMinimaMatriculas();
    Long sumarPlazasLibres();
    Long contarMatriculasDeAlumno(String nombreAlumno);
    Double calcularNotaMediaMatriculasDeAlumno(String nombreAlumno);
    Long contarMatriculasPendientes();

    List<Object[]> contarAlumnosPorCurso();
    List<Object[]> contarMatriculasPorAsignatura();
    List<Object[]> calcularNotaMediaPorAsignatura();
    List<Object[]> calcularNotaMediaMatriculasPorAlumno();
    List<Object[]> contarMatriculasPorAlumno();
    List<Object[]> obtenerAsignaturasConMasDeNMatriculas(long minMatriculas);
    List<Object[]> obtenerCursosConMasDeNAlumnos(long minAlumnos);
    List<Object[]> obtenerAsignaturasConNotaMediaMayorA(double nota);
    List<Object[]> obtenerAlumnosConNotaMediaMatriculasMayorA(double nota);
    List<Object[]> obtenerAsignaturasConMatriculasPendientes();

    List<Alumno> obtenerAlumnosConAlgunaMatricula();
    List<Alumno> obtenerAlumnosSinMatriculas();
    List<Asignatura> obtenerAsignaturasSinMatriculasSubconsulta();
    List<Matricula> obtenerMatriculasSobreLaMedia();
    List<Matricula> obtenerMatriculasConNotaMaxima();
    List<Alumno> obtenerAlumnosMatriculadosEnSubconsultaIn(String nombreAsignatura);
    List<Alumno> obtenerAlumnosConMatriculaPendienteExists();
    List<Asignatura> obtenerAsignaturasConAlgunaMatriculaAprobada(BigDecimal notaAprobado);
    List<Alumno> obtenerAlumnosSinMatriculasPendientes();
    List<Alumno> obtenerAlumnosMatriculadosEnAsignaturaConPlazasLibres();

    List<Object[]> obtenerDetalleCompletoMatriculas();
    List<Object[]> obtenerNotasDeAlumnosPorCurso(String nombreCurso);
    List<Object[]> calcularNotaMediaAsignaturasSoloEvaluadas();
    List<Object[]> obtenerAsignaturasOrdenadasPorNotaMediaDesc();
    List<Alumno> obtenerAlumnosConNotaMaxima();
    List<Alumno> obtenerAlumnosConTodasEvaluadasAprobadas(BigDecimal notaAprobado);
    List<Object[]> clasificarMatriculasPorNota();
    List<Object[]> clasificarAsignaturasPorPlazasLibres();
    List<Object[]> obtenerResumenCompletoPorAsignatura();
}
