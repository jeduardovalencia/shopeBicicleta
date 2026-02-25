package com.tienda.config;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class Conexion {

    private static final String URL = "jdbc:mysql://localhost:3306/tienda_bicicletas";
    private static final String USER = "root";
    private static final String PASSWORD = "1209"; // 🔥 cambia por tu contraseña real

    public static Connection conectar() throws SQLException {
        return DriverManager.getConnection(URL, USER, PASSWORD);
    }
}