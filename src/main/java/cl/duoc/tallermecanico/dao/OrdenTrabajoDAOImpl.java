package cl.duoc.tallermecanico.dao;

import cl.duoc.tallermecanico.model.OrdenTrabajo;
import cl.duoc.tallermecanico.conexion.ConexionBD;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;
public class OrdenTrabajoDAOImpl implements OrdenTrabajoDAO {
    @Override
    public List<OrdenTrabajo> obtenerTodos() {
        List<OrdenTrabajo> ordenes = new ArrayList<>();

        String sql = "SELECT id_orden, id_vehiculo, fecha_ingreso, fecha_entrega, estado, observaciones FROM orden_trabajo";

        try (Connection conexion = ConexionBD.getConnection();
             PreparedStatement ps = conexion.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {
                java.sql.Date fechaEntrega = rs.getDate("fecha_entrega");

                OrdenTrabajo orden = new OrdenTrabajo(
                        rs.getInt("id_vehiculo"),
                        rs.getDate("fecha_ingreso").toLocalDate(),
                        fechaEntrega != null ? fechaEntrega.toLocalDate() : null,
                        rs.getString("estado"),
                        rs.getString("observaciones")
                );

                orden.setIdOrden(rs.getInt("id_orden"));
                ordenes.add(orden);
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return ordenes;
    }

    @Override
    public OrdenTrabajo obtenerPorId(int id) {
        OrdenTrabajo orden = null;

        String sql = "SELECT id_orden, id_vehiculo, fecha_ingreso, fecha_entrega, estado, observaciones FROM orden_trabajo WHERE id_orden = ?";

        try (Connection conexion = ConexionBD.getConnection();
             PreparedStatement ps = conexion.prepareStatement(sql)) {

            ps.setInt(1, id);

            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    java.sql.Date fechaEntrega = rs.getDate("fecha_entrega");

                    orden = new OrdenTrabajo(
                            rs.getInt("id_vehiculo"),
                            rs.getDate("fecha_ingreso").toLocalDate(),
                            fechaEntrega != null ? fechaEntrega.toLocalDate() : null,
                            rs.getString("estado"),
                            rs.getString("observaciones")
                    );

                    orden.setIdOrden(rs.getInt("id_orden"));
                }
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return orden;
    }

    @Override
    public boolean insertar(OrdenTrabajo orden) {
        String sql = "INSERT INTO orden_trabajo (id_vehiculo, fecha_ingreso, fecha_entrega, estado, observaciones) VALUES (?, ?, ?, ?, ?)";

        try (Connection conexion = ConexionBD.getConnection();
             PreparedStatement ps = conexion.prepareStatement(sql)) {

            ps.setInt(1, orden.getIdVehiculo());
            ps.setDate(2, java.sql.Date.valueOf(orden.getFechaIngreso()));

            if (orden.getFechaEntrega() != null) {
                ps.setDate(3, java.sql.Date.valueOf(orden.getFechaEntrega()));
            } else {
                ps.setNull(3, java.sql.Types.DATE);
            }

            ps.setString(4, orden.getEstado());
            ps.setString(5, orden.getObservaciones());

            return ps.executeUpdate() > 0;

        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }

    @Override
    public boolean actualizar(OrdenTrabajo orden) {
        String sql = "UPDATE orden_trabajo SET id_vehiculo = ?, fecha_ingreso = ?, fecha_entrega = ?, estado = ?, observaciones = ? WHERE id_orden = ?";

        try (Connection conexion = ConexionBD.getConnection();
             PreparedStatement ps = conexion.prepareStatement(sql)) {

            ps.setInt(1, orden.getIdVehiculo());
            ps.setDate(2, java.sql.Date.valueOf(orden.getFechaIngreso()));

            if (orden.getFechaEntrega() != null) {
                ps.setDate(3, java.sql.Date.valueOf(orden.getFechaEntrega()));
            } else {
                ps.setNull(3, java.sql.Types.DATE);
            }

            ps.setString(4, orden.getEstado());
            ps.setString(5, orden.getObservaciones());
            ps.setInt(6, orden.getIdOrden());

            return ps.executeUpdate() > 0;

        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }

    @Override
    public boolean eliminar(int id) {
        String sql = "DELETE FROM orden_trabajo WHERE id_orden = ?";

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
