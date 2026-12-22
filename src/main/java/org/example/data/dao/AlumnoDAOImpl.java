package org.example.data.dao;

import org.example.data.HibernateUtil;
import org.example.domain.model.Alumno;

import java.util.List;
import java.util.Optional;

public class AlumnoDAOImpl implements AlumnoDAO {

    @Override
    public Long guardar(Alumno a) {
        return HibernateUtil.enTransaccion(s -> {
            s.persist(a);
            return a.getId();
        });
    }

    @Override
    public Optional<Alumno> buscar(Long id) {
        return HibernateUtil.enSesion(s -> Optional.ofNullable(s.find(Alumno.class, id)));
    }

    @Override
    public List<Alumno> listar() {
        return HibernateUtil.enSesion(s ->
                s.createSelectionQuery("from Alumno order by nombre", Alumno.class).getResultList());
    }

    @Override
    public void cambiarNota(Long id, double nota) {
        HibernateUtil.enTransaccion(s -> {
            Alumno a = s.find(Alumno.class, id);
            if (a == null) {
                throw new IllegalArgumentException("No existe el alumno " + id);
            }
            a.setNotaMedia(nota);
            return null;
        });
    }

    @Override
    public void borrar(Long id) {
        HibernateUtil.enTransaccion(s -> {
            Alumno a = s.find(Alumno.class, id);
            if (a != null) {
                s.remove(a);
            }
            return null;
        });
    }

    @Override
    public Alumno actualizar(Alumno separado) {
        return HibernateUtil.enTransaccion(s -> s.merge(separado));
    }
}
