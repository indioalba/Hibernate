package org.example.ui;

import org.example.domain.model.Matricula;
import org.example.domain.model.Modalidad;
import org.example.service.InstitutoService;

import java.math.BigDecimal;
import java.util.Arrays;
import java.util.List;
import java.util.Objects;

public class ConsolaRunner {

    private final InstitutoService service;

    public ConsolaRunner(InstitutoService service) {
        this.service = Objects.requireNonNull(service);
    }

    public void ejecutar() {
        service.cargarDatosEjemplo();
        ejecutarCriteria();
        ejecutarEjercicios();
    }

    private void ejecutarCriteria() {
        System.out.println("\n=== SECCIÓN A.3: CRITERIA API ===");
        imprimirLista("A.3 - Aprobados presencial en Programación",
                service.buscarAlumnosAprobadosPresencial("Programación"));
        imprimirLista("A.3 - Aprobados presencial en Bases de Datos",
                service.buscarAlumnosAprobadosPresencial("Bases de Datos"));
        imprimirLista("A.3 - Filtros opcionales (nombre='a', notaMin=7.0, asignatura='Programación')",
                service.buscarAlumnosConFiltros("a", 7.0, "Programación"));
        imprimirLista("A.3 - Filtros opcionales (todos null)",
                service.buscarAlumnosConFiltros(null, null, null));
    }

