package org.example;

import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityTransaction;
import jakarta.persistence.criteria.CriteriaBuilder;
import jakarta.persistence.criteria.CriteriaQuery;
import jakarta.persistence.criteria.Predicate;
import jakarta.persistence.criteria.Root;
import org.example.data.HibernateUtil;
import org.example.data.dao.AsignaturaDAO;
import org.example.data.dao.AsignaturaDAOImpl;
import org.example.data.dao.CursoDAO;
import org.example.data.dao.CursoDAOImpl;
import org.example.data.model.*;

import java.time.LocalDate;
import java.util.List;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    static void main() throws InterruptedException {
        CursoDAO cursoDAO = new CursoDAOImpl();
        createCursoWithAlumnos(cursoDAO);
    }

    private static void createCursoWithAlumnos(CursoDAO cursoDAO) throws InterruptedException {

        Alumno alumno = new Alumno("Paco",
                "paco@email.com",
                4.6,
                LocalDate.now(),
                Modalidad.PRESENCIAL,
                new Direccion("c/ islas filipinas", "Madrid", "28028"),
                true
        );

        Curso curso = new Curso("DAM3");
        curso.addAlumno(alumno);

        Boolean isSuccess = cursoDAO.persistCurso(curso);

        // Create asignatura, add alumno and persist

        Asignatura accesoADatos = new Asignatura("Acceso a Datos");
        accesoADatos.addAlumno(alumno);
        AsignaturaDAO asignaturaDAO = new AsignaturaDAOImpl();
        asignaturaDAO.guardar(accesoADatos);

        //Boolean isSuccess = cursoDAO.persistCurso(curso);
        // System.out.println("Curso created successfully: "+ isSuccess);
        criteria(accesoADatos);
    }

    private static List<Alumno> criteria(Asignatura asignatura) {
        EntityManager em = HibernateUtil.getSessionFactory().createEntityManager();
        EntityTransaction tx = null;
        tx = em.getTransaction();
        tx.begin();
        /*******/
        CriteriaBuilder cb = em.getCriteriaBuilder();
        CriteriaQuery<Alumno> cq = cb.createQuery(Alumno.class);

        // Equivalente al FROM Alumno a
        Root<Alumno> alumno = cq.from(Alumno.class);

        // Equivalente al WHERE a.notaMedia >= 5.0 AND a.asignatura.nombre = 'Acceso a Datos'
        Predicate notaAprobada = cb.ge(alumno.get("notaMedia"), 5.0);
        Predicate esAccesoDatos = cb.equal(alumno.get("asignatura").get("nombre"), asignatura.getNombre());
        Predicate modalidadPresencial = cb.equal(alumno.get("modalidad"), Modalidad.PRESENCIAL);

        cq.select(alumno).where(cb.and(notaAprobada, esAccesoDatos, modalidadPresencial));

        List<Alumno> aprobados = em.createQuery(cq).getResultList();
        System.out.println(aprobados.toString());
        tx.commit();
        em.close();
        return aprobados;
    }

}
