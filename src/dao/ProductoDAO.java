package dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import javax.swing.JOptionPane;

import conexion.ConexionBD;
import modelo.Producto;

// PATRON DAO: aqui esta todo el SQL de la tabla productos
public class ProductoDAO implements Dao<Producto> {

    private Connection getConexion() throws SQLException {
        return ConexionBD.getInstancia().getConexion();
    }

    @Override
    public List<Producto> listar() {
        List<Producto> lista = new ArrayList<>();
        String sql = "SELECT * FROM productos ORDER BY NombreProducto";
        try (PreparedStatement ps = getConexion().prepareStatement(sql);
                ResultSet rs = ps.executeQuery()) {
            while (rs.next()) {
                Producto p = new Producto();
                p.setId(rs.getInt("idProducto"));
                p.setNombre(rs.getString("NombreProducto"));
                p.setMarca(rs.getString("MarcaProducto"));
                p.setCategoria(rs.getString("CategoriaProducto"));
                p.setPrecio(rs.getInt("PrecioProducto"));
                p.setCantidad(rs.getInt("StockProducto"));
                lista.add(p);
            }
        } catch (SQLException e) {
            mostrarError(e);
        }
        return lista;
    }

    @Override
    public boolean insertar(Producto p) {
        String sql = "INSERT INTO productos (NombreProducto, MarcaProducto, CategoriaProducto, PrecioProducto, StockProducto) VALUES (?, ?, ?, ?, ?)";
        try (PreparedStatement ps = getConexion().prepareStatement(sql)) {
            ps.setString(1, p.getNombre());
            ps.setString(2, p.getMarca());
            ps.setString(3, p.getCategoria());
            ps.setInt(4, p.getPrecio());
            ps.setInt(5, p.getCantidad());
            return ps.executeUpdate() > 0;
        } catch (SQLException e) {
            mostrarError(e);
        }
        return false;
    }

    @Override
    public boolean actualizar(Producto p) {
        String sql = "UPDATE productos SET NombreProducto = ?, MarcaProducto = ?, CategoriaProducto = ?, PrecioProducto = ?, StockProducto = ? WHERE idProducto = ?";
        try (PreparedStatement ps = getConexion().prepareStatement(sql)) {
            ps.setString(1, p.getNombre());
            ps.setString(2, p.getMarca());
            ps.setString(3, p.getCategoria());
            ps.setInt(4, p.getPrecio());
            ps.setInt(5, p.getCantidad());
            ps.setInt(6, p.getId());
            return ps.executeUpdate() > 0;
        } catch (SQLException e) {
            mostrarError(e);
        }
        return false;
    }

    @Override
    public boolean eliminar(int id) {
        String sql = "DELETE FROM productos WHERE idProducto = ?";
        try (PreparedStatement ps = getConexion().prepareStatement(sql)) {
            ps.setInt(1, id);
            return ps.executeUpdate() > 0;
        } catch (SQLException e) {
            mostrarError(e);
        }
        return false;
    }

    private void mostrarError(SQLException e) {
        JOptionPane.showMessageDialog(null, "Error con la base de datos:\n" + e.getMessage(), "Error",
                JOptionPane.ERROR_MESSAGE);
    }
}
