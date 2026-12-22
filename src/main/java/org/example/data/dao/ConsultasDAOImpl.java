package org.example.data.dao;

import jakarta.persistence.criteria.CriteriaBuilder;
import jakarta.persistence.criteria.CriteriaQuery;
import jakarta.persistence.criteria.Join;
import jakarta.persistence.criteria.JoinType;
import jakarta.persistence.criteria.Predicate;
import jakarta.persistence.criteria.Root;
import org.example.data.HibernateUtil;
import org.example.data.model.Alumno;
import org.example.data.model.Asignatura;
import org.example.data.model.Curso;
import org.example.data.model.Matricula;
import org.example.data.model.Modalidad;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;

public class ConsultasDAOImpl implements ConsultasDAO {

    private static final String FETCH_MATRICULA =
            "FROM Matricula m JOIN FETCH m.alumno a JOIN FETCH m.asignatura asi ";

    private <T> List<T> listar(String hql, Class<T> tipo) {
        return listar(hql, tipo, Map.of());
    }

    private <T> List<T> listar(String hql, Class<T> tipo, Map<String, Object> params) {
        return HibernateUtil.enSesion(s -> {
            var query = s.createSelectionQuery(hql, tipo);
            params.forEach(query::setParameter);
            return query.getResultList();
        });
    }

    private <T> T unico(String hql, Class<T> tipo) {
        return unico(hql, tipo, Map.of());
    }

    private <T> T unico(String hql, Class<T> tipo, Map<String, Object> params) {
        return HibernateUtil.enSesion(s -> {
            var query = s.createSelectionQuery(hql, tipo);
            params.forEach(query::setParameter);
            return query.getSingleResult();
        });
    }

    // -------------------------------------------------------------------------
    // Sección A.3 - Criteria API
    // -------------------------------------------------------------------------

    @Override
    public List<Alumno> buscarAlumnosAprobadosPresencial(String nombreAsignatura) {
        return HibernateUtil.enSesion(em -> {
            CriteriaBuilder cb = em.getCriteriaBuilder();
            CriteriaQuery<Alumno> cq = cb.createQuery(Alumno.class);
            Root<Alumno> alumno = cq.from(Alumno.class);
            Join<Alumno, Matricula> matricula = alumno.join("matriculas", JoinType.INNER);
            Join<Matricula, Asignatura> asignatura = matricula.join("asignatura", JoinType.INNER);

            Predicate notaAprobada = cb.ge(alumno.get("notaMedia"), 5.0);
            Predicate modalidadPresencial = cb.equal(alumno.get("modalidad"), Modalidad.PRESENCIAL);
            Predicate esAsignatura = cb.equal(asignatura.get("nombre"), nombreAsignatura);

            cq.select(alumno).distinct(true).where(cb.and(notaAprobada, modalidadPresencial, esAsignatura));
            return em.createQuery(cq).getResultList();
        });
    }

    @Override
    public List<Alumno> buscarAlumnosConFiltros(String nombreFiltro, Double notaMinima, String nombreAsignatura) {
        return HibernateUtil.enSesion(em -> {
            CriteriaBuilder cb = em.getCriteriaBuilder();
            CriteriaQuery<Alumno> cq = cb.createQuery(Alumno.class);
            Root<Alumno> alumno = cq.from(Alumno.class);

            List<Predicate> predicados = new ArrayList<>();

            if (nombreFiltro != null && !nombreFiltro.isBlank()) {
                predicados.add(cb.like(alumno.get("nombre"), "%" + nombreFiltro + "%"));
            }
            if (notaMinima != null) {
                predicados.add(cb.greaterThanOrEqualTo(alumno.get("notaMedia"), notaMinima));
            }
            if (nombreAsignatura != null && !nombreAsignatura.isBlank()) {
                Join<Alumno, Matricula> matricula = alumno.join("matriculas", JoinType.INNER);
                Join<Matricula, Asignatura> asignatura = matricula.join("asignatura", JoinType.INNER);
                predicados.add(cb.equal(asignatura.get("nombre"), nombreAsignatura));
            }

            cq.select(alumno).distinct(true).where(predicados.toArray(new Predicate[0]));
            return em.createQuery(cq).getResultList();
        });
    }