    private void ejecutarEjercicios() {
        BigDecimal cinco = BigDecimal.valueOf(5);
        BigDecimal siete = BigDecimal.valueOf(7);

        System.out.println("\n=== NIVEL 1. CONSULTAS BÁSICAS ===");
        imprimirLista("1. Todos los alumnos", service.obtenerTodosAlumnos());
        imprimirLista("2. Todos los cursos", service.obtenerTodosCursos());
        imprimirLista("3. Todas las asignaturas", service.obtenerTodasAsignaturas());
        imprimirLista("4. Todas las matrículas", service.obtenerTodasMatriculas());
        imprimirFilas("5. Nombre y email de alumnos", service.obtenerNombreYEmailAlumnos());
        imprimirFilas("6. Nombre y nota media de alumnos", service.obtenerNombreYNotaMediaAlumnos());
        imprimirLista("7. Alumnos con nota media > 7", service.obtenerAlumnosConNotaMediaMayorA(7.0));
        imprimirLista("8. Alumnos en modalidad PRESENCIAL", service.obtenerAlumnosPorModalidad(Modalidad.PRESENCIAL));
        imprimirLista("9. Alumnos cuyo nombre empieza por C", service.obtenerAlumnosPorNombreLike("C%"));
        imprimirLista("10. Alumnos ordenados alfabéticamente", service.obtenerAlumnosOrdenadosPorNombre());

        System.out.println("\n=== NIVEL 2. CONDICIONES Y ORDENACIÓN ===");
        imprimirLista("11. Alumnos con nota media entre 6 y 8", service.obtenerAlumnosConNotaMediaEntre(6.0, 8.0));
        imprimirLista("12. Alumnos de DAM", service.obtenerAlumnosPorCurso("DAM"));
        imprimirLista("13. Alumnos de DAW en modalidad PRESENCIAL", service.obtenerAlumnosPorCursoYModalidad("DAW", Modalidad.PRESENCIAL));
        imprimirLista("14. Matrículas con nota > 7", service.obtenerMatriculasConNotaMayorA(siete));
        imprimirLista("15. Matrículas aprobadas (>= 5)", service.obtenerMatriculasConNotaMayorOIgualA(cinco));
        imprimirLista("16. Matrículas con nota < 7", service.obtenerMatriculasConNotaMenorA(siete));
        imprimirLista("17. Matrículas sin nota", service.obtenerMatriculasSinNota());
        imprimirLista("18. Matrículas evaluadas", service.obtenerMatriculasEvaluadas());
        imprimirLista("19. Matrículas ordenadas por nota DESC", service.obtenerMatriculasOrdenadasPorNotaDesc());
        imprimirLista("20. Asignaturas ordenadas por plazas libres DESC", service.obtenerAsignaturasOrdenadasPorPlazasLibresDesc());

        System.out.println("\n=== NIVEL 3. JOIN Y RELACIONES ===");
        imprimirFilas("21. Alumnos junto con su curso", service.obtenerAlumnosConNombreCurso());
        imprimirLista("22. Alumnos matriculados en Programación", service.obtenerAlumnosMatriculadosEn("Programación"));
        imprimirLista("23. Alumnos matriculados en Bases de Datos", service.obtenerAlumnosMatriculadosEn("Bases de Datos"));
        imprimirLista("24. Asignaturas de Ana López", service.obtenerAsignaturasDeAlumno("Ana López"));
        imprimirLista("25. Matrículas de Bruno Martín", service.obtenerMatriculasDeAlumno("Bruno Martín"));
        imprimirLista("26. Alumnos de DAM con alguna matrícula", service.obtenerAlumnosDeCursoConMatricula("DAM"));
        imprimirLista("27. Alumnos con alguna matrícula pendiente", service.obtenerAlumnosConMatriculaPendiente());
        imprimirLista("28. Asignaturas con alumnos matriculados", service.obtenerAsignaturasConMatriculas());
        imprimirLista("29. Asignaturas sin matrículas", service.obtenerAsignaturasSinMatriculas());
        imprimirFilas("30. Alumno, asignatura y nota de cada matrícula", service.obtenerResumenBasicoMatriculas());

        System.out.println("\n=== NIVEL 4. FUNCIONES DE AGREGACIÓN ===");
        imprimirValor("31. Total de alumnos", service.contarAlumnos());
        imprimirValor("32. Total de matrículas", service.contarMatriculas());
        imprimirValor("33. Matrículas con nota", service.contarMatriculasConNota());
        imprimirValor("34. Nota media de matrículas evaluadas", service.calcularNotaMediaMatriculasEvaluadas());
        imprimirValor("35. Nota más alta", service.obtenerNotaMaximaMatriculas());
        imprimirValor("36. Nota más baja", service.obtenerNotaMinimaMatriculas());
        imprimirValor("37. Suma de plazas libres", service.sumarPlazasLibres());
        imprimirValor("38. Matrículas de Ana López", service.contarMatriculasDeAlumno("Ana López"));
        imprimirValor("39. Nota media de matrículas de Carla Ruiz", service.calcularNotaMediaMatriculasDeAlumno("Carla Ruiz"));
        imprimirValor("40. Matrículas pendientes de evaluación", service.contarMatriculasPendientes());

        System.out.println("\n=== NIVEL 5. GROUP BY Y HAVING ===");
        imprimirFilas("41. Número de alumnos por curso", service.contarAlumnosPorCurso());
        imprimirFilas("42. Número de matrículas por asignatura", service.contarMatriculasPorAsignatura());
        imprimirFilas("43. Nota media por asignatura", service.calcularNotaMediaPorAsignatura());
        imprimirFilas("44. Nota media de matrículas por alumno", service.calcularNotaMediaMatriculasPorAlumno());
        imprimirFilas("45. Número de matrículas por alumno", service.contarMatriculasPorAlumno());
        imprimirFilas("46. Asignaturas con más de 2 matrículas", service.obtenerAsignaturasConMasDeNMatriculas(2L));
        imprimirFilas("47. Cursos con más de 1 alumno", service.obtenerCursosConMasDeNAlumnos(1L));
        imprimirFilas("48. Asignaturas con nota media > 7", service.obtenerAsignaturasConNotaMediaMayorA(7.0));
        imprimirFilas("49. Alumnos con nota media de matrículas > 7", service.obtenerAlumnosConNotaMediaMatriculasMayorA(7.0));
        imprimirFilas("50. Asignaturas con alguna matrícula pendiente", service.obtenerAsignaturasConMatriculasPendientes());

        System.out.println("\n=== NIVEL 6. SUBCONSULTAS Y CONSULTAS AVANZADAS ===");
        imprimirLista("51. Alumnos con alguna matrícula", service.obtenerAlumnosConAlgunaMatricula());
        imprimirLista("52. Alumnos sin matrículas", service.obtenerAlumnosSinMatriculas());
        imprimirLista("53. Asignaturas sin matrículas (NOT EXISTS)", service.obtenerAsignaturasSinMatriculasSubconsulta());
        imprimirLista("54. Matrículas con nota superior a la media", service.obtenerMatriculasSobreLaMedia());
        imprimirLista("55. Matrículas con la nota más alta", service.obtenerMatriculasConNotaMaxima());
        imprimirLista("56. Alumnos en Programación (subconsulta IN)", service.obtenerAlumnosMatriculadosEnSubconsultaIn("Programación"));
        imprimirLista("57. Alumnos con matrícula pendiente (EXISTS)", service.obtenerAlumnosConMatriculaPendienteExists());
        imprimirLista("58. Asignaturas con alguna matrícula aprobada", service.obtenerAsignaturasConAlgunaMatriculaAprobada(cinco));
        imprimirLista("59. Alumnos sin matrículas pendientes", service.obtenerAlumnosSinMatriculasPendientes());
        imprimirLista("60. Alumnos matriculados en asignaturas con plazas libres", service.obtenerAlumnosMatriculadosEnAsignaturaConPlazasLibres());

        System.out.println("\n=== NIVEL 7. CONSULTAS INTEGRADORAS ===");
        imprimirFilas("61. Alumno, curso, asignatura y nota de cada matrícula", service.obtenerDetalleCompletoMatriculas());
        imprimirFilas("62. Notas de alumnos de DAM por asignatura", service.obtenerNotasDeAlumnosPorCurso("DAM"));
        imprimirFilas("63. Nota media por asignatura (excluyendo pendientes)", service.calcularNotaMediaAsignaturasSoloEvaluadas());
        imprimirFilas("64. Asignaturas ordenadas por nota media DESC", service.obtenerAsignaturasOrdenadasPorNotaMediaDesc());
        imprimirLista("65. Alumno(s) con la nota más alta", service.obtenerAlumnosConNotaMaxima());
        imprimirLista("66. Alumnos con todas sus evaluadas aprobadas", service.obtenerAlumnosConTodasEvaluadasAprobadas(cinco));
        imprimirLista("67. Alumnos con al menos una pendiente", service.obtenerAlumnosConMatriculaPendienteExists());
        imprimirFilas("68. Clasificación de matrículas (CASE WHEN)", service.clasificarMatriculasPorNota());
        imprimirFilas("69. Clasificación de asignaturas por plazas (CASE WHEN)", service.clasificarAsignaturasPorPlazasLibres());
        imprimirFilas("70. Resumen por asignatura (matrículas, evaluadas, media)", service.obtenerResumenCompletoPorAsignatura());
    }

    private static void imprimirValor(String titulo, Object valor) {
        System.out.println("\n" + titulo + ": " + valor);
    }

    private static void imprimirLista(String titulo, List<?> elementos) {
        System.out.println("\n" + titulo + " (" + elementos.size() + "):");
        for (Object elemento : elementos) {
            System.out.println("  - " + formatear(elemento));
        }
    }

    private static void imprimirFilas(String titulo, List<Object[]> filas) {
        System.out.println("\n" + titulo + " (" + filas.size() + "):");
        for (Object[] fila : filas) {
            System.out.println("  - " + Arrays.toString(fila));
        }
    }

    private static String formatear(Object elemento) {
        if (elemento instanceof Matricula m) {
            return "Matricula{id=" + m.getId()
                    + ", alumno='" + m.getAlumno().getNombre() + "'"
                    + ", asignatura='" + m.getAsignatura().getNombre() + "'"
                    + ", nota=" + m.getNota() + "}";
        }
        return String.valueOf(elemento);
    }
}
