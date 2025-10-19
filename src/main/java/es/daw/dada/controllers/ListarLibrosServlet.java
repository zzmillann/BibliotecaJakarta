package es.daw.dada.controllers;

import java.io.*;
import java.util.ArrayList;
import java.util.List;
import java.util.logging.Logger;

import es.daw.dada.model.Autor;
import es.daw.dada.model.Libro;
import es.daw.dada.repository.AutorDao;
import es.daw.dada.repository.GenericDAO;
import es.daw.dada.repository.LibroDao;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.*;
import jakarta.servlet.annotation.*;

@WebServlet( value = "/books/list")
public class ListarLibrosServlet extends HttpServlet {
    private String message;

    private static Logger logger = Logger.getLogger(ListarLibrosServlet.class.getName());

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {


           try{

               GenericDAO<Libro, Integer> dao = new LibroDao();
               GenericDAO<Autor,Integer> daf  = new AutorDao();

               List<Autor>  autores = daf.findAll();
               List<Libro> libros = dao.findAll();

                req.setAttribute("libros", libros);
                req.setAttribute("autores", autores);

                getServletContext().getRequestDispatcher("/libros.jsp").forward(req,resp);


           }catch(Exception e){
                logger.severe(e.getMessage());
                req.setAttribute("error", e.getMessage());
                getServletContext().getRequestDispatcher("/error.jsp").forward(req, resp);
           }

    }
}