    // -------------------------------------------------------------------------
    // Nivel 1 - Consultas básicas (1-10)
    // -------------------------------------------------------------------------

    @Override
    public List<Alumno> obtenerTodosAlumnos() {
        return listar("SELECT a FROM Alumno a", Alumno.class);
    }

    @Override
    public List<Curso> obtenerTodosCursos() {
        return listar("SELECT c FROM Curso c", Curso.class);
    }

    @Override
    public List<Asignatura> obtenerTodasAsignaturas() {
        return listar("SELECT asi FROM Asignatura asi", Asignatura.class);
    }

    @Override
    public List<Matricula> obtenerTodasMatriculas() {
        return listar("SELECT m " + FETCH_MATRICULA, Matricula.class);
    }

    @Override
    public List<Object[]> obtenerNombreYEmailAlumnos() {
        return listar("SELECT a.nombre, a.email FROM Alumno a", Object[].class);
    }

    @Override
    public List<Object[]> obtenerNombreYNotaMediaAlumnos() {
        return listar("SELECT a.nombre, a.notaMedia FROM Alumno a", Object[].class);
    }

    @Override
    public List<Alumno> obtenerAlumnosConNotaMediaMayorA(double nota) {
        return listar("SELECT a FROM Alumno a WHERE a.notaMedia > :nota", Alumno.class, Map.of("nota", nota));
    }

    @Override
    public List<Alumno> obtenerAlumnosPorModalidad(Modalidad modalidad) {
        return listar("SELECT a FROM Alumno a WHERE a.modalidad = :modalidad", Alumno.class, Map.of("modalidad", modalidad));
    }

    @Override
    public List<Alumno> obtenerAlumnosPorNombreLike(String patron) {
        return listar("SELECT a FROM Alumno a WHERE a.nombre LIKE :patron", Alumno.class, Map.of("patron", patron));
    }

    @Override
    public List<Alumno> obtenerAlumnosOrdenadosPorNombre() {
        return listar("SELECT a FROM Alumno a ORDER BY a.nombre ASC", Alumno.class);
    }

    // -------------------------------------------------------------------------
    // Nivel 2 - Condiciones y ordenación (11-20)
    // -------------------------------------------------------------------------

    @Override
    public List<Alumno> obtenerAlumnosConNotaMediaEntre(double min, double max) {
        return listar(
                "SELECT a FROM Alumno a WHERE a.notaMedia BETWEEN :min AND :max",
                Alumno.class,
                Map.of("min", min, "max", max)
        );
    }

    @Override
    public List<Alumno> obtenerAlumnosPorCurso(String nombreCurso) {
        return listar(
                "SELECT a FROM Alumno a JOIN a.curso c WHERE c.nombre = :curso",
                Alumno.class,
                Map.of("curso", nombreCurso)
        );
    }

    @Override
    public List<Alumno> obtenerAlumnosPorCursoYModalidad(String nombreCurso, Modalidad modalidad) {
        return listar(
                "SELECT a FROM Alumno a JOIN a.curso c WHERE c.nombre = :curso AND a.modalidad = :modalidad",
                Alumno.class,
                Map.of("curso", nombreCurso, "modalidad", modalidad)
        );
    }

    @Override
    public List<Matricula> obtenerMatriculasConNotaMayorA(BigDecimal nota) {
        return listar(
                "SELECT m " + FETCH_MATRICULA + "WHERE m.nota > :nota",
                Matricula.class,
                Map.of("nota", nota)
        );
    }

    @Override
    public List<Matricula> obtenerMatriculasConNotaMayorOIgualA(BigDecimal nota) {
        return listar(
                "SELECT m " + FETCH_MATRICULA + "WHERE m.nota >= :nota",
                Matricula.class,
                Map.of("nota", nota)
        );
    }

    @Override
    public List<Matricula> obtenerMatriculasConNotaMenorA(BigDecimal nota) {
        return listar(
                "SELECT m " + FETCH_MATRICULA + "WHERE m.nota < :nota",
                Matricula.class,
                Map.of("nota", nota)
        );
    }

    @Override
    public List<Matricula> obtenerMatriculasSinNota() {
        return listar("SELECT m " + FETCH_MATRICULA + "WHERE m.nota IS NULL", Matricula.class);
    }

