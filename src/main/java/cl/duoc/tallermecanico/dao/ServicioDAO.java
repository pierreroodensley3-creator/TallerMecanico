package cl.duoc.tallermecanico.dao;

import cl.duoc.tallermecanico.model.Servicio;
import java.util.List;

public interface ServicioDAO {
    List<Servicio> obtenerTodos();
    Servicio obtenerPorId(int id);
    boolean insertar(Servicio servicio);
    boolean actualizar(Servicio servicio);
    boolean eliminar(int id);
}
