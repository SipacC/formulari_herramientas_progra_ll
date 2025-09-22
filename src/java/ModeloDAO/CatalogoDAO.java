package ModeloDAO;

import ConexionDB.ConexionDB;
import Modelo.Catalogo;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;

public class CatalogoDAO {

    // Listar todas las marcas
    public List<Catalogo> listarMarcas() {
        List<Catalogo> lista = new ArrayList<>();
        String sql = "SELECT codigo_marca, marca FROM catalogo WHERE codigo = 1 ORDER BY marca";

        try (Connection con = ConexionDB.openConnection();
             PreparedStatement ps = con.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {
                Catalogo c = new Catalogo();
                c.setCodigoMarca(rs.getInt("codigo_marca"));
                c.setMarca(rs.getString("marca"));
                lista.add(c);
            }
        } catch (Exception e) {
            System.err.println("Error al listar marcas: " + e.getMessage());
        }
        return lista;
    }

    // Listar líneas por marca
    public List<Catalogo> listarLineasPorMarca(int codigoMarca) {
        List<Catalogo> lista = new ArrayList<>();
        String sql = "SELECT linea FROM catalogo WHERE codigo = 2 AND codigo_linea = ? ORDER BY linea";

        try (Connection con = ConexionDB.openConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, codigoMarca);
            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) {
                    Catalogo c = new Catalogo();
                    c.setLinea(rs.getString("linea"));
                    lista.add(c);
                }
            }
        } catch (Exception e) {
            System.err.println("Error al listar líneas: " + e.getMessage());
        }
        return lista;
    }

    // Listar modelos (años)
    public List<Catalogo> listarModelos() {
        List<Catalogo> lista = new ArrayList<>();
        String sql = "SELECT modelo FROM catalogo WHERE codigo = 3 ORDER BY modelo";

        try (Connection con = ConexionDB.openConnection();
             PreparedStatement ps = con.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {
                Catalogo c = new Catalogo();
                c.setModelo(rs.getString("modelo"));
                lista.add(c);
            }
        } catch (Exception e) {
            System.err.println("Error al listar modelos: " + e.getMessage());
        }
        return lista;
    }

    // Listar series
    public List<Catalogo> listarSeries() {
        List<Catalogo> lista = new ArrayList<>();
        String sql = "SELECT serie FROM catalogo WHERE codigo = 4 ORDER BY serie";

        try (Connection con = ConexionDB.openConnection();
             PreparedStatement ps = con.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {
                Catalogo c = new Catalogo();
                c.setSerie(rs.getString("serie"));
                lista.add(c);
            }
        } catch (Exception e) {
            System.err.println("Error al listar series: " + e.getMessage());
        }
        return lista;
    }
}
