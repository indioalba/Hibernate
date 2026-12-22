package org.example.data.dao;

import org.example.domain.model.Matricula;

import java.util.List;

public interface MatriculaDAO {
    Long guardar(Matricula matricula);
    void matricular(Long alumnoId, List<Long> asignaturas);
}
