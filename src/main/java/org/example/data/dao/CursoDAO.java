package org.example.data.dao;

import org.example.domain.model.Curso;

public interface CursoDAO {
    Long guardar(Curso curso);
    Boolean persistCurso(Curso curso);
}
