package cl.duoc.tallermecanico.dao;

import cl.duoc.tallermecanico.model.Servicio;
import cl.duoc.tallermecanico.conexion.ConexionBD;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;
public class ServicioDAOImpl implements ServicioDAO {
    @Override
    public List<Servicio> obtenerTodos() {
        List<Servicio> servicios = new ArrayList<>();

        String sql = "SELECT id_servicio, nombre, descripcion, precio FROM servicio";

        try (Connection conexion = ConexionBD.getConnection();
             PreparedStatement ps = conexion.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {
                Servicio servicio = new Servicio(
                        rs.getString("nombre"),
                        rs.getString("descripcion"),
                        rs.getDouble("precio")
                );

                servicio.setIdServicio(rs.getInt("id_servicio"));
                servicios.add(servicio);
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return servicios;
    }

    @Override
    public Servicio obtenerPorId(int id) {
        Servicio servicio = null;

        String sql = "SELECT id_servicio, nombre, descripcion, precio FROM servicio WHERE id_servicio = ?";

        try (Connection conexion = ConexionBD.getConnection();
             PreparedStatement ps = conexion.prepareStatement(sql)) {

            ps.setInt(1, id);

            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    servicio = new Servicio(
                            rs.getString("nombre"),
                            rs.getString("descripcion"),
                            rs.getDouble("precio")
                    );

                    servicio.setIdServicio(rs.getInt("id_servicio"));
                }
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return servicio;
    }

    @Override
    public boolean insertar(Servicio servicio) {
        String sql = "INSERT INTO servicio (nombre, descripcion, precio) VALUES (?, ?, ?)";

        try (Connection conexion = ConexionBD.getConnection();
             PreparedStatement ps = conexion.prepareStatement(sql)) {

            ps.setString(1, servicio.getNombre());
            ps.setString(2, servicio.getDescripcion());
            ps.setDouble(3, servicio.getPrecio());

            return ps.executeUpdate() > 0;

        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }

    @Override
    public boolean actualizar(Servicio servicio) {
        String sql = "UPDATE servicio SET nombre = ?, descripcion = ?, precio = ? WHERE id_servicio = ?";

        try (Connection conexion = ConexionBD.getConnection();
             PreparedStatement ps = conexion.prepareStatement(sql)) {

            ps.setString(1, servicio.getNombre());
            ps.setString(2, servicio.getDescripcion());
            ps.setDouble(3, servicio.getPrecio());
            ps.setInt(4, servicio.getIdServicio());

            return ps.executeUpdate() > 0;

        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }

    @Override
    public boolean eliminar(int id) {
        String sql = "DELETE FROM servicio WHERE id_servicio = ?";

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