    @Override
    public List<Matricula> obtenerMatriculasEvaluadas() {
        return listar("SELECT m " + FETCH_MATRICULA + "WHERE m.nota IS NOT NULL", Matricula.class);
    }

    @Override
    public List<Matricula> obtenerMatriculasOrdenadasPorNotaDesc() {
        return listar("SELECT m " + FETCH_MATRICULA + "ORDER BY m.nota DESC", Matricula.class);
    }

    @Override
    public List<Asignatura> obtenerAsignaturasOrdenadasPorPlazasLibresDesc() {
        return listar("SELECT asi FROM Asignatura asi ORDER BY asi.plazasLibres DESC", Asignatura.class);
    }

    // -------------------------------------------------------------------------
    // Nivel 3 - JOIN y relaciones (21-30)
    // -------------------------------------------------------------------------

    @Override
    public List<Object[]> obtenerAlumnosConNombreCurso() {
        return listar("SELECT a.nombre, c.nombre FROM Alumno a LEFT JOIN a.curso c", Object[].class);
    }

    @Override
    public List<Alumno> obtenerAlumnosMatriculadosEn(String nombreAsignatura) {
        return listar(
                "SELECT DISTINCT a FROM Alumno a JOIN a.matriculas m JOIN m.asignatura asi WHERE asi.nombre = :asignatura",
                Alumno.class,
                Map.of("asignatura", nombreAsignatura)
        );
    }

    @Override
    public List<Asignatura> obtenerAsignaturasDeAlumno(String nombreAlumno) {
        return listar(
                "SELECT asi FROM Asignatura asi JOIN asi.matriculas m JOIN m.alumno a WHERE a.nombre = :alumno",
                Asignatura.class,
                Map.of("alumno", nombreAlumno)
        );
    }

    @Override
    public List<Matricula> obtenerMatriculasDeAlumno(String nombreAlumno) {
        return listar(
                "SELECT m " + FETCH_MATRICULA + "WHERE a.nombre = :alumno",
                Matricula.class,
                Map.of("alumno", nombreAlumno)
        );
    }

    @Override
    public List<Alumno> obtenerAlumnosDeCursoConMatricula(String nombreCurso) {
        return listar(
                "SELECT DISTINCT a FROM Alumno a JOIN a.curso c JOIN a.matriculas m WHERE c.nombre = :curso",
                Alumno.class,
                Map.of("curso", nombreCurso)
        );
    }

    @Override
    public List<Alumno> obtenerAlumnosConMatriculaPendiente() {
        return listar(
                "SELECT DISTINCT a FROM Alumno a JOIN a.matriculas m WHERE m.nota IS NULL",
                Alumno.class
        );
    }

    @Override
    public List<Asignatura> obtenerAsignaturasConMatriculas() {
        return listar("SELECT DISTINCT asi FROM Asignatura asi JOIN asi.matriculas m", Asignatura.class);
    }

    @Override
    public List<Asignatura> obtenerAsignaturasSinMatriculas() {
        return listar("SELECT asi FROM Asignatura asi WHERE asi.matriculas IS EMPTY", Asignatura.class);
    }

    @Override
    public List<Object[]> obtenerResumenBasicoMatriculas() {
        return listar(
                "SELECT a.nombre, asi.nombre, m.nota FROM Matricula m JOIN m.alumno a JOIN m.asignatura asi",
                Object[].class
        );
    }

    // -------------------------------------------------------------------------
    // Nivel 4 - Funciones de agregación (31-40)
    // -------------------------------------------------------------------------

    @Override
    public Long contarAlumnos() {
        return unico("SELECT COUNT(a) FROM Alumno a", Long.class);
    }

    @Override
    public Long contarMatriculas() {
        return unico("SELECT COUNT(m) FROM Matricula m", Long.class);
    }

    @Override
    public Long contarMatriculasConNota() {
        return unico("SELECT COUNT(m.nota) FROM Matricula m", Long.class);
    }

    @Override
    public Double calcularNotaMediaMatriculasEvaluadas() {
        return unico("SELECT AVG(m.nota) FROM Matricula m", Double.class);
    }

