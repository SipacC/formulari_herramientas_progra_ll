package ModeloDAO;

import ConexionDB.ConexionDB;
import Modelo.Bitacora;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class BitacoraDAO {

    // Registrar acción con módulo
    public void registrarAccion(int idUsuario, String accion, String modulo) {
        String sql = "INSERT INTO bitacora (id_usuario, accion, modulo) VALUES (?, ?, ?)";
        try (Connection con = ConexionDB.openConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, idUsuario);
            ps.setString(2, accion);
            ps.setString(3, modulo);
            ps.executeUpdate();

        } catch (SQLException e) {
            System.err.println("Error al registrar en bitácora: " + e.getMessage());
        }
    }

    // Listar todo
    public List<Bitacora> listar() {
        List<Bitacora> lista = new ArrayList<>();
        String sql = "SELECT * FROM bitacora ORDER BY fecha_accion DESC";

        try (Connection con = ConexionDB.openConnection();
             PreparedStatement ps = con.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {
                Bitacora b = new Bitacora();
                b.setIdBitacora(rs.getInt("id_bitacora"));
                b.setIdUsuario(rs.getInt("id_usuario"));
                b.setAccion(rs.getString("accion"));
                b.setModulo(rs.getString("modulo"));
                b.setFechaAccion(rs.getTimestamp("fecha_accion"));
                lista.add(b);
            }

        } catch (SQLException e) {
            System.err.println("Error al listar bitácora: " + e.getMessage());
        }
        return lista;
    }

    // Listar por usuario
    public List<Bitacora> listarPorUsuario(int idUsuario) {
        List<Bitacora> lista = new ArrayList<>();
        String sql = "SELECT * FROM bitacora WHERE id_usuario = ? ORDER BY fecha_accion DESC";

        try (Connection con = ConexionDB.openConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, idUsuario);

            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) {
                    Bitacora b = new Bitacora();
                    b.setIdBitacora(rs.getInt("id_bitacora"));
                    b.setIdUsuario(rs.getInt("id_usuario"));
                    b.setAccion(rs.getString("accion"));
                    b.setModulo(rs.getString("modulo"));
                    b.setFechaAccion(rs.getTimestamp("fecha_accion"));
                    lista.add(b);
                }
            }

        } catch (SQLException e) {
            System.err.println("Error al listar bitácora por usuario: " + e.getMessage());
        }
        return lista;
    }
}
