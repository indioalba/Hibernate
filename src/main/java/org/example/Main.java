package org.example;

import org.example.data.HibernateUtil;
import org.example.data.dao.AsignaturaDAOImpl;
import org.example.data.dao.ConsultasDAOImpl;
import org.example.data.dao.CursoDAOImpl;
import org.example.data.dao.MatriculaDAOImpl;
import org.example.service.InstitutoService;
import org.example.service.InstitutoServiceImpl;
import org.example.ui.ConsolaRunner;

public class Main {

    public static void main(String[] args) {
        InstitutoService service = new InstitutoServiceImpl(
                new CursoDAOImpl(),
                new AsignaturaDAOImpl(),
                new MatriculaDAOImpl(),
                new ConsultasDAOImpl()
        );
        try {
            new ConsolaRunner(service).ejecutar();
        } finally {
            HibernateUtil.cerrar();
        }
    }
}
