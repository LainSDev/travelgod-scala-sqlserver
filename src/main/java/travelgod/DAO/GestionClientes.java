package travelgod.DAO;

import com.travelgod.conexion.ConexionSQLServer;
import com.travelgod.modelo.Cliente;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

/**
 * Gestión de Clientes (CRUD Completo sobre SQL Server).
 */
public class GestionClientes {

    public void crear(Cliente cliente) throws SQLException {
        String sql = "INSERT INTO dbo.Clientes "
                + "(dni, nombres, apellidos, fecha_nacimiento, direccion, telefono, correo, nacionalidad, numero_pasaporte) "
                + "VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?)";
        try (Connection con = ConexionSQLServer.getConexion();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setString(1, cliente.getDni());
            ps.setString(2, cliente.getNombres());
            ps.setString(3, cliente.getApellidos());
            ps.setString(4, cliente.getFechaNacimiento());
            ps.setString(5, cliente.getDireccion());
            ps.setString(6, cliente.getTelefono());
            ps.setString(7, cliente.getCorreo());
            ps.setString(8, cliente.getNacionalidad());
            ps.setString(9, cliente.getNumeroPasaporte());
            ps.executeUpdate();
        }
    }

    public List<Cliente> leer() throws SQLException {
        List<Cliente> clientes = new ArrayList<>();
        String sql = "SELECT dni, nombres, apellidos, fecha_nacimiento, direccion, telefono, correo, nacionalidad, numero_pasaporte "
                + "FROM dbo.Clientes ORDER BY apellidos, nombres";
        try (Connection con = ConexionSQLServer.getConexion();
             PreparedStatement ps = con.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {
            while (rs.next()) {
                clientes.add(new Cliente(
                        rs.getString("dni"),
                        rs.getString("nombres"),
                        rs.getString("apellidos"),
                        rs.getString("fecha_nacimiento"),
                        rs.getString("direccion"),
                        rs.getString("telefono"),
                        rs.getString("correo"),
                        rs.getString("nacionalidad"),
                        rs.getString("numero_pasaporte")
                ));
            }
        }
        return clientes;
    }

    public Cliente buscar(String dni) throws SQLException {
        String sql = "SELECT dni, nombres, apellidos, fecha_nacimiento, direccion, telefono, correo, nacionalidad, numero_pasaporte "
                + "FROM dbo.Clientes WHERE dni = ?";
        try (Connection con = ConexionSQLServer.getConexion();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setString(1, dni);
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    return new Cliente(
                            rs.getString("dni"),
                            rs.getString("nombres"),
                            rs.getString("apellidos"),
                            rs.getString("fecha_nacimiento"),
                            rs.getString("direccion"),
                            rs.getString("telefono"),
                            rs.getString("correo"),
                            rs.getString("nacionalidad"),
                            rs.getString("numero_pasaporte")
                    );
                }
            }
        }
        return null;
    }

    public void modificar(Cliente clienteModificado) throws SQLException {
        String sql = "UPDATE dbo.Clientes SET nombres = ?, apellidos = ?, fecha_nacimiento = ?, "
                + "direccion = ?, telefono = ?, correo = ?, nacionalidad = ?, numero_pasaporte = ? "
                + "WHERE dni = ?";
        try (Connection con = ConexionSQLServer.getConexion();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setString(1, clienteModificado.getNombres());
            ps.setString(2, clienteModificado.getApellidos());
            ps.setString(3, clienteModificado.getFechaNacimiento());
            ps.setString(4, clienteModificado.getDireccion());
            ps.setString(5, clienteModificado.getTelefono());
            ps.setString(6, clienteModificado.getCorreo());
            ps.setString(7, clienteModificado.getNacionalidad());
            ps.setString(8, clienteModificado.getNumeroPasaporte());
            ps.setString(9, clienteModificado.getDni());
            ps.executeUpdate();
        }
    }

    public void eliminar(String dni) throws SQLException {
        String sql = "DELETE FROM dbo.Clientes WHERE dni = ?";
        try (Connection con = ConexionSQLServer.getConexion();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setString(1, dni);
            ps.executeUpdate();
        }
    }
}