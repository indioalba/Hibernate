package org.example.data.dao;

import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityTransaction;
import org.example.data.HibernateUtil;
import org.example.data.model.Curso;
import org.hibernate.Session;
import org.hibernate.SessionFactory;

import java.util.function.Function;

public class CursoDAOImpl implements CursoDAO {

// Using Entity de JPA
    public Boolean guardarCurso(Curso curso) {
        EntityManager em = HibernateUtil.getSessionFactory().createEntityManager();
        EntityTransaction tx = null;
        tx = em.getTransaction();
        tx.begin();

        em.persist(curso);

        tx.commit();
        em.close();
        return true;
    }


    // Using Session de Hibernate
    private final SessionFactory sf = HibernateUtil.getSessionFactory();
    /** Ejecuta una operación dentro de una transacción: commit si va bien, rollback si falla */
    private <T> T enTransaccion(Function<Session, T> operacion) {
        try (Session session = sf.openSession()) {
            var tx = session.beginTransaction();
            try {
                T resultado = operacion.apply(session);
                tx.commit();
                return resultado;
            } catch (RuntimeException e) {
                tx.rollback();
                throw e;
            }
        }
    }
    @Override
    public Long guardar(Curso curso) {
        return enTransaccion(s -> { s.persist(curso); return curso.getId(); });   // INSERT
    }

    // Otra manera de usar Session de Hibernate más legible
    @Override
    public Boolean persistCurso(Curso curso) {
        try (Session session =  HibernateUtil.getSessionFactory().openSession()) {
            var tx = session.beginTransaction();
            try {
                session.persist(curso);
                //tx.commit();
                session.detach(curso);
                return true;
            } catch (RuntimeException e) {
                tx.rollback();
                throw e;
            }
        }
    }
}
