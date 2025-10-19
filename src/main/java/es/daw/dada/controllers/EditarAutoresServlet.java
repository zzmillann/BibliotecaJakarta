package es.daw.dada.controllers;

import es.daw.dada.model.Autor;
import es.daw.dada.model.Libro;
import es.daw.dada.repository.AutorDao;
import es.daw.dada.repository.GenericDAO;
import es.daw.dada.repository.LibroDao;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import java.io.IOException;
import java.util.Optional;

@WebServlet(value = "/autor/editar")
public class EditarAutoresServlet extends HttpServlet {


    GenericDAO<Autor, Integer> aut;
    GenericDAO<Libro, Integer> lib;


    @Override
    public void init() throws ServletException {
        super.init();

        try{
            aut = new AutorDao();
            lib = new LibroDao();
        }catch(Exception e){
            throw new ServletException(e);
        }
    }


    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        try{

            String codigo = req.getParameter("id");

            Optional<Autor> opAutor = aut.findById(Integer.parseInt(codigo));

            Autor autor = opAutor.get();
            req.setAttribute("autor", autor);

            getServletContext().getRequestDispatcher("/FormularioAutores.jsp").forward(req, resp);

        }catch(Exception e){
            throw new ServletException(e);
        }

    }


    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {



        try{


            String id  = req.getParameter("id");
            String nombre = req.getParameter("nombre");


            aut.update( new Autor(Long.parseLong(id), nombre));

            resp.sendRedirect(req.getContextPath() + "/authors/list");


        }catch(Exception e){
            throw new ServletException(e);
        }



    }
}
