package ModeloDAO;

import ConexionDB.ConexionDB;
import Modelo.Vehiculo;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

public class VehiculoDAO {

    public List<Vehiculo> listar() {
        List<Vehiculo> lista = new ArrayList<>();
        String sql = "SELECT id_vehiculo, linea, marca, modelo, serie, propietario, fecha_creacion FROM vehiculos ORDER BY fecha_creacion DESC";

        try (Connection con = ConexionDB.openConnection();
            PreparedStatement ps = con.prepareStatement(sql);
            ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {
                Vehiculo v = new Vehiculo();
                v.setIdVehiculo(rs.getInt("id_vehiculo"));
                v.setLinea(rs.getString("linea"));
                v.setMarca(rs.getString("marca"));
                v.setModelo(rs.getString("modelo"));
                v.setSerie(rs.getString("serie"));
                v.setPropietario(rs.getString("propietario"));
                v.setFechaCreacion(rs.getTimestamp("fecha_creacion"));
                lista.add(v);
            }

        } catch (Exception e) {
            System.err.println("Error al listar todos los vehículos: " + e.getMessage());
        }
        return lista;
    }

    // Insertar nuevo vehículo
    public boolean agregar(Vehiculo v) {
        String sql = "INSERT INTO vehiculos (linea, marca, modelo, serie, propietario) VALUES (?, ?, ?, ?, ?)";

        try (Connection con = ConexionDB.openConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, v.getLinea());
            ps.setString(2, v.getMarca());
            ps.setString(3, v.getModelo());
            ps.setString(4, v.getSerie());
            ps.setString(5, v.getPropietario());

            int rows = ps.executeUpdate();
            return rows > 0;

        } catch (SQLException e) {
            System.err.println("Error al agregar vehículo: " + e.getMessage());
            return false;
        }
    }

    public boolean edit(Vehiculo v) {
        try (Connection con = ConexionDB.openConnection()) {

            Map<String, Object> campos = new LinkedHashMap<>();
            campos.put("linea", v.getLinea());
            campos.put("marca", v.getMarca());
            campos.put("modelo", v.getModelo());
            campos.put("serie", v.getSerie());
            campos.put("propietario", v.getPropietario());

            StringBuilder sql = new StringBuilder("UPDATE vehiculos SET ");
            List<Object> params = new ArrayList<>();

            for (Map.Entry<String, Object> entry : campos.entrySet()) {
                Object valor = entry.getValue();
                if (valor != null && !valor.toString().trim().isEmpty()) {
                    sql.append(entry.getKey()).append(" = ?, ");
                    params.add(valor);
                }
            }

            if (params.isEmpty()) {
                return false; // nada que actualizar
            }

            sql.setLength(sql.length() - 2); // quitar última coma
            sql.append(" WHERE id_vehiculo = ?");
            params.add(v.getIdVehiculo());

            try (PreparedStatement ps = con.prepareStatement(sql.toString())) {
                for (int i = 0; i < params.size(); i++) {
                    ps.setObject(i + 1, params.get(i));
                }
                return ps.executeUpdate() > 0;
            }

        } catch (Exception e) {
            System.err.println("❌ Error en editar vehículo: " + e.getMessage());
            return false;
        }
    }

    public Vehiculo buscarPorId(int id) {
        String sql = "SELECT id_vehiculo, linea, marca, modelo, serie, propietario, fecha_creacion " +
                    "FROM vehiculos WHERE id_vehiculo = ?";
        Vehiculo v = null;

        try (Connection con = ConexionDB.openConnection();
            PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, id);
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    v = new Vehiculo();
                    v.setIdVehiculo(rs.getInt("id_vehiculo"));
                    v.setLinea(rs.getString("linea"));
                    v.setMarca(rs.getString("marca"));
                    v.setModelo(rs.getString("modelo"));
                    v.setSerie(rs.getString("serie"));
                    v.setPropietario(rs.getString("propietario"));
                    v.setFechaCreacion(rs.getTimestamp("fecha_creacion"));
                }
            }
        } catch (Exception e) {
            System.err.println("❌ Error en buscarPorId: " + e.getMessage());
        }
        return v;
    }


    public boolean eliminar(int idVehiculo) {
        String sql = "DELETE FROM vehiculos WHERE id_vehiculo = ?";

        try (Connection con = ConexionDB.openConnection();
            PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, idVehiculo);
            int rows = ps.executeUpdate();
            return rows > 0; // true si eliminó al menos un registro

        } catch (SQLException e) {
            System.err.println("❌ Error al eliminar vehículo: " + e.getMessage());
            return false;
        }
    }

}
