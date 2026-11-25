package org.example;

import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityTransaction;
import org.example.data.HibernateUtil;
import org.example.data.dao.CursoDAO;
import org.example.data.dao.CursoDAOImpl;
import org.example.data.model.Curso;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    static void main() {
        //TIP Press <shortcut actionId="ShowIntentionActions"/> with your caret at the highlighted text
        // to see how IntelliJ IDEA suggests fixing it.

        CursoDAO cursoDAO = new CursoDAOImpl();
        //long cursoID = cursoDAO.guardar(new Curso("2DAM"));
        Boolean isSuccess = cursoDAO.persistCurso(new Curso("TOMA"));

    }
}
