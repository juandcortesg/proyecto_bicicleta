package repository;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

import db.Conexion;
import model.Bicicleta;

public class BicicletaRepository {

    public void insertarBicicleta(Bicicleta bicicleta) {
        String sql = "INSERT INTO bicicleta (nombre, tipo, marca, precio, cantidad) VALUES (?, ?, ?, ?, ?)";
        try (Connection conn = Conexion.getConnection();
            PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, bicicleta.getNombre());
            ps.setString(2, bicicleta.getTipo());
            ps.setString(3, bicicleta.getMarca());
            ps.setDouble(4, bicicleta.getPrecio());
            ps.setInt(5, bicicleta.getCantidad());
            ps.execute();
            System.out.println("Bicicleta agregada correctamente.");

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public List<Bicicleta> obtenerBicicletas() {
        List<Bicicleta> lista = new ArrayList<>();
        String sql = "SELECT * FROM bicicleta";
        try (Connection conn = Conexion.getConnection();
            Statement st = conn.createStatement();
            ResultSet rs = st.executeQuery(sql)) {

            while (rs.next()) {
                Bicicleta b = new Bicicleta(
                        rs.getInt("id"),
                        rs.getString("nombre"),
                        rs.getString("tipo"),
                        rs.getString("marca"),
                        rs.getDouble("precio"),
                        rs.getInt("cantidad")
                );
                lista.add(b);
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
        return lista;
    }

    public Bicicleta buscarPorNombre(String nombreBuscado) {
        String sql = "SELECT * FROM bicicleta WHERE nombre = ?";
        try (Connection conn = Conexion.getConnection();
            PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, nombreBuscado);
            ResultSet rs = ps.executeQuery();

            if (rs.next()) {
                return new Bicicleta(
                        rs.getInt("id"),
                        rs.getString("nombre"),
                        rs.getString("tipo"),
                        rs.getString("marca"),
                        rs.getDouble("precio"),
                        rs.getInt("cantidad")
                );
            } else {
                System.out.println("No se encontró una bicicleta con ese nombre.");
                return null;
            }

        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }

    public boolean actualizarMarca(int id, String nuevaMarca) {
        String sql = "UPDATE bicicleta SET marca = ? WHERE id = ?";
        try (Connection conn = Conexion.getConnection();
            PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, nuevaMarca);
            ps.setInt(2, id);
            int filas = ps.executeUpdate();
            return filas > 0;

        } catch (Exception e) {
            e.printStackTrace();
            return false;
        }
    }

    public boolean registrarVenta(String nombre, int cantidadVendida) {
        Bicicleta bici = buscarPorNombre(nombre);
        if (bici == null) return false;

        if (bici.getCantidad() < cantidadVendida) {
            System.out.println("No hay suficiente stock para realizar la venta.");
            return false;
        }

        int nuevoStock = bici.getCantidad() - cantidadVendida;
        String sql = "UPDATE bicicleta SET cantidad = ? WHERE id = ?";
        try (Connection conn = Conexion.getConnection();
            PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setInt(1, nuevoStock);
            ps.setInt(2, bici.getId());
            int filas = ps.executeUpdate();
            return filas > 0;

        } catch (Exception e) {
            e.printStackTrace();
            return false;
        }
    }
}
