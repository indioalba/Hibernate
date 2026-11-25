package org.example.data;

import org.hibernate.SessionFactory;
import org.hibernate.cfg.Configuration;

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

    public static void cerrar() { SESSION_FACTORY.close(); }
}
