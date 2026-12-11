package com.travelgod.DAO;

import com.travelgod.conexion.ConexionSQLServer;
import com.travelgod.modelo.Reserva;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

/**
 * Gestión de Reservas sobre SQL Server.
 */
public class GestionReservas {

    public void crear(Reserva reserva) throws SQLException {
        String sql = "INSERT INTO dbo.Reservas "
                + "(id_reserva, dni_cliente, codigo_paquete, cantidad_personas, monto_total, estado) "
                + "VALUES (?, ?, ?, ?, ?, ?)";
        try (Connection con = ConexionSQLServer.getConexion();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setString(1, reserva.getIdReserva());
            ps.setString(2, reserva.getDniCliente());
            ps.setString(3, reserva.getCodigoPaquete());
            ps.setInt(4, reserva.getCantidadPersonas());
            ps.setDouble(5, reserva.getMontoTotal());
            ps.setString(6, reserva.getEstado());
            ps.executeUpdate();
        }
    }

    public List<Reserva> leer() throws SQLException {
        List<Reserva> reservas = new ArrayList<>();
        String sql = "SELECT id_reserva, dni_cliente, codigo_paquete, cantidad_personas, monto_total, estado "
                + "FROM dbo.Reservas ORDER BY id_reserva";
        try (Connection con = ConexionSQLServer.getConexion();
             PreparedStatement ps = con.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {
            while (rs.next()) {
                reservas.add(new Reserva(
                        rs.getString("id_reserva"),
                        rs.getString("dni_cliente"),
                        rs.getString("codigo_paquete"),
                        rs.getInt("cantidad_personas"),
                        rs.getDouble("monto_total"),
                        rs.getString("estado")
                ));
            }
        }
        return reservas;
    }

    public Reserva buscar(String idReserva) throws SQLException {
        String sql = "SELECT id_reserva, dni_cliente, codigo_paquete, cantidad_personas, monto_total, estado "
                + "FROM dbo.Reservas WHERE id_reserva = ?";
        try (Connection con = ConexionSQLServer.getConexion();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setString(1, idReserva);
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    return new Reserva(
                            rs.getString("id_reserva"),
                            rs.getString("dni_cliente"),
                            rs.getString("codigo_paquete"),
                            rs.getInt("cantidad_personas"),
                            rs.getDouble("monto_total"),
                            rs.getString("estado")
                    );
                }
            }
        }
        return null;
    }

    public void actualizarEstado(String idReserva, String nuevoEstado) throws SQLException {
        String sql = "UPDATE dbo.Reservas SET estado = ? WHERE id_reserva = ?";
        try (Connection con = ConexionSQLServer.getConexion();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setString(1, nuevoEstado);
            ps.setString(2, idReserva);
            ps.executeUpdate();
        }
    }
}