    @Override
    public BigDecimal obtenerNotaMaximaMatriculas() {
        return unico("SELECT MAX(m.nota) FROM Matricula m", BigDecimal.class);
    }

    @Override
    public BigDecimal obtenerNotaMinimaMatriculas() {
        return unico("SELECT MIN(m.nota) FROM Matricula m", BigDecimal.class);
    }

    @Override
    public Long sumarPlazasLibres() {
        return unico("SELECT SUM(asi.plazasLibres) FROM Asignatura asi", Long.class);
    }

    @Override
    public Long contarMatriculasDeAlumno(String nombreAlumno) {
        return unico(
                "SELECT COUNT(m) FROM Matricula m JOIN m.alumno a WHERE a.nombre = :alumno",
                Long.class,
                Map.of("alumno", nombreAlumno)
        );
    }

    @Override
    public Double calcularNotaMediaMatriculasDeAlumno(String nombreAlumno) {
        return unico(
                "SELECT AVG(m.nota) FROM Matricula m JOIN m.alumno a WHERE a.nombre = :alumno",
                Double.class,
                Map.of("alumno", nombreAlumno)
        );
    }

    @Override
    public Long contarMatriculasPendientes() {
        return unico("SELECT COUNT(m) FROM Matricula m WHERE m.nota IS NULL", Long.class);
    }

    // -------------------------------------------------------------------------
    // Nivel 5 - GROUP BY y HAVING (41-50)
    // -------------------------------------------------------------------------

    @Override
    public List<Object[]> contarAlumnosPorCurso() {
        return listar(
                "SELECT c.nombre, COUNT(a) FROM Curso c LEFT JOIN c.alumnos a GROUP BY c.id, c.nombre",
                Object[].class
        );
    }

    @Override
    public List<Object[]> contarMatriculasPorAsignatura() {
        return listar(
                "SELECT asi.nombre, COUNT(m) FROM Asignatura asi LEFT JOIN asi.matriculas m GROUP BY asi.id, asi.nombre",
                Object[].class
        );
    }

    @Override
    public List<Object[]> calcularNotaMediaPorAsignatura() {
        return listar(
                "SELECT asi.nombre, AVG(m.nota) FROM Asignatura asi LEFT JOIN asi.matriculas m GROUP BY asi.id, asi.nombre",
                Object[].class
        );
    }

    @Override
    public List<Object[]> calcularNotaMediaMatriculasPorAlumno() {
        return listar(
                "SELECT a.nombre, AVG(m.nota) FROM Alumno a LEFT JOIN a.matriculas m GROUP BY a.id, a.nombre",
                Object[].class
        );
    }

    @Override
    public List<Object[]> contarMatriculasPorAlumno() {
        return listar(
                "SELECT a.nombre, COUNT(m) FROM Alumno a LEFT JOIN a.matriculas m GROUP BY a.id, a.nombre",
                Object[].class
        );
    }

    @Override
    public List<Object[]> obtenerAsignaturasConMasDeNMatriculas(long minMatriculas) {
        return listar(
                "SELECT asi.nombre, COUNT(m) FROM Asignatura asi JOIN asi.matriculas m " +
                        "GROUP BY asi.id, asi.nombre HAVING COUNT(m) > :min",
                Object[].class,
                Map.of("min", minMatriculas)
        );
    }

    @Override
    public List<Object[]> obtenerCursosConMasDeNAlumnos(long minAlumnos) {
        return listar(
                "SELECT c.nombre, COUNT(a) FROM Curso c JOIN c.alumnos a " +
                        "GROUP BY c.id, c.nombre HAVING COUNT(a) > :min",
                Object[].class,
                Map.of("min", minAlumnos)
        );
    }

    @Override
    public List<Object[]> obtenerAsignaturasConNotaMediaMayorA(double nota) {
        return listar(
                "SELECT asi.nombre, AVG(m.nota) FROM Asignatura asi JOIN asi.matriculas m " +
                        "GROUP BY asi.id, asi.nombre HAVING AVG(m.nota) > :nota",
                Object[].class,
                Map.of("nota", nota)
        );
    }

