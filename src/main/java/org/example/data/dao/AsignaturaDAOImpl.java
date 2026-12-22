package org.example.data.dao;

import org.example.data.HibernateUtil;
import org.example.domain.model.Asignatura;

public class AsignaturaDAOImpl implements AsignaturaDAO {

    @Override
    public Long guardar(Asignatura asignatura) {
        return HibernateUtil.enTransaccion(s -> {
            s.persist(asignatura);
            return asignatura.getId();
        });
    }
}
