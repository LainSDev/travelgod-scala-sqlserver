package com.travelgod.DAO;

import com.travelgod.conexion.ConexionSQLServer;
import com.travelgod.modelo.Pago;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

/**
 * Gestión de Pagos sobre SQL Server.
 */
public class GestionPagos {

    public void crear(Pago pago) throws SQLException {
        String sql = "INSERT INTO dbo.Pagos (id_pago, id_reserva, fecha, monto, metodo_pago) "
                + "VALUES (?, ?, ?, ?, ?)";
        try (Connection con = ConexionSQLServer.getConexion();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setString(1, pago.getIdPago());
            ps.setString(2, pago.getIdReserva());
            ps.setString(3, pago.getFecha());
            ps.setDouble(4, pago.getMonto());
            ps.setString(5, pago.getMetodoPago());
            ps.executeUpdate();
        }
    }

    public List<Pago> leer() throws SQLException {
        List<Pago> pagos = new ArrayList<>();
        String sql = "SELECT id_pago, id_reserva, fecha, monto, metodo_pago FROM dbo.Pagos ORDER BY id_pago";
        try (Connection con = ConexionSQLServer.getConexion();
             PreparedStatement ps = con.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {
            while (rs.next()) {
                pagos.add(new Pago(
                        rs.getString("id_pago"),
                        rs.getString("id_reserva"),
                        rs.getString("fecha"),
                        rs.getDouble("monto"),
                        rs.getString("metodo_pago")
                ));
            }
        }
        return pagos;
    }
}