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
import java.sql.SQLException;
import java.util.List;
import java.util.Optional;

@WebServlet(value = "/libro/editar")
public class ActualizarLibrosServlet extends HttpServlet {

    GenericDAO<Libro, Integer> dal;
    GenericDAO<Autor, Integer> dea;

    @Override
    public void init() throws ServletException {
        super.init();
        try {

            dal = new LibroDao();
            dea = new AutorDao();


        } catch (SQLException e) {
            throw new RuntimeException(e);
        }

    }

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {


        String idParam = req.getParameter("codigo");

        // Validar parámetro
        if (idParam == null || idParam.isEmpty()) {
            resp.sendError(HttpServletResponse.SC_BAD_REQUEST, "ID no proporcionado");
            return;
        }

        try {
            int id = Integer.parseInt(idParam);

            // Buscar libro
            Optional<Libro> libroOpt = dal.findById(id);

            if (!libroOpt.isPresent()) {
                resp.sendError(HttpServletResponse.SC_NOT_FOUND, "Libro no encontrado");
                return;
            }

            // Obtener todos los libros
            List<Libro> libros = dal.findAll();
            List<Autor> autors = dea.findAll();

            // Pasar datos a la JSP
            req.setAttribute("libros", libros);
            req.setAttribute("libro", libroOpt.get());
            req.setAttribute("autores", autors);

            getServletContext().getRequestDispatcher("/FormularioLibros.jsp").forward(req, resp);

        } catch (NumberFormatException e) {
            resp.sendError(HttpServletResponse.SC_BAD_REQUEST, "ID inválido");
        } catch (SQLException e) {
            e.printStackTrace(); // Para ver el error real en la consola
            resp.sendError(HttpServletResponse.SC_INTERNAL_SERVER_ERROR, "Error al acceder a la base de datos");
        } catch (Exception e) {
            e.printStackTrace(); // Para debug
            req.setAttribute("error", "Error inesperado: " + e.getMessage());
            getServletContext().getRequestDispatcher("/error.jsp").forward(req, resp);
        }
    }

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        try {
            // Leer parámetros del formulario
            String idlibro = req.getParameter("codigo");
            String titulo = req.getParameter("titulo");
            String fechalibro = req.getParameter("fechalibro");
            String autor = req.getParameter("autor");

            // Guardar libro en una sola línea
            dal.update(new Libro(
                    Integer.parseInt(idlibro),
                    titulo,
                    Long.parseLong(autor),
                    java.sql.Date.valueOf(fechalibro)
            ));


            resp.sendRedirect(req.getContextPath() + "/books/list");

        } catch (NumberFormatException e) {
            throw new ServletException("ID de libro o autor inválido", e);
        } catch (SQLException e) {
            throw new ServletException("Error al guardar el libro en la base de datos", e);
        }
    }
}


