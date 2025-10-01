package tecnm.celaya.edu.mx.infocombustibleapp;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

/**
 *
 * @author niluxer
 */
public class MySQLConnection {
    private static Connection conn = null;
    private static final String HOSTNAME = "localhost";
    // CORREGIDO: El nombre de la base de datos es 'viajes_autos'
    private static final String DBNAME = "viajes_autos";
    private static final String DBPORT = "3306";
    private static final String DBUSER = "topicos_demo";
    private static final String DBPASS = "newPassword";

    /**
     * Establece una conexión con la base de datos si no existe o está cerrada.
     * @return Un objeto Connection.
     * @throws SQLException si ocurre un error al acceder a la base de datos.
     */
    public static Connection getConnection() throws SQLException {
        // Solo conectar si no hay una conexión previa o si la conexión se cerró
        if (conn == null || conn.isClosed()) {
            try {
                // La carga del driver es automática en JDBC 4.0+, pero no hace daño mantenerla.
                Class.forName("com.mysql.cj.jdbc.Driver");

                String url = "jdbc:mysql://" + HOSTNAME + ":" + DBPORT + "/" + DBNAME + "?serverTimezone=UTC";
                conn = DriverManager.getConnection(url, DBUSER, DBPASS);
                System.out.println("Conexión exitosa a la base de datos.");

            } catch (ClassNotFoundException e) {
                // Este es un error de configuración (falta el JAR), es mejor lanzar una excepción
                throw new SQLException("Error: Driver de MySQL no encontrado.", e);
            }
        }
        return conn;
    }

    /**
     * Cierra la conexión a la base de datos.
     */
    public static void Disconnect() {
        if (conn != null) {
            try {
                conn.close();
                conn = null; // Asignar a null para permitir reconexión
                System.out.println("La conexión a la base de datos ha sido terminada.");
            } catch (SQLException ex) {
                System.err.println("Error al cerrar la conexión: " + ex.getMessage());
            }
        }
    }
}
