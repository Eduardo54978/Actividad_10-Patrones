package peluqueria.comportamiento;
import peluqueria.modelo.Cita;
public class NotificadorEstilista implements ObservadorCita {
    private String nombreEstilista;
    public NotificadorEstilista(String nombre) {
        this.nombreEstilista = nombre;
    }
    public void notificar(Cita cita) {
        System.out.println("  [AVISO -> " + nombreEstilista + "] " +
            "Nuevo cliente: " + cita.getCliente() +
            " a las " + cita.getHora());
    }
}