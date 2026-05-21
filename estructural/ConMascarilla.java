package peluqueria.estructural;
import peluqueria.modelo.Servicio;
public class ConMascarilla extends ServicioDecorador {
    public ConMascarilla(Servicio servicio) { super(servicio); }
    public String getNombre() {
        return servicioEnvuelto.getNombre() + " + Mascarilla";
    }
    public double getPrecio() {
        return servicioEnvuelto.getPrecio() + 15.0;
    }
}