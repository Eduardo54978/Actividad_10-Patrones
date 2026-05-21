package peluqueria.creacional;
import peluqueria.modelo.Cita;
import peluqueria.comportamiento.ObservadorCita;
import java.util.ArrayList;
import java.util.List;
public class GestorCitas {
    private static GestorCitas instancia;
    private List<Cita> citas = new ArrayList<>();
    private List<ObservadorCita> observadores = new ArrayList<>();
    private GestorCitas() {}
    public static GestorCitas getInstance() {
        if (instancia == null) {
            instancia = new GestorCitas();
        }
        return instancia;
    }
    public void agregarObservador(ObservadorCita obs) {
        observadores.add(obs);
    }
    public void agendarCita(Cita cita) {
        citas.add(cita);
        System.out.println("\n[OK] Cita agendada para: " + cita.getCliente());
        for (ObservadorCita obs : observadores) {
            obs.notificar(cita);
        }
    }
    public void mostrarCitas() {
        System.out.println("\n CITAS DEL DIA ");
        if (citas.isEmpty()) {
            System.out.println("  (Sin citas agendadas)");
        } else {
            for (Cita c : citas) {
                System.out.printf("  %-15s | %s | %-35s | $%.1f%n",
                    c.getCliente(),
                    c.getHora(),
                    c.getServicio().getNombre(),
                    c.getServicio().getPrecio());
            }
        }
    }
}