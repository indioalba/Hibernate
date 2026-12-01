package org.example;

import org.example.data.dao.CursoDAO;
import org.example.data.dao.CursoDAOImpl;
import org.example.data.model.Alumno;
import org.example.data.model.Curso;
import org.example.data.model.Direccion;
import org.example.data.model.Modalidad;

import java.time.LocalDate;
//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    static void main() {
        CursoDAO cursoDAO = new CursoDAOImpl();
        createCursoWithAlumnos(cursoDAO);
    }

    private static void createCursoWithAlumnos(CursoDAO cursoDAO) {

        Alumno alumno = new Alumno("Paco",
                "paco@email.com",
                4.6,
                LocalDate.now(),
                Modalidad.PRESENCIAL,
                new Direccion("c/ islas filipinas", "Madrid", "28028"),
                true);

        Curso curso =  new Curso("DAM2");
        curso.addAlumno(alumno);

        Boolean isSuccess = cursoDAO.persistCurso(curso);
        System.out.println("Curso created successfully: "+ isSuccess);
    }
}
