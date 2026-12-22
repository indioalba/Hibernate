package org.example.data;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.cfg.Configuration;

import java.util.function.Function;

public final class HibernateUtil {
    private static final SessionFactory SESSION_FACTORY = crear();

    private static SessionFactory crear() {
        try {
            return new Configuration().configure().buildSessionFactory();   // lee hibernate.cfg.xml
        } catch (Throwable e) {
            System.err.println("Error al iniciar Hibernate: " + e.getMessage());
            throw new ExceptionInInitializerError(e);
        }
    }

    private HibernateUtil() {}

    public static SessionFactory getSessionFactory() { return SESSION_FACTORY; }

    public static <T> T enSesion(Function<Session, T> operacion) {
        try (Session session = SESSION_FACTORY.openSession()) {
            return operacion.apply(session);
        }
    }

    public static <T> T enTransaccion(Function<Session, T> operacion) {
        try (Session session = SESSION_FACTORY.openSession()) {
            var tx = session.beginTransaction();
            try {
                T resultado = operacion.apply(session);
                tx.commit();
                return resultado;
            } catch (RuntimeException e) {
                if (tx.isActive()) {
                    tx.rollback();
                }
                throw e;
            }
        }
    }

    public static void cerrar() { SESSION_FACTORY.close(); }
}
