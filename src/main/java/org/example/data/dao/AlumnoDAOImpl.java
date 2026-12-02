package org.example.data.dao;

import org.example.data.HibernateUtil;
import org.example.data.model.Alumno;
import org.hibernate.Session;
import org.hibernate.SessionFactory;
import java.util.List;
import java.util.Optional;
import java.util.function.Function;
public class AlumnoDAOImpl implements AlumnoDAO{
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
    public Long guardar(Alumno a) {
        return enTransaccion(s -> { s.persist(a); return a.getId(); });   // INSERT
    }

    @Override
    public Optional<Alumno> buscar(Long id) {
        try (Session s = sf.openSession()) {
            return Optional.ofNullable(s.get(Alumno.class, id));           // SELECT … WHERE id=?
        }
    }

    @Override
    public List<Alumno> listar() {
        try (Session s = sf.openSession()) {
            return s.createSelectionQuery("from Alumno order by nombre", Alumno.class).getResultList();
        }
    }

    @Override
    public void cambiarNota(Long id, double nota) {
        enTransaccion(s -> {
            Alumno a = s.get(Alumno.class, id);
            if (a == null) throw new IllegalArgumentException("No existe el alumno " + id);
            a.setNotaMedia(nota);                                            // UPDATE por dirty checking
            return null;
        });
    }

    @Override
    public void borrar(Long id) {
        enTransaccion(s -> {
            Alumno a = s.get(Alumno.class, id);
            if (a != null) s.remove(a);                                      // DELETE
            return null;
        });
    }

    @Override
    public Alumno actualizar(Alumno separado) {
        return enTransaccion(s -> s.merge(separado));                        // objeto modificado fuera de la sesión
    }
}

