package peluqueria.estructural;
import peluqueria.modelo.Servicio;
public abstract class ServicioDecorador implements Servicio {
    protected Servicio servicioEnvuelto;
    public ServicioDecorador(Servicio servicio) {
        this.servicioEnvuelto = servicio;
    }
}