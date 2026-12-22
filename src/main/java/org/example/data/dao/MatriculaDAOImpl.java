package org.example.data.dao;

import org.example.data.HibernateUtil;
import org.example.domain.model.Alumno;
import org.example.domain.model.Asignatura;
import org.example.domain.model.Matricula;

import java.util.List;

public class MatriculaDAOImpl implements MatriculaDAO {

    @Override
    public Long guardar(Matricula matricula) {
        return HibernateUtil.enTransaccion(session -> {
            Alumno alumnoRef = session.getReference(Alumno.class, matricula.getAlumno().getId());
            Asignatura asignaturaRef = session.getReference(Asignatura.class, matricula.getAsignatura().getId());
            matricula.setAlumno(alumnoRef);
            matricula.setAsignatura(asignaturaRef);
            session.persist(matricula);
            return matricula.getId();
        });
    }

    @Override
    public void matricular(Long alumnoId, List<Long> asignaturas) {
        HibernateUtil.enTransaccion(session -> {
            Alumno alumno = session.find(Alumno.class, alumnoId);
            if (alumno == null) {
                throw new IllegalArgumentException("No existe el alumno con id " + alumnoId);
            }
            for (Long id : asignaturas) {
                Asignatura asig = session.find(Asignatura.class, id);
                if (asig == null) {
                    throw new IllegalArgumentException("No existe la asignatura con id " + id);
                }
                if (asig.getPlazasLibres() <= 0) {
                    throw new IllegalStateException("Sin plazas en " + asig.getNombre());
                }
                asig.setPlazasLibres(asig.getPlazasLibres() - 1);
                Matricula matricula = new Matricula(alumno, asig);
                session.persist(matricula);
                alumno.getMatriculas().add(matricula);
                asig.getMatriculas().add(matricula);
            }
            return null;
        });
    }
}
