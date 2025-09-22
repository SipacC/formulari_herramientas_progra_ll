package ModeloDAO;

import ConexionDB.ConexionDB;
import Modelo.Usuario;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class UsuarioDAO {

    // Insertar usuario
    public boolean insertar(Usuario usuario) {
        String sql = "INSERT INTO usuarios (nombre, apellido, dpi, contrasena, rol) VALUES (?, ?, ?, ?, ?)";
        try (Connection con = ConexionDB.openConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, usuario.getNombre());
            ps.setString(2, usuario.getApellido());
            ps.setString(3, usuario.getDpi());
            ps.setString(4, usuario.getContrasena());
            ps.setString(5, usuario.getRol());
            ps.executeUpdate();
            return true;

        } catch (SQLException e) {
            System.err.println("Error al insertar usuario: " + e.getMessage());
            return false;
        }
    }

    // Actualizar usuario
    public boolean actualizar(Usuario usuario) {
        String sql = "UPDATE usuarios SET nombre=?, apellido=?, dpi=?, contrasena=?, rol=?, fecha_modificacion=NOW() WHERE id_usuario=?";
        try (Connection con = ConexionDB.openConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, usuario.getNombre());
            ps.setString(2, usuario.getApellido());
            ps.setString(3, usuario.getDpi());
            ps.setString(4, usuario.getContrasena());
            ps.setString(5, usuario.getRol());
            ps.setInt(6, usuario.getIdUsuario());
            ps.executeUpdate();
            return true;

        } catch (SQLException e) {
            System.err.println("Error al actualizar usuario: " + e.getMessage());
            return false;
        }
    }

    // Eliminar usuario
    public boolean eliminar(int idUsuario) {
        String sql = "DELETE FROM usuarios WHERE id_usuario=?";
        try (Connection con = ConexionDB.openConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, idUsuario);
            ps.executeUpdate();
            return true;

        } catch (SQLException e) {
            System.err.println("Error al eliminar usuario: " + e.getMessage());
            return false;
        }
    }

    // Obtener usuario por ID
    public Usuario obtenerPorId(int idUsuario) {
        String sql = "SELECT * FROM usuarios WHERE id_usuario=?";
        try (Connection con = ConexionDB.openConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, idUsuario);
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    return mapUsuario(rs);
                }
            }

        } catch (SQLException e) {
            System.err.println("Error al obtener usuario: " + e.getMessage());
        }
        return null;
    }

    // Listar todos los usuarios
    public List<Usuario> listar() {
        List<Usuario> lista = new ArrayList<>();
        String sql = "SELECT * FROM usuarios ORDER BY id_usuario";
        try (Connection con = ConexionDB.openConnection();
             PreparedStatement ps = con.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {
                lista.add(mapUsuario(rs));
            }

        } catch (SQLException e) {
            System.err.println("Error al listar usuarios: " + e.getMessage());
        }
        return lista;
    }

    // Validar login con nombre y contraseña
public Usuario login(String nombre, String contrasena) {
    String sql = "SELECT * FROM usuarios WHERE nombre=? AND contrasena=?";
    try (Connection con = ConexionDB.openConnection();
         PreparedStatement ps = con.prepareStatement(sql)) {

        ps.setString(1, nombre);
        ps.setString(2, contrasena);
        try (ResultSet rs = ps.executeQuery()) {
            if (rs.next()) {
                return mapUsuario(rs);
            }
        }

    } catch (SQLException e) {
        System.err.println("Error al validar login: " + e.getMessage());
    }
    return null;
}


    // Mapear ResultSet a Usuario
    private Usuario mapUsuario(ResultSet rs) throws SQLException {
        Usuario u = new Usuario();
        u.setIdUsuario(rs.getInt("id_usuario"));
        u.setNombre(rs.getString("nombre"));
        u.setApellido(rs.getString("apellido"));
        u.setDpi(rs.getString("dpi"));
        u.setFechaCreacion(rs.getTimestamp("fecha_creacion"));
        u.setFechaModificacion(rs.getTimestamp("fecha_modificacion"));
        u.setContrasena(rs.getString("contrasena"));
        u.setRol(rs.getString("rol"));
        return u;
    }
}

