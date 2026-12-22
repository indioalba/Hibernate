package org.example;

import org.example.data.HibernateUtil;
import org.example.data.dao.AsignaturaDAO;
import org.example.data.dao.AsignaturaDAOImpl;
import org.example.data.dao.ConsultasDAO;
import org.example.data.dao.ConsultasDAOImpl;
import org.example.data.dao.CursoDAO;
import org.example.data.dao.CursoDAOImpl;
import org.example.data.dao.MatriculaDAO;
import org.example.data.dao.MatriculaDAOImpl;
import org.example.data.model.Alumno;
import org.example.data.model.Asignatura;
import org.example.data.model.Curso;
import org.example.data.model.Direccion;
import org.example.data.model.Matricula;
import org.example.data.model.Modalidad;
import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.Arrays;
import java.util.List;
import java.util.function.Function;

public class Main {

    public static void main(String[] args) {
        CursoDAO cursoDAO = new CursoDAOImpl();
        AsignaturaDAO asignaturaDAO = new AsignaturaDAOImpl();
        MatriculaDAO matriculaDAO = new MatriculaDAOImpl();
        ConsultasDAO consultasDAO = new ConsultasDAOImpl();

        try {
            cargarDatosEjemplo(cursoDAO, asignaturaDAO, matriculaDAO);
            ejecutarCriteria(consultasDAO);
            ejecutarEjercicios(consultasDAO);

        } finally {
            HibernateUtil.cerrar();
        }
    }

