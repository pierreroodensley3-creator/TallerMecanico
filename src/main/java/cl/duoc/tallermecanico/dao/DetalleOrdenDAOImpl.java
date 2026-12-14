package cl.duoc.tallermecanico.dao;

import cl.duoc.tallermecanico.model.DetalleOrden;
import cl.duoc.tallermecanico.conexion.ConexionBD;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class DetalleOrdenDAOImpl implements DetalleOrdenDAO {
    @Override
    public List<DetalleOrden> obtenerTodos() {
        List<DetalleOrden> detalles = new ArrayList<>();

        String sql = "SELECT id_detalle, id_orden, id_servicio, cantidad, precio_aplicado FROM detalle_orden";

        try (Connection conexion = ConexionBD.getConnection();
             PreparedStatement ps = conexion.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {
                DetalleOrden detalle = new DetalleOrden(
                        rs.getInt("id_orden"),
                        rs.getInt("id_servicio"),
                        rs.getInt("cantidad"),
                        rs.getDouble("precio_aplicado")
                );

                detalle.setIdDetalle(rs.getInt("id_detalle"));
                detalles.add(detalle);
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return detalles;
    }

    @Override
    public DetalleOrden obtenerPorId(int id) {
        DetalleOrden detalle = null;

        String sql = "SELECT id_detalle, id_orden, id_servicio, cantidad, precio_aplicado FROM detalle_orden WHERE id_detalle = ?";

        try (Connection conexion = ConexionBD.getConnection();
             PreparedStatement ps = conexion.prepareStatement(sql)) {

            ps.setInt(1, id);

            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    detalle = new DetalleOrden(
                            rs.getInt("id_orden"),
                            rs.getInt("id_servicio"),
                            rs.getInt("cantidad"),
                            rs.getDouble("precio_aplicado")
                    );

                    detalle.setIdDetalle(rs.getInt("id_detalle"));
                }
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return detalle;
    }

    @Override
    public boolean insertar(DetalleOrden detalle) {
        String sql = "INSERT INTO detalle_orden (id_orden, id_servicio, cantidad, precio_aplicado) VALUES (?, ?, ?, ?)";

        try (Connection conexion = ConexionBD.getConnection();
             PreparedStatement ps = conexion.prepareStatement(sql)) {

            ps.setInt(1, detalle.getIdOrden());
            ps.setInt(2, detalle.getIdServicio());
            ps.setInt(3, detalle.getCantidad());
            ps.setDouble(4, detalle.getPrecioAplicado());

            return ps.executeUpdate() > 0;

        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }

    @Override
    public boolean actualizar(DetalleOrden detalle) {
        String sql = "UPDATE detalle_orden SET id_orden = ?, id_servicio = ?, cantidad = ?, precio_aplicado = ? WHERE id_detalle = ?";

        try (Connection conexion = ConexionBD.getConnection();
             PreparedStatement ps = conexion.prepareStatement(sql)) {

            ps.setInt(1, detalle.getIdOrden());
            ps.setInt(2, detalle.getIdServicio());
            ps.setInt(3, detalle.getCantidad());
            ps.setDouble(4, detalle.getPrecioAplicado());
            ps.setInt(5, detalle.getIdDetalle());

            return ps.executeUpdate() > 0;

        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }

    @Override
    public boolean eliminar(int id) {
        String sql = "DELETE FROM detalle_orden WHERE id_detalle = ?";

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
