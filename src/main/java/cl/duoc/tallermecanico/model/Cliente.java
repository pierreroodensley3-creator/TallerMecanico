package cl.duoc.tallermecanico.model;

public class Cliente extends Persona {

    private int idCliente;
    private String telefono;
    private String correo;

    public Cliente(String nombre, String apellido, String telefono, String correo) {
        super(nombre, apellido);
        this.telefono = telefono;
        this.correo = correo;
    }

    public int getIdCliente() {
        return idCliente;
    }

    public void setIdCliente(int idCliente) {
        this.idCliente = idCliente;
    }

    public String getTelefono() {
        return telefono;
    }

    public void setTelefono(String telefono) {
        this.telefono = telefono;
    }

    public String getCorreo() {
        return correo;
    }

    public void setCorreo(String correo) {
        this.correo = correo;
    }

    @Override
    public String obtenerTipo() {
        return "Cliente";
    }
}