package cl.duoc.tallermecanico.repository;

import cl.duoc.tallermecanico.dao.ClienteDAO;
import cl.duoc.tallermecanico.dao.VehiculoDAO;
import cl.duoc.tallermecanico.dao.ServicioDAO;
import cl.duoc.tallermecanico.dao.OrdenTrabajoDAO;
import cl.duoc.tallermecanico.dao.DetalleOrdenDAO;
import cl.duoc.tallermecanico.model.Cliente;
import java.util.List;
import cl.duoc.tallermecanico.model.Vehiculo;
import cl.duoc.tallermecanico.model.Servicio;
import cl.duoc.tallermecanico.model.OrdenTrabajo;
import cl.duoc.tallermecanico.model.DetalleOrden;

public class TallerRepository {
    private final ClienteDAO clienteDAO;
    private final VehiculoDAO vehiculoDAO;
    private final ServicioDAO servicioDAO;
    private final OrdenTrabajoDAO ordenTrabajoDAO;
    private final DetalleOrdenDAO detalleOrdenDAO;

    public TallerRepository(ClienteDAO clienteDAO, VehiculoDAO vehiculoDAO, ServicioDAO servicioDAO, OrdenTrabajoDAO ordenTrabajoDAO, DetalleOrdenDAO detalleOrdenDAO) {
        this.clienteDAO = clienteDAO;
        this.vehiculoDAO = vehiculoDAO;
        this.servicioDAO = servicioDAO;
        this.ordenTrabajoDAO = ordenTrabajoDAO;
        this.detalleOrdenDAO = detalleOrdenDAO;

    }
    public Cliente obtenerClientePorId(int id) {
        return clienteDAO.obtenerPorId(id);
    }

    public Vehiculo obtenerVehiculoPorId(int id) {
        return vehiculoDAO.obtenerPorId(id);
    }

    public Servicio obtenerServicioPorId(int id) {
        return servicioDAO.obtenerPorId(id);
    }

    public OrdenTrabajo obtenerOrdenPorId(int id) {
        return ordenTrabajoDAO.obtenerPorId(id);
    }

    public DetalleOrden obtenerDetallePorId(int id) {
        return detalleOrdenDAO.obtenerPorId(id);
    }
    public List<Cliente> obtenerClientes() {
        return clienteDAO.obtenerTodos();
    }

    public boolean insertarCliente(Cliente cliente) {
        return clienteDAO.insertar(cliente);
    }

    public boolean actualizarCliente(Cliente cliente) {
        return clienteDAO.actualizar(cliente);
    }

    public boolean eliminarCliente(int id) {
        return clienteDAO.eliminar(id);
    }

    public boolean insertarVehiculo(Vehiculo vehiculo) {
        return vehiculoDAO.insertar(vehiculo);
    }

    public boolean actualizarVehiculo(Vehiculo vehiculo) {
        return vehiculoDAO.actualizar(vehiculo);
    }

    public boolean eliminarVehiculo(int id) {
        return vehiculoDAO.eliminar(id);
    }

    public List<Vehiculo> obtenerVehiculos() {
        return vehiculoDAO.obtenerTodos();
    }

    public boolean insertarServicio(Servicio servicio) {
        return servicioDAO.insertar(servicio);
    }

    public boolean actualizarServicio(Servicio servicio) {
        return servicioDAO.actualizar(servicio);
    }

    public boolean eliminarServicio(int id) {
        return servicioDAO.eliminar(id);
    }

    public List<Servicio> obtenerServicios() {
        return servicioDAO.obtenerTodos();
    }

    public boolean insertarOrden(OrdenTrabajo orden) {
        return ordenTrabajoDAO.insertar(orden);
    }

    public boolean actualizarOrden(OrdenTrabajo orden) {
        return ordenTrabajoDAO.actualizar(orden);
    }

    public boolean eliminarOrden(int id) {
        return ordenTrabajoDAO.eliminar(id);
    }

    public List<OrdenTrabajo> obtenerOrdenes() {
        return ordenTrabajoDAO.obtenerTodos();
    }

    public boolean insertarDetalle(DetalleOrden detalle) {
        return detalleOrdenDAO.insertar(detalle);
    }

    public boolean actualizarDetalle(DetalleOrden detalle) {
        return detalleOrdenDAO.actualizar(detalle);
    }

    public boolean eliminarDetalle(int id) {
        return detalleOrdenDAO.eliminar(id);
    }

    public List<DetalleOrden> obtenerDetalles() {
        return detalleOrdenDAO.obtenerTodos();
    }

}
