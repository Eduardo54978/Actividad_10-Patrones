package peluqueria.comportamiento;
import peluqueria.modelo.Cita;
public class NotificadorCliente implements ObservadorCita {
    public void notificar(Cita cita) {
        System.out.println("  [SMS -> Cliente] Hola " + cita.getCliente() +
            ", tu cita (" + cita.getServicio().getNombre() +
            ") a las " + cita.getHora() + " esta confirmada!");
    }
}