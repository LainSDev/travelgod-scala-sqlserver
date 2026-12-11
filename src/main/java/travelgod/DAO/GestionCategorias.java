package travelgod.DAO;

import com.travelgod.conexion.ConexionSQLServer;
import com.travelgod.modelo.Categoria;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

/**
 * Gestión de Categorías (CRUD Completo sobre SQL Server).
 */
public class GestionCategorias {
    public void crear(Categoria categoria) throws SQLException {
        String sql = "INSERT INTO dbo.Categorias (codigo, nombre, descripcion) VALUES (?, ?, ?)";
        try (Connection con = ConexionSQLServer.getConexion();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setString(1, categoria.getCodigo());
            ps.setString(2, categoria.getNombre());
            ps.setString(3, categoria.getDescripcion());
            ps.executeUpdate();
        }
    }
    public List<Categoria> leer() throws SQLException {
        List<Categoria> categorias = new ArrayList<>();
        String sql = "SELECT codigo, nombre, descripcion FROM dbo.Categorias ORDER BY codigo";
        try (Connection con = ConexionSQLServer.getConexion();
             PreparedStatement ps = con.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {
            while (rs.next()) {
                categorias.add(new Categoria(
                        rs.getString("codigo"),
                        rs.getString("nombre"),
                        rs.getString("descripcion")
                ));
            }
        }
        return categorias;
    }
    public Categoria buscar(String codigo) throws SQLException {
        String sql = "SELECT codigo, nombre, descripcion FROM dbo.Categorias WHERE codigo = ?";
        try (Connection con = ConexionSQLServer.getConexion();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setString(1, codigo);
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    return new Categoria(
                            rs.getString("codigo"),
                            rs.getString("nombre"),
                            rs.getString("descripcion")
                    );
                }
            }
        }
        return null;
    }
    public void modificar(Categoria categoriaModificada) throws SQLException {
        String sql = "UPDATE dbo.Categorias SET nombre = ?, descripcion = ? WHERE codigo = ?";
        try (Connection con = ConexionSQLServer.getConexion();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setString(1, categoriaModificada.getNombre());
            ps.setString(2, categoriaModificada.getDescripcion());
            ps.setString(3, categoriaModificada.getCodigo());
            ps.executeUpdate();
        }
    }
    public void eliminar(String codigo) throws SQLException {
        String sql = "DELETE FROM dbo.Categorias WHERE codigo = ?";
        try (Connection con = ConexionSQLServer.getConexion();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setString(1, codigo);
            ps.executeUpdate();
        }
    }
}