package cl.duoc.tallermecanico.config;

import cl.duoc.tallermecanico.dao.*;
import cl.duoc.tallermecanico.repository.TallerRepository;

public class DAOFactory {

    public static TallerRepository crearRepository() {

        return new TallerRepository(
                new ClienteDAOImpl(),
                new VehiculoDAOImpl(),
                new ServicioDAOImpl(),
                new OrdenTrabajoDAOImpl(),
                new DetalleOrdenDAOImpl()
        );
    }
}
