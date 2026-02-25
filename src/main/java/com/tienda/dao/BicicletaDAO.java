package com.tienda.dao;

import com.tienda.config.Conexion;
import java.sql.Connection;
import java.sql.PreparedStatement;

public class BicicletaDAO {

    public void insertar(String codigo, String marca, String modelo,
                         String tipo, double precio, int cantidad) {

        String sql = "INSERT INTO bicicleta VALUES (?, ?, ?, ?, ?, ?)";

        try (Connection conn = Conexion.conectar();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setString(1, codigo);
            stmt.setString(2, marca);
            stmt.setString(3, modelo);
            stmt.setString(4, tipo);
            stmt.setDouble(5, precio);
            stmt.setInt(6, cantidad);

            stmt.executeUpdate();

            System.out.println("Bicicleta insertada correctamente");

        } catch (Exception e) {
            System.out.println("Error al insertar: " + e.getMessage());
        }
    }
}