    private static void cargarDatosEjemplo(
            CursoDAO cursoDAO,
            AsignaturaDAO asignaturaDAO,
            MatriculaDAO matriculaDAO
    ) {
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

        Asignatura programacion = new Asignatura("Programación", 1);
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

    private static void ejecutarCriteria(ConsultasDAO dao) {
        System.out.println("\n=== SECCIÓN A.3: CRITERIA API ===");
        imprimirLista("A.3 - Aprobados presencial en Programación",
                dao.buscarAlumnosAprobadosPresencial("Programación"));
        imprimirLista("A.3 - Aprobados presencial en Bases de Datos",
                dao.buscarAlumnosAprobadosPresencial("Bases de Datos"));
        imprimirLista("A.3 - Filtros opcionales (nombre='a', notaMin=7.0, asignatura='Programación')",
                dao.buscarAlumnosConFiltros("a", 7.0, "Programación"));
        imprimirLista("A.3 - Filtros opcionales (todos null)",
                dao.buscarAlumnosConFiltros(null, null, null));
    }

    private static void ejecutarEjercicios(ConsultasDAO dao) {
        BigDecimal cinco = BigDecimal.valueOf(5);
        BigDecimal siete = BigDecimal.valueOf(7);

        System.out.println("\n=== NIVEL 1. CONSULTAS BÁSICAS ===");
        imprimirLista("1. Todos los alumnos", dao.obtenerTodosAlumnos());
        imprimirLista("2. Todos los cursos", dao.obtenerTodosCursos());
        imprimirLista("3. Todas las asignaturas", dao.obtenerTodasAsignaturas());
        imprimirLista("4. Todas las matrículas", dao.obtenerTodasMatriculas());
        imprimirFilas("5. Nombre y email de alumnos", dao.obtenerNombreYEmailAlumnos());
        imprimirFilas("6. Nombre y nota media de alumnos", dao.obtenerNombreYNotaMediaAlumnos());
        imprimirLista("7. Alumnos con nota media > 7", dao.obtenerAlumnosConNotaMediaMayorA(7.0));
        imprimirLista("8. Alumnos en modalidad PRESENCIAL", dao.obtenerAlumnosPorModalidad(Modalidad.PRESENCIAL));
        imprimirLista("9. Alumnos cuyo nombre empieza por C", dao.obtenerAlumnosPorNombreLike("C%"));
        imprimirLista("10. Alumnos ordenados alfabéticamente", dao.obtenerAlumnosOrdenadosPorNombre());

        System.out.println("\n=== NIVEL 2. CONDICIONES Y ORDENACIÓN ===");
        imprimirLista("11. Alumnos con nota media entre 6 y 8", dao.obtenerAlumnosConNotaMediaEntre(6.0, 8.0));
        imprimirLista("12. Alumnos de DAM", dao.obtenerAlumnosPorCurso("DAM"));
        imprimirLista("13. Alumnos de DAW en modalidad PRESENCIAL", dao.obtenerAlumnosPorCursoYModalidad("DAW", Modalidad.PRESENCIAL));
        imprimirLista("14. Matrículas con nota > 7", dao.obtenerMatriculasConNotaMayorA(siete));
        imprimirLista("15. Matrículas aprobadas (>= 5)", dao.obtenerMatriculasConNotaMayorOIgualA(cinco));
        imprimirLista("16. Matrículas con nota < 7", dao.obtenerMatriculasConNotaMenorA(siete));
        imprimirLista("17. Matrículas sin nota", dao.obtenerMatriculasSinNota());
        imprimirLista("18. Matrículas evaluadas", dao.obtenerMatriculasEvaluadas());
        imprimirLista("19. Matrículas ordenadas por nota DESC", dao.obtenerMatriculasOrdenadasPorNotaDesc());
        imprimirLista("20. Asignaturas ordenadas por plazas libres DESC", dao.obtenerAsignaturasOrdenadasPorPlazasLibresDesc());

        System.out.println("\n=== NIVEL 3. JOIN Y RELACIONES ===");
        imprimirFilas("21. Alumnos junto con su curso", dao.obtenerAlumnosConNombreCurso());
        imprimirLista("22. Alumnos matriculados en Programación", dao.obtenerAlumnosMatriculadosEn("Programación"));
        imprimirLista("23. Alumnos matriculados en Bases de Datos", dao.obtenerAlumnosMatriculadosEn("Bases de Datos"));
        imprimirLista("24. Asignaturas de Ana López", dao.obtenerAsignaturasDeAlumno("Ana López"));
        imprimirLista("25. Matrículas de Bruno Martín", dao.obtenerMatriculasDeAlumno("Bruno Martín"));
        imprimirLista("26. Alumnos de DAM con alguna matrícula", dao.obtenerAlumnosDeCursoConMatricula("DAM"));
        imprimirLista("27. Alumnos con alguna matrícula pendiente", dao.obtenerAlumnosConMatriculaPendiente());
        imprimirLista("28. Asignaturas con alumnos matriculados", dao.obtenerAsignaturasConMatriculas());
        imprimirLista("29. Asignaturas sin matrículas", dao.obtenerAsignaturasSinMatriculas());
        imprimirFilas("30. Alumno, asignatura y nota de cada matrícula", dao.obtenerResumenBasicoMatriculas());

        System.out.println("\n=== NIVEL 4. FUNCIONES DE AGREGACIÓN ===");
        imprimirValor("31. Total de alumnos", dao.contarAlumnos());
        imprimirValor("32. Total de matrículas", dao.contarMatriculas());
        imprimirValor("33. Matrículas con nota", dao.contarMatriculasConNota());
        imprimirValor("34. Nota media de matrículas evaluadas", dao.calcularNotaMediaMatriculasEvaluadas());
        imprimirValor("35. Nota más alta", dao.obtenerNotaMaximaMatriculas());
        imprimirValor("36. Nota más baja", dao.obtenerNotaMinimaMatriculas());
        imprimirValor("37. Suma de plazas libres", dao.sumarPlazasLibres());
        imprimirValor("38. Matrículas de Ana López", dao.contarMatriculasDeAlumno("Ana López"));
        imprimirValor("39. Nota media de matrículas de Carla Ruiz", dao.calcularNotaMediaMatriculasDeAlumno("Carla Ruiz"));
        imprimirValor("40. Matrículas pendientes de evaluación", dao.contarMatriculasPendientes());

        System.out.println("\n=== NIVEL 5. GROUP BY Y HAVING ===");
        imprimirFilas("41. Número de alumnos por curso", dao.contarAlumnosPorCurso());
        imprimirFilas("42. Número de matrículas por asignatura", dao.contarMatriculasPorAsignatura());
        imprimirFilas("43. Nota media por asignatura", dao.calcularNotaMediaPorAsignatura());
        imprimirFilas("44. Nota media de matrículas por alumno", dao.calcularNotaMediaMatriculasPorAlumno());
        imprimirFilas("45. Número de matrículas por alumno", dao.contarMatriculasPorAlumno());
        imprimirFilas("46. Asignaturas con más de 2 matrículas", dao.obtenerAsignaturasConMasDeNMatriculas(2L));
        imprimirFilas("47. Cursos con más de 1 alumno", dao.obtenerCursosConMasDeNAlumnos(1L));
        imprimirFilas("48. Asignaturas con nota media > 7", dao.obtenerAsignaturasConNotaMediaMayorA(7.0));
        imprimirFilas("49. Alumnos con nota media de matrículas > 7", dao.obtenerAlumnosConNotaMediaMatriculasMayorA(7.0));
        imprimirFilas("50. Asignaturas con alguna matrícula pendiente", dao.obtenerAsignaturasConMatriculasPendientes());

        System.out.println("\n=== NIVEL 6. SUBCONSULTAS Y CONSULTAS AVANZADAS ===");
        imprimirLista("51. Alumnos con alguna matrícula", dao.obtenerAlumnosConAlgunaMatricula());
        imprimirLista("52. Alumnos sin matrículas", dao.obtenerAlumnosSinMatriculas());
        imprimirLista("53. Asignaturas sin matrículas (NOT EXISTS)", dao.obtenerAsignaturasSinMatriculasSubconsulta());
        imprimirLista("54. Matrículas con nota superior a la media", dao.obtenerMatriculasSobreLaMedia());
        imprimirLista("55. Matrículas con la nota más alta", dao.obtenerMatriculasConNotaMaxima());
        imprimirLista("56. Alumnos en Programación (subconsulta IN)", dao.obtenerAlumnosMatriculadosEnSubconsultaIn("Programación"));
        imprimirLista("57. Alumnos con matrícula pendiente (EXISTS)", dao.obtenerAlumnosConMatriculaPendienteExists());
        imprimirLista("58. Asignaturas con alguna matrícula aprobada", dao.obtenerAsignaturasConAlgunaMatriculaAprobada(cinco));
        imprimirLista("59. Alumnos sin matrículas pendientes", dao.obtenerAlumnosSinMatriculasPendientes());
        imprimirLista("60. Alumnos matriculados en asignaturas con plazas libres", dao.obtenerAlumnosMatriculadosEnAsignaturaConPlazasLibres());

        System.out.println("\n=== NIVEL 7. CONSULTAS INTEGRADORAS ===");
        imprimirFilas("61. Alumno, curso, asignatura y nota de cada matrícula", dao.obtenerDetalleCompletoMatriculas());
        imprimirFilas("62. Notas de alumnos de DAM por asignatura", dao.obtenerNotasDeAlumnosPorCurso("DAM"));
        imprimirFilas("63. Nota media por asignatura (excluyendo pendientes)", dao.calcularNotaMediaAsignaturasSoloEvaluadas());
        imprimirFilas("64. Asignaturas ordenadas por nota media DESC", dao.obtenerAsignaturasOrdenadasPorNotaMediaDesc());
        imprimirLista("65. Alumno(s) con la nota más alta", dao.obtenerAlumnosConNotaMaxima());
        imprimirLista("66. Alumnos con todas sus evaluadas aprobadas", dao.obtenerAlumnosConTodasEvaluadasAprobadas(cinco));
        imprimirLista("67. Alumnos con al menos una pendiente", dao.obtenerAlumnosConMatriculaPendienteExists());
        imprimirFilas("68. Clasificación de matrículas (CASE WHEN)", dao.clasificarMatriculasPorNota());
        imprimirFilas("69. Clasificación de asignaturas por plazas (CASE WHEN)", dao.clasificarAsignaturasPorPlazasLibres());
        imprimirFilas("70. Resumen por asignatura (matrículas, evaluadas, media)", dao.obtenerResumenCompletoPorAsignatura());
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
