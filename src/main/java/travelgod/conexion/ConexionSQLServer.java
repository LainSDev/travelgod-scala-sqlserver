package travelgod.conexion;

import java.io.IOException;
import java.io.InputStream;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.util.Properties;

/**
 * Gestiona la conexión JDBC hacia SQL Server para TravelGodDB.
 */
public class ConexionSQLServer {

    private static final String ARCHIVO_CONFIG = "/db.properties";

    public static Connection getConexion() throws SQLException {
        Properties props = new Properties();
        try (InputStream input = ConexionSQLServer.class.getResourceAsStream(ARCHIVO_CONFIG)) {
            if (input == null) {
                throw new SQLException("No se encontró " + ARCHIVO_CONFIG + " en el classpath.");
            }
            props.load(input);
        } catch (IOException e) {
            throw new SQLException("Error al leer " + ARCHIVO_CONFIG + ": " + e.getMessage(), e);
        }

        String url = props.getProperty("db.url");
        String user = props.getProperty("db.user");
        String password = props.getProperty("db.password");

        return DriverManager.getConnection(url, user, password);
    }
}