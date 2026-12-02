package org.example;

import org.example.data.dao.AsignaturaDAO;
import org.example.data.dao.AsignaturaDAOImpl;
import org.example.data.dao.CursoDAO;
import org.example.data.dao.CursoDAOImpl;
import org.example.data.model.*;

import java.time.LocalDate;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    static void main() throws InterruptedException {
        CursoDAO cursoDAO = new CursoDAOImpl();
        createCursoWithAlumnos(cursoDAO);
    }

    private static void createCursoWithAlumnos(CursoDAO cursoDAO) throws InterruptedException {

        Alumno alumno = new Alumno("Paco",
                "paco@email.com",
                4.6,
                LocalDate.now(),
                Modalidad.PRESENCIAL,
                new Direccion("c/ islas filipinas", "Madrid", "28028"),
                true
                );

        Curso curso =  new Curso("DAM3");
        curso.addAlumno(alumno);

        Boolean isSuccess = cursoDAO.persistCurso(curso);

        // Create asignatura, add alumno and persist

        Asignatura accesoADatos = new Asignatura("Acceso a Datos");
        accesoADatos.addAlumno(alumno);
        AsignaturaDAO asignaturaDAO = new AsignaturaDAOImpl();
        asignaturaDAO.guardar(accesoADatos);

        //Boolean isSuccess = cursoDAO.persistCurso(curso);
       // System.out.println("Curso created successfully: "+ isSuccess);
    }
}
