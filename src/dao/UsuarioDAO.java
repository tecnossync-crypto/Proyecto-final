package dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import javax.swing.JOptionPane;

import conexion.ConexionBD;
import modelo.Usuario;

// PATRON DAO: aqui esta todo el SQL de la tabla usuarios
public class UsuarioDAO implements Dao<Usuario> {

    private Connection getConexion() throws SQLException {
        // se usa el Singleton para obtener la conexion
        return ConexionBD.getInstancia().getConexion();
    }

    private Usuario leerUsuario(ResultSet rs) throws SQLException {
        Usuario u = new Usuario();
        u.setId(rs.getInt("idUser"));
        u.setUserName(rs.getString("UserName"));
        u.setNombre(rs.getString("Nombre"));
        u.setApellido(rs.getString("Apellido"));
        u.setTelefono(rs.getString("Telefono"));
        u.setEmail(rs.getString("Email"));
        u.setPassword(rs.getString("Password"));
        return u;
    }

    // devuelve el usuario si el nombre de usuario y la contraseña son correctos, si no null
    public Usuario login(String userName, String password) {
        String sql = "SELECT * FROM usuarios WHERE UserName = ? AND Password = ?";
        try (PreparedStatement ps = getConexion().prepareStatement(sql)) {
            ps.setString(1, userName);
            ps.setString(2, password);
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    return leerUsuario(rs);
                }
            }
        } catch (SQLException e) {
            mostrarError(e);
        }
        return null;
    }

    public boolean existeUserName(String userName, int idIgnorar) {
        String sql = "SELECT idUser FROM usuarios WHERE UserName = ? AND idUser <> ?";
        try (PreparedStatement ps = getConexion().prepareStatement(sql)) {
            ps.setString(1, userName);
            ps.setInt(2, idIgnorar);
            try (ResultSet rs = ps.executeQuery()) {
                return rs.next();
            }
        } catch (SQLException e) {
            mostrarError(e);
        }
        return false;
    }

    @Override
    public List<Usuario> listar() {
        List<Usuario> lista = new ArrayList<>();
        String sql = "SELECT * FROM usuarios ORDER BY Nombre";
        try (PreparedStatement ps = getConexion().prepareStatement(sql);
                ResultSet rs = ps.executeQuery()) {
            while (rs.next()) {
                lista.add(leerUsuario(rs));
            }
        } catch (SQLException e) {
            mostrarError(e);
        }
        return lista;
    }

    @Override
    public boolean insertar(Usuario u) {
        String sql = "INSERT INTO usuarios (UserName, Nombre, Apellido, Telefono, Email, Password) VALUES (?, ?, ?, ?, ?, ?)";
        try (PreparedStatement ps = getConexion().prepareStatement(sql)) {
            ps.setString(1, u.getUserName());
            ps.setString(2, u.getNombre());
            ps.setString(3, u.getApellido());
            ps.setString(4, u.getTelefono());
            ps.setString(5, u.getEmail());
            ps.setString(6, u.getPassword());
            return ps.executeUpdate() > 0;
        } catch (SQLException e) {
            mostrarError(e);
        }
        return false;
    }

    @Override
    public boolean actualizar(Usuario u) {
        String sql = "UPDATE usuarios SET UserName = ?, Nombre = ?, Apellido = ?, Telefono = ?, Email = ?, Password = ? WHERE idUser = ?";
        try (PreparedStatement ps = getConexion().prepareStatement(sql)) {
            ps.setString(1, u.getUserName());
            ps.setString(2, u.getNombre());
            ps.setString(3, u.getApellido());
            ps.setString(4, u.getTelefono());
            ps.setString(5, u.getEmail());
            ps.setString(6, u.getPassword());
            ps.setInt(7, u.getId());
            return ps.executeUpdate() > 0;
        } catch (SQLException e) {
            mostrarError(e);
        }
        return false;
    }

    @Override
    public boolean eliminar(int id) {
        String sql = "DELETE FROM usuarios WHERE idUser = ?";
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
