package es.daw.dada.controllers;

import es.daw.dada.model.Autor;
import es.daw.dada.repository.AutorDao;
import es.daw.dada.repository.GenericDAO;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import java.io.IOException;
import java.util.ArrayList;
import java.util.List;


@WebServlet(value = "/authors/list")
public class ListarAutoresServlet extends HttpServlet {



private GenericDAO<Autor, Integer> dal;

    @Override
    public void init() throws ServletException {
        super.init();
        try{
            dal = new AutorDao();

        }catch(Exception e){

        }
    }

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        try{

            List<Autor> autores = new ArrayList<Autor>();

            autores = dal.findAll();

            req.setAttribute("autores",autores);

            getServletContext().getRequestDispatcher("/autores.jsp").forward(req,resp);


        }catch(Exception e){

            req.setAttribute("error",e.getMessage());
            getServletContext().getRequestDispatcher("/error.jsp").forward(req,resp);

        }


    }
}
