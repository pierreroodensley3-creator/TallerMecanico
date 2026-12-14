package cl.duoc.tallermecanico.dao;

import cl.duoc.tallermecanico.model.Vehiculo;
import java.util.List;

public interface VehiculoDAO {
    List<Vehiculo> obtenerTodos();
    Vehiculo obtenerPorId(int id);
    boolean insertar(Vehiculo vehiculo);
    boolean actualizar(Vehiculo vehiculo);
    boolean eliminar(int id);
}
