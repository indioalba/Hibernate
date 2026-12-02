package org.example.data.dao;

import org.example.data.HibernateUtil;
import org.example.data.model.Asignatura;
import org.hibernate.Session;
import org.hibernate.SessionFactory;

import java.util.function.Function;

public class AsignaturaDAOImpl implements AsignaturaDAO {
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
    public Long guardar(Asignatura asignatura) {
        return enTransaccion(s -> { s.persist(asignatura); return asignatura.getId(); });   // INSERT
    }
}
