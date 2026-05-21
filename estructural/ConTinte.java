package peluqueria.estructural;
import peluqueria.modelo.Servicio;
public class ConTinte extends ServicioDecorador {
    public ConTinte(Servicio servicio) { super(servicio); }
    public String getNombre() {
        return servicioEnvuelto.getNombre() + " + Tinte";
    }
    public double getPrecio() {
        return servicioEnvuelto.getPrecio() + 25.0;
    }
}