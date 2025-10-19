package es.daw.dada.repository;

import java.io.IOException;
import java.io.InputStream;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.util.Properties;

/**
 * PATRÓN SINGLETON
 * Esta clase garantiza que solo haya una instancia de conexión a la base de datos.
 */
public class DBConnection {

    private static Connection con = null;

    private DBConnection() {
        // Constructor privado para evitar instanciación
    }

    /**
     * Obtiene la conexión a la base de datos.
     * @return Connection
     * @throws SQLException si hay algún problema
     */
    public static Connection getConnection() throws SQLException {
        if (con == null || con.isClosed()) {

            Properties props = new Properties();

            // Cargar el archivo JDBC.properties desde resources
            try (InputStream input = DBConnection.class.getClassLoader()
                    .getResourceAsStream("JDBC.properties")) {

                if (input == null) {
                    throw new SQLException("No se ha encontrado el fichero JDBC.properties en classpath");
                }

                props.load(input);

                // No hace falta Class.forName en H2 2.x, pero se puede dejar
                Class.forName("org.h2.Driver");

                // Crear la conexión
                con = DriverManager.getConnection(props.getProperty("url"), props);

            } catch (IOException ex) {
                ex.printStackTrace();
                throw new SQLException("Error cargando el fichero de propiedades", ex);
            } catch (ClassNotFoundException ex) {
                ex.printStackTrace();
                throw new SQLException("No se ha encontrado el driver de H2", ex);
            }
        }
        return con;
    }

    /**
     * Cierra la conexión a la base de datos.
     * @throws SQLException si hay un error al cerrar
     */
    public static void closeConnection() throws SQLException {
        if (con != null && !con.isClosed()) {
            con.close();
            con = null;
        }
    }
}
