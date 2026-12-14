package cl.duoc.tallermecanico.dao;

import cl.duoc.tallermecanico.model.OrdenTrabajo;
import java.util.List;

public interface OrdenTrabajoDAO {
    List<OrdenTrabajo> obtenerTodos();
    OrdenTrabajo obtenerPorId(int id);
    boolean insertar(OrdenTrabajo orden);
    boolean actualizar(OrdenTrabajo orden);
    boolean eliminar(int id);
}
