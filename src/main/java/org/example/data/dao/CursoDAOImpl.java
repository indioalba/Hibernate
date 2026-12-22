package org.example.data.dao;

import org.example.data.HibernateUtil;
import org.example.domain.model.Curso;

public class CursoDAOImpl implements CursoDAO {

    @Override
    public Long guardar(Curso curso) {
        return HibernateUtil.enTransaccion(s -> {
            s.persist(curso);
            return curso.getId();
        });
    }

    @Override
    public Boolean persistCurso(Curso curso) {
        guardar(curso);
        return true;
    }
}
