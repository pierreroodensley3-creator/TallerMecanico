package cl.duoc.tallermecanico.dao;

import cl.duoc.tallermecanico.model.DetalleOrden;
import java.util.List;

public interface DetalleOrdenDAO {
    List<DetalleOrden> obtenerTodos();
    DetalleOrden obtenerPorId(int id);
    boolean insertar(DetalleOrden detalle);
    boolean actualizar(DetalleOrden detalle);
    boolean eliminar(int id);
}
