package com.proyecto.BaseDatos;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import io.github.cdimascio.dotenv.Dotenv;

public class BaseDatosConexion {

    private static Dotenv dotenv = Dotenv.load();
    private static final String urlConexion = dotenv.get("DB_URL");
    private static final String usuario = dotenv.get("DB_USER");
    private static final String contrasena = dotenv.get("DB_PASSWORD");

    public static Connection conexion(){
        Connection conexion = null;
        try {
            conexion = DriverManager.getConnection(urlConexion, usuario, contrasena);
            return conexion;
        } catch (SQLException e) {
            e.printStackTrace();
            return conexion;
        }
    }

}
