package vallegrande.edu.pe.model;

import java.sql.Connection;
import java.sql.DriverManager;

public class ConexionBD {

    private static final String URL =
            "jdbc:mysql://localhost:3307/gestion_mvc";

    private static final String USUARIO = "root";

    private static final String CLAVE = "123456";
    public static Connection getConexion() {

        Connection conexion = null;

        try {

            Class.forName("com.mysql.cj.jdbc.Driver");

            conexion = DriverManager.getConnection(
                    URL,
                    USUARIO,
                    CLAVE
            );

            System.out.println("Conexión exitosa");

        } catch (Exception e) {

            System.out.println("Error de conexión");
            e.printStackTrace();
        }

        return conexion;
    }
}