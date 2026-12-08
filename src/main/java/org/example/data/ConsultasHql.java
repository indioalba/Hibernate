package org.example.data;

import org.example.data.model.Alumno;
import org.hibernate.Session;

import java.util.List;

/* TAREA
Convertir el código de ConsultasHql.java de apuntesDam.com
en funciones que se puedan llamar desde el main bajo los nombres de
        List<Alumno> getAprobadosByCurso()
        Long getTotalAlumnos()
        void printNotaMediasDeCadaCursoYSuNumAlumnos()
        List<Alumno> getAlumnosPaginados()

         Añade otras funciones que permitan lo siguiente
         actualizaNotaMediaPorAlumnoId()

         */

public class ConsultasHql {

    List<Alumno> getAprobadosByCurso() {
        try (Session s = HibernateUtil.getSessionFactory().openSession()) {

            // Parámetros con nombre (nunca concatenes: igual que en JDBC)
            List<Alumno> aprobados = s.createSelectionQuery(
                            "from Alumno a where a.curso.nombre = :curso and a.notaMedia >= :min order by a.notaMedia desc",
                            Alumno.class)
                    .setParameter("curso", "2DAM")
                    .setParameter("min", 5.0)
                    .getResultList();

            return aprobados;
        }
    }

    Long getTotalAlumnos() {
        try (Session s = HibernateUtil.getSessionFactory().openSession()) {
            Long total = s.createSelectionQuery("select count(a) from Alumno a", Long.class).getSingleResult();
            return total;
        }
    }

    void printNotaMediasDeCadaCursoYSuNumAlumnos() {
        try (Session s = HibernateUtil.getSessionFactory().openSession()) {
            // Proyecciones a un record (DTO) en lugar de entidades completas
            record Resumen(String curso, Long alumnos, Double media) {
            }
            List<Resumen> resumenes = s.createSelectionQuery("""              
                        select new Resumen(c.nombre, count(a), avg(a.notaMedia))
                    from Curso c left join c.alumnos a
                    group by c.nombre""", Resumen.class).getResultList();

            for (Resumen resume : resumenes) {
                System.out.println("CURSO: " + resume.curso + "NUM. ALUMNOS: " + resume.alumnos + " NOTA MEDIA: " + resume.media);
            }
        }
    }

    List<Alumno> getAlumnosPaginados() {
        try (Session s = HibernateUtil.getSessionFactory().openSession()) {
            // Paginación: segunda página de 20 elementos
            List<Alumno> pagina = s.createSelectionQuery("from Alumno order by nombre", Alumno.class)
                    .setFirstResult(20).setMaxResults(20).getResultList();
            return pagina;
        }
    }
}
