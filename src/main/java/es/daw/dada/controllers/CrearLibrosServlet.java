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

@WebServlet(value = "/libro/create")
public class CrearLibrosServlet extends HttpServlet {


    private GenericDAO<Libro,Integer> dal;
    private GenericDAO<Autor,Integer>das;

    @Override
    public void init() throws ServletException {
        super.init();
        try{
            das = new AutorDao();
            dal = new LibroDao();

        }catch(Exception e){}
    }


    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        try{

            List<Autor> listaAutores = das.findAll();
            req.setAttribute("autores",listaAutores);
            getServletContext().getRequestDispatcher("/FormularioLibros.jsp").forward(req,resp);

        }catch(Exception e){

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
            dal.save(new Libro(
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
