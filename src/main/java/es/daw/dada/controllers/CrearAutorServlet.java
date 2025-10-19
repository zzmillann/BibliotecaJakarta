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

@WebServlet(value = "/autor/crear")
public class CrearAutorServlet  extends HttpServlet {


    private GenericDAO<Autor,Integer> dal;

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



        getServletContext().getRequestDispatcher("/FormularioAutores.jsp").forward(req, resp);
    }

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {



        try{

            String id  = req.getParameter("id");
            String nombre = req.getParameter("nombre");

            dal.save(new Autor(Long.parseLong(id),nombre));

            resp.sendRedirect(req.getContextPath() + "/authors/list");

        }catch(Exception e){

        }


    }
}
