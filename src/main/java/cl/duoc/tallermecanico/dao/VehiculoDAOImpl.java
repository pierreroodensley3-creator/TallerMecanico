package cl.duoc.tallermecanico.dao;

import cl.duoc.tallermecanico.model.Vehiculo;
import cl.duoc.tallermecanico.conexion.ConexionBD;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class VehiculoDAOImpl implements VehiculoDAO {
    @Override
    public List<Vehiculo> obtenerTodos() {
        List<Vehiculo> vehiculos = new ArrayList<>();

        String sql = "SELECT id_vehiculo, patente, marca, modelo, anio, id_cliente FROM vehiculo";

        try (Connection conexion = ConexionBD.getConnection();
             PreparedStatement ps = conexion.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {
                Vehiculo vehiculo = new Vehiculo(
                        rs.getString("patente"),
                        rs.getString("marca"),
                        rs.getString("modelo"),
                        rs.getInt("anio"),
                        rs.getInt("id_cliente")
                );

                vehiculo.setIdVehiculo(rs.getInt("id_vehiculo"));
                vehiculos.add(vehiculo);
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return vehiculos;
    }

    @Override
    public Vehiculo obtenerPorId(int id) {
        Vehiculo vehiculo = null;

        String sql = "SELECT id_vehiculo, patente, marca, modelo, anio, id_cliente FROM vehiculo WHERE id_vehiculo = ?";

        try (Connection conexion = ConexionBD.getConnection();
             PreparedStatement ps = conexion.prepareStatement(sql)) {

            ps.setInt(1, id);

            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    vehiculo = new Vehiculo(
                            rs.getString("patente"),
                            rs.getString("marca"),
                            rs.getString("modelo"),
                            rs.getInt("anio"),
                            rs.getInt("id_cliente")
                    );

                    vehiculo.setIdVehiculo(rs.getInt("id_vehiculo"));
                }
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return vehiculo;
    }

    @Override
    public boolean insertar(Vehiculo vehiculo) {
        String sql = "INSERT INTO vehiculo (patente, marca, modelo, anio, id_cliente) VALUES (?, ?, ?, ?, ?)";

        try (Connection conexion = ConexionBD.getConnection();
             PreparedStatement ps = conexion.prepareStatement(sql)) {

            ps.setString(1, vehiculo.getPatente());
            ps.setString(2, vehiculo.getMarca());
            ps.setString(3, vehiculo.getModelo());
            ps.setInt(4, vehiculo.getAnio());
            ps.setInt(5, vehiculo.getIdCliente());

            return ps.executeUpdate() > 0;

        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }

    @Override
    public boolean actualizar(Vehiculo vehiculo) {
        String sql = "UPDATE vehiculo SET patente = ?, marca = ?, modelo = ?, anio = ?, id_cliente = ? WHERE id_vehiculo = ?";

        try (Connection conexion = ConexionBD.getConnection();
             PreparedStatement ps = conexion.prepareStatement(sql)) {

            ps.setString(1, vehiculo.getPatente());
            ps.setString(2, vehiculo.getMarca());
            ps.setString(3, vehiculo.getModelo());
            ps.setInt(4, vehiculo.getAnio());
            ps.setInt(5, vehiculo.getIdCliente());
            ps.setInt(6, vehiculo.getIdVehiculo());

            return ps.executeUpdate() > 0;

        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }

    @Override
    public boolean eliminar(int id) {
        String sql = "DELETE FROM vehiculo WHERE id_vehiculo = ?";

        try (Connection conexion = ConexionBD.getConnection();
             PreparedStatement ps = conexion.prepareStatement(sql)) {

            ps.setInt(1, id);

            return ps.executeUpdate() > 0;

        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }
}
