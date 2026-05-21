package peluqueria.comportamiento;
import peluqueria.modelo.Cita;
public interface ObservadorCita {
    void notificar(Cita cita);
}