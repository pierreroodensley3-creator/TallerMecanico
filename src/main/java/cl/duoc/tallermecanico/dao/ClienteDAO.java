package cl.duoc.tallermecanico.dao;

import cl.duoc.tallermecanico.model.Cliente;
import java.util.List;

    public interface ClienteDAO {
        List<Cliente> obtenerTodos();
        Cliente obtenerPorId(int id);
        boolean insertar(Cliente cliente);
        boolean actualizar(Cliente cliente);
        boolean eliminar(int id);
    }

