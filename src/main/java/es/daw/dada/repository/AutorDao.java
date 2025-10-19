package es.daw.dada.repository;

import es.daw.dada.model.Autor;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

public class AutorDao implements GenericDAO<Autor, Integer> {


    private Connection connection;

    public AutorDao() throws SQLException {
        connection = DBConnection.getConnection();
    }
    @Override
    public void save(Autor entity) throws SQLException {
        try(PreparedStatement ps = connection.prepareStatement("INSERT INTO Author (id,name) VALUES (?,?)")){
            ps.setLong(1, entity.getId());
            ps.setString(2, entity.getNombre());
            ps.executeUpdate();

        }

    }

    @Override
    public Optional<Autor> findById(Integer integer) throws SQLException {
        try(PreparedStatement preparedStatement = connection.prepareStatement("SELECT * FROM Author WHERE id = ?")){
            preparedStatement.setInt(1, integer);
            ResultSet resultSet = preparedStatement.executeQuery();
            if(resultSet.next()){
                Autor au = new Autor(
                       resultSet.getLong("id"),
                       resultSet.getString("name")
                );
                return  Optional.of(au);

            }

        }
        return Optional.empty();




    }

    @Override
    public List<Autor> findAll() throws SQLException {
        List<Autor> productos = new ArrayList<>();
        try(PreparedStatement ps = connection.prepareStatement("SELECT * FROM Author")){
            ResultSet rs = ps.executeQuery();
            while(rs.next()){
                productos.add(new Autor(

                        rs.getLong("id"),
                        rs.getString("name")
                ));
            }

            return productos;


        }
    }

    @Override
    public void update(Autor entity) throws SQLException {

        try(PreparedStatement ps = connection.prepareStatement("UPDATE Author SET name=? WHERE id=?")){

            ps.setString(1, entity.getNombre());
            ps.setLong(2, entity.getId());
            ps.executeUpdate();

        }


    }

    @Override
    public void delete(Integer id) throws SQLException {

        try(PreparedStatement ps = connection.prepareStatement("DELETE FROM Author WHERE id=?")){
            ps.setLong(1, id);
            ps.executeUpdate();

        }

        try(PreparedStatement ps = connection.prepareStatement("DELETE FROM Book WHERE author_id=?")){
            ps.setLong(1, id);
            ps.executeUpdate();


        }

    }
}
