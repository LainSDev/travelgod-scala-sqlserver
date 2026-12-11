package com.travelgod.DAO;

import com.travelgod.conexion.ConexionSQLServer;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

/**
 * Gestión de Usuarios (Login) sobre SQL Server.
 */
public class GestionUsuarios {

    public boolean validarLogin(String usuario, String contrasena) {
        String sql = "SELECT 1 FROM dbo.Usuarios WHERE usuario = ? AND contrasena = ?";
        try (Connection con = ConexionSQLServer.getConexion();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setString(1, usuario);
            ps.setString(2, contrasena);
            try (ResultSet rs = ps.executeQuery()) {
                return rs.next();
            }
        } catch (SQLException e) {
            System.err.println("Error al validar usuario en SQL Server: " + e.getMessage());
        }
        return false;
    }
}