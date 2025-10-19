package es.daw.dada.controllers;

import es.daw.dada.model.Libro;
import es.daw.dada.repository.GenericDAO;
import es.daw.dada.repository.LibroDao;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.sql.SQLException;
import java.util.Optional;
import java.util.logging.Logger;

@WebServlet (value = "/libros/borrar")
public class EliminarLibrosServlet extends HttpServlet {
private static final Logger LOG = Logger.getLogger(EliminarLibrosServlet.class.getName());

    private GenericDAO dal;

    @Override
    public void init() throws ServletException {
        super.init();

        try {
            dal = new LibroDao();
        } catch (SQLException e) {

            LOG.severe(e.getMessage());
            throw new ServletException(e);
        }

    }

        @Override
        protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {


            try {

                String codigo = req.getParameter("codigo");

                 dal.delete(Integer.parseInt(codigo));

                resp.sendRedirect(req.getContextPath()+"/books/list");


            } catch (NumberFormatException e) {
                LOG.severe("ID inválido: " + e.getMessage());
                resp.sendError(HttpServletResponse.SC_BAD_REQUEST, "ID inválido");

            } catch (SQLException e) {
                LOG.severe("Error al borrar libro: " + e.getMessage());
                resp.sendError(HttpServletResponse.SC_INTERNAL_SERVER_ERROR, "Error al borrar libro");
            }
        }




}
