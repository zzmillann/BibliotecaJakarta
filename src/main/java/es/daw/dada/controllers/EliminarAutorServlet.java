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


@WebServlet(value = "/delete/autor")
public class EliminarAutorServlet extends HttpServlet {


    private GenericDAO<Autor,Integer> algo;

    @Override
    public void init() throws ServletException {
        super.init();

        try{
            algo = new AutorDao();
        }catch(Exception e){
            throw new ServletException(e);

        }
    }


    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        try{

            String codigo  = req.getParameter("codigo");
            algo.delete(Integer.parseInt(codigo));

            resp.sendRedirect(req.getContextPath() + "/authors/list");


        }catch(Exception e){
            resp.sendError(HttpServletResponse.SC_INTERNAL_SERVER_ERROR, "ERROR EN EL DOPPOST DE ELIMINAR OBJETOS SERVLET");
        }
    }
}
