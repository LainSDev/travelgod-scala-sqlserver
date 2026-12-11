package com.travelgod.DAO;

import com.travelgod.conexion.ConexionSQLServer;
import com.travelgod.modelo.Paquete;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

/**
 * Gestión de Paquetes Turísticos (CRUD Completo sobre SQL Server).
 */
public class GestionPaquetes {

    public void crear(Paquete paquete) throws SQLException {
        String sql = "INSERT INTO dbo.Paquetes "
                + "(codigo, nombre, id_categoria, destino, duracion, incluye, precio, cupo_maximo, fecha_salida, observaciones, cupo_actual) "
                + "VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?)";
        try (Connection con = ConexionSQLServer.getConexion();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setString(1, paquete.getCodigo());
            ps.setString(2, paquete.getNombre());
            ps.setString(3, paquete.getIdCategoria());
            ps.setString(4, paquete.getDestino());
            ps.setInt(5, paquete.getDuracion());
            ps.setString(6, paquete.getIncluye());
            ps.setDouble(7, paquete.getPrecio());
            ps.setInt(8, paquete.getCupoMaximo());
            ps.setString(9, paquete.getFechaSalida());
            ps.setString(10, paquete.getObservaciones());
            ps.setInt(11, paquete.getCupoActual());
            ps.executeUpdate();
        }
    }

    public List<Paquete> leer() throws SQLException {
        List<Paquete> paquetes = new ArrayList<>();
        String sql = "SELECT codigo, nombre, id_categoria, destino, duracion, incluye, precio, cupo_maximo, fecha_salida, observaciones, cupo_actual "
                + "FROM dbo.Paquetes ORDER BY codigo";
        try (Connection con = ConexionSQLServer.getConexion();
             PreparedStatement ps = con.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {
            while (rs.next()) {
                paquetes.add(new Paquete(
                        rs.getString("codigo"),
                        rs.getString("nombre"),
                        rs.getString("id_categoria"),
                        rs.getString("destino"),
                        rs.getInt("duracion"),
                        rs.getString("incluye"),
                        rs.getDouble("precio"),
                        rs.getInt("cupo_maximo"),
                        rs.getString("fecha_salida"),
                        rs.getString("observaciones"),
                        rs.getInt("cupo_actual")
                ));
            }
        }
        return paquetes;
    }

    public Paquete buscar(String codigo) throws SQLException {
        String sql = "SELECT codigo, nombre, id_categoria, destino, duracion, incluye, precio, cupo_maximo, fecha_salida, observaciones, cupo_actual "
                + "FROM dbo.Paquetes WHERE codigo = ?";
        try (Connection con = ConexionSQLServer.getConexion();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setString(1, codigo);
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    return new Paquete(
                            rs.getString("codigo"),
                            rs.getString("nombre"),
                            rs.getString("id_categoria"),
                            rs.getString("destino"),
                            rs.getInt("duracion"),
                            rs.getString("incluye"),
                            rs.getDouble("precio"),
                            rs.getInt("cupo_maximo"),
                            rs.getString("fecha_salida"),
                            rs.getString("observaciones"),
                            rs.getInt("cupo_actual")
                    );
                }
            }
        }
        return null;
    }

    public void modificar(Paquete paqueteModificado) throws SQLException {
        String sql = "UPDATE dbo.Paquetes SET nombre = ?, id_categoria = ?, destino = ?, duracion = ?, "
                + "incluye = ?, precio = ?, cupo_maximo = ?, fecha_salida = ?, observaciones = ?, cupo_actual = ? "
                + "WHERE codigo = ?";
        try (Connection con = ConexionSQLServer.getConexion();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setString(1, paqueteModificado.getNombre());
            ps.setString(2, paqueteModificado.getIdCategoria());
            ps.setString(3, paqueteModificado.getDestino());
            ps.setInt(4, paqueteModificado.getDuracion());
            ps.setString(5, paqueteModificado.getIncluye());
            ps.setDouble(6, paqueteModificado.getPrecio());
            ps.setInt(7, paqueteModificado.getCupoMaximo());
            ps.setString(8, paqueteModificado.getFechaSalida());
            ps.setString(9, paqueteModificado.getObservaciones());
            ps.setInt(10, paqueteModificado.getCupoActual());
            ps.setString(11, paqueteModificado.getCodigo());
            ps.executeUpdate();
        }
    }

    public void eliminar(String codigo) throws SQLException {
        String sql = "DELETE FROM dbo.Paquetes WHERE codigo = ?";
        try (Connection con = ConexionSQLServer.getConexion();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setString(1, codigo);
            ps.executeUpdate();
        }
    }

    public void actualizarCupo(String codigo, int cantidad) throws SQLException {
        String sql = "UPDATE dbo.Paquetes SET cupo_actual = cupo_actual + ? WHERE codigo = ?";
        try (Connection con = ConexionSQLServer.getConexion();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setInt(1, cantidad);
            ps.setString(2, codigo);
            ps.executeUpdate();
        }
    }
}