    @Override
    public List<Object[]> obtenerAlumnosConNotaMediaMatriculasMayorA(double nota) {
        return listar(
                "SELECT a.nombre, AVG(m.nota) FROM Alumno a JOIN a.matriculas m " +
                        "GROUP BY a.id, a.nombre HAVING AVG(m.nota) > :nota",
                Object[].class,
                Map.of("nota", nota)
        );
    }

    @Override
    public List<Object[]> obtenerAsignaturasConMatriculasPendientes() {
        return listar(
                "SELECT asi.nombre, COUNT(m) FROM Asignatura asi JOIN asi.matriculas m " +
                        "WHERE m.nota IS NULL GROUP BY asi.id, asi.nombre HAVING COUNT(m) >= 1",
                Object[].class
        );
    }

    // -------------------------------------------------------------------------
    // Nivel 6 - Subconsultas y consultas avanzadas (51-60)
    // -------------------------------------------------------------------------

    @Override
    public List<Alumno> obtenerAlumnosConAlgunaMatricula() {
        return listar(
                "SELECT a FROM Alumno a WHERE EXISTS (SELECT 1 FROM Matricula m WHERE m.alumno = a)",
                Alumno.class
        );
    }

    @Override
    public List<Alumno> obtenerAlumnosSinMatriculas() {
        return listar(
                "SELECT a FROM Alumno a WHERE NOT EXISTS (SELECT 1 FROM Matricula m WHERE m.alumno = a)",
                Alumno.class
        );
    }

    @Override
    public List<Asignatura> obtenerAsignaturasSinMatriculasSubconsulta() {
        return listar(
                "SELECT asi FROM Asignatura asi WHERE NOT EXISTS (SELECT 1 FROM Matricula m WHERE m.asignatura = asi)",
                Asignatura.class
        );
    }

    @Override
    public List<Matricula> obtenerMatriculasSobreLaMedia() {
        return listar(
                "SELECT m " + FETCH_MATRICULA + "WHERE m.nota > (SELECT AVG(m2.nota) FROM Matricula m2)",
                Matricula.class
        );
    }

    @Override
    public List<Matricula> obtenerMatriculasConNotaMaxima() {
        return listar(
                "SELECT m " + FETCH_MATRICULA + "WHERE m.nota = (SELECT MAX(m2.nota) FROM Matricula m2)",
                Matricula.class
        );
    }

    @Override
    public List<Alumno> obtenerAlumnosMatriculadosEnSubconsultaIn(String nombreAsignatura) {
        return listar(
                "SELECT a FROM Alumno a WHERE a.id IN " +
                        "(SELECT m.alumno.id FROM Matricula m WHERE m.asignatura.nombre = :asignatura)",
                Alumno.class,
                Map.of("asignatura", nombreAsignatura)
        );
    }

    @Override
    public List<Alumno> obtenerAlumnosConMatriculaPendienteExists() {
        return listar(
                "SELECT a FROM Alumno a WHERE EXISTS " +
                        "(SELECT 1 FROM Matricula m WHERE m.alumno = a AND m.nota IS NULL)",
                Alumno.class
        );
    }

    @Override
    public List<Asignatura> obtenerAsignaturasConAlgunaMatriculaAprobada(BigDecimal notaAprobado) {
        return listar(
                "SELECT asi FROM Asignatura asi WHERE EXISTS " +
                        "(SELECT 1 FROM Matricula m WHERE m.asignatura = asi AND m.nota >= :nota)",
                Asignatura.class,
                Map.of("nota", notaAprobado)
        );
    }

    @Override
    public List<Alumno> obtenerAlumnosSinMatriculasPendientes() {
        return listar(
                "SELECT a FROM Alumno a WHERE NOT EXISTS " +
                        "(SELECT 1 FROM Matricula m WHERE m.alumno = a AND m.nota IS NULL)",
                Alumno.class
        );
    }

    @Override
    public List<Alumno> obtenerAlumnosMatriculadosEnAsignaturaConPlazasLibres() {
        return listar(
                "SELECT DISTINCT a FROM Alumno a JOIN a.matriculas m JOIN m.asignatura asi WHERE asi.plazasLibres > 0",
                Alumno.class
        );
    }

    // -------------------------------------------------------------------------
    // Nivel 7 - Consultas integradoras (61-70)
    // -------------------------------------------------------------------------

