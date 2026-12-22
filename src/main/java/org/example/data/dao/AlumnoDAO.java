package org.example.data.dao;

import org.example.domain.model.Alumno;

import java.util.List;
import java.util.Optional;

public interface AlumnoDAO {
    Long guardar(Alumno a);
    Optional<Alumno> buscar(Long id);
    List<Alumno> listar();
    Alumno actualizar(Alumno separado);
    void borrar(Long id);

    void cambiarNota(Long id, double nota);
}
