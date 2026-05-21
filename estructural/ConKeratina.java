package peluqueria.estructural;
import peluqueria.modelo.Servicio;
public class ConKeratina extends ServicioDecorador {
    public ConKeratina(Servicio servicio) { super(servicio); }
    public String getNombre() {
        return servicioEnvuelto.getNombre() + " + Keratina";
    }
    public double getPrecio() {
        return servicioEnvuelto.getPrecio() + 40.0;
    }
}