    @Override
    public List<Object[]> obtenerDetalleCompletoMatriculas() {
        return listar(
                "SELECT a.nombre, c.nombre, asi.nombre, m.nota " +
                        "FROM Matricula m JOIN m.alumno a LEFT JOIN a.curso c JOIN m.asignatura asi",
                Object[].class
        );
    }

    @Override
    public List<Object[]> obtenerNotasDeAlumnosPorCurso(String nombreCurso) {
        return listar(
                "SELECT a.nombre, asi.nombre, m.nota " +
                        "FROM Matricula m JOIN m.alumno a JOIN a.curso c JOIN m.asignatura asi " +
                        "WHERE c.nombre = :curso ORDER BY a.nombre, asi.nombre",
                Object[].class,
                Map.of("curso", nombreCurso)
        );
    }

    @Override
    public List<Object[]> calcularNotaMediaAsignaturasSoloEvaluadas() {
        return listar(
                "SELECT asi.nombre, AVG(m.nota) FROM Asignatura asi JOIN asi.matriculas m " +
                        "WHERE m.nota IS NOT NULL GROUP BY asi.id, asi.nombre",
                Object[].class
        );
    }

    @Override
    public List<Object[]> obtenerAsignaturasOrdenadasPorNotaMediaDesc() {
        return listar(
                "SELECT asi.nombre, AVG(m.nota) FROM Asignatura asi JOIN asi.matriculas m " +
                        "WHERE m.nota IS NOT NULL GROUP BY asi.id, asi.nombre ORDER BY AVG(m.nota) DESC",
                Object[].class
        );
    }

    @Override
    public List<Alumno> obtenerAlumnosConNotaMaxima() {
        return listar(
                "SELECT DISTINCT a FROM Alumno a JOIN a.matriculas m " +
                        "WHERE m.nota = (SELECT MAX(m2.nota) FROM Matricula m2)",
                Alumno.class
        );
    }

    @Override
    public List<Alumno> obtenerAlumnosConTodasEvaluadasAprobadas(BigDecimal notaAprobado) {
        // Exige al menos una matrícula evaluada para evitar verdades vacías (alumnos sin ninguna nota).
        return listar(
                "SELECT a FROM Alumno a " +
                        "WHERE EXISTS (SELECT 1 FROM Matricula m1 WHERE m1.alumno = a AND m1.nota IS NOT NULL) " +
                        "AND NOT EXISTS (SELECT 1 FROM Matricula m2 WHERE m2.alumno = a AND m2.nota IS NOT NULL AND m2.nota < :nota)",
                Alumno.class,
                Map.of("nota", notaAprobado)
        );
    }

    @Override
    public List<Object[]> clasificarMatriculasPorNota() {
        return listar(
                "SELECT a.nombre, asi.nombre, " +
                        "CASE " +
                        "  WHEN m.nota IS NULL THEN 'Pendiente de evaluar' " +
                        "  WHEN m.nota >= 9 THEN 'Sobresaliente' " +
                        "  WHEN m.nota >= 7 THEN 'Notable' " +
                        "  WHEN m.nota >= 5 THEN 'Aprobado' " +
                        "  ELSE 'Suspenso' " +
                        "END " +
                        "FROM Matricula m JOIN m.alumno a JOIN m.asignatura asi",
                Object[].class
        );
    }

    @Override
    public List<Object[]> clasificarAsignaturasPorPlazasLibres() {
        return listar(
                "SELECT asi.nombre, " +
                        "CASE " +
                        "  WHEN asi.plazasLibres = 0 THEN 'Completa' " +
                        "  WHEN asi.plazasLibres <= 2 THEN 'Pocas plazas' " +
                        "  ELSE 'Plazas disponibles' " +
                        "END " +
                        "FROM Asignatura asi",
                Object[].class
        );
    }

    @Override
    public List<Object[]> obtenerResumenCompletoPorAsignatura() {
        return listar(
                "SELECT asi.nombre, COUNT(m), COUNT(m.nota), AVG(m.nota) " +
                        "FROM Asignatura asi LEFT JOIN asi.matriculas m GROUP BY asi.id, asi.nombre",
                Object[].class
        );
    }
}
