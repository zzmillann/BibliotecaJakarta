package es.daw.dada.repository;

import es.daw.dada.model.Libro;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

public class LibroDao implements GenericDAO<Libro,Integer> {


    private Connection connection;

    public LibroDao() throws SQLException {
        connection = DBConnection.getConnection();
    }

    @Override
    public void save(Libro entity) throws SQLException {
        //llamaria a findby em el servlet para ver si el codigo esta duplicado
        //forma 1 consultar sql con el find by id
        // forma 2 sqlrecogiendo la excepcion de la bd
        // forma 3 findall y busco en la lista
        //obligatoria mente deno implementar equals hashcode
        String sql = "INSERT INTO Book( title , author_id, publication_date) VALUES(?,?,?)";
        try (PreparedStatement statement = connection.prepareStatement(sql)) {

            statement.setString(1, entity.getTitle());
            statement.setLong(2, entity.getAuthor_id());
            statement.setDate(3, new java.sql.Date(entity.getPublication_date().getTime()));
            statement.executeUpdate();

        }
    }

    @Override
    public Optional<Libro> findById(Integer integer) throws SQLException {
        String sql = "SELECT * FROM Book WHERE id = ?";

        try (PreparedStatement preparedStatement = connection.prepareStatement(sql)) {
            preparedStatement.setInt(1, integer);
            ResultSet resultSet = preparedStatement.executeQuery();
            while (resultSet.next()) {

                Libro pr = new Libro(
                        resultSet.getInt("id"),
                        resultSet.getString("title"),
                        resultSet.getLong("author_id"),
                        resultSet.getDate("publication_date")
                );
                return Optional.of(pr);

            }

        }
        return Optional.empty();

    }

    @Override
    public List<Libro> findAll() throws SQLException {

        List<Libro> productos = new ArrayList<>();
        String sql = "SELECT * FROM Book order by Book.publication_date  desc";


        try (PreparedStatement preparedStatement = connection.prepareStatement(sql);) {
            ResultSet resultSet = preparedStatement.executeQuery();
            while (resultSet.next()) {
                productos.add(
                        new Libro(
                                resultSet.getInt("id"),
                                resultSet.getString("title"),
                                resultSet.getLong("author_id"),
                                resultSet.getDate("publication_date")
                        ));
            }
            return productos;
        }

    }

    @Override
    public void update(Libro entity) throws SQLException {

        try (PreparedStatement ps = connection.prepareStatement(" UPDATE Book SET title = ?, author_id = ?, publication_date = ? WHERE id = ?")) {
            ps.setString(1, entity.getTitle());
            ps.setLong(2, entity.getAuthor_id());
            ps.setDate(3, new java.sql.Date(entity.getPublication_date().getTime()));
            ps.setInt(4, entity.getId());
            ps.executeUpdate();

        }

    }

    @Override
    public void delete(Integer integer) throws SQLException {

        try (PreparedStatement preparedStatement = connection.prepareStatement("DELETE FROM Book WHERE id = ?")) {
            preparedStatement.setInt(1, integer);
            preparedStatement.execute();


        } catch (SQLException e) {

        }

    }


}
