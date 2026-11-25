package org.example.data.dao;

import org.example.data.model.Curso;

public interface CursoDAO {
    Long guardar(Curso curso);
    Boolean persistCurso(Curso curso);
}
