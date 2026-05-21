package peluqueria;
import peluqueria.modelo.*;
import peluqueria.creacional.GestorCitas;
import peluqueria.estructural.*;
import peluqueria.comportamiento.*;
import java.util.Scanner;
public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        GestorCitas gestor = GestorCitas.getInstance();
        gestor.agregarObservador(new NotificadorCliente());
        gestor.agregarObservador(new NotificadorEstilista("Rosa"));
        System.out.println("   PELUQUERIA 'TIJERAS & STYLE'");
        System.out.println("   Sistema de Gestion de Citas");
        boolean continuar = true;
        while (continuar) {
            System.out.println("\n MENU ");
            System.out.println("1. Agendar cita");
            System.out.println("2. Ver todas las citas");
            System.out.println("3. Salir");
            System.out.print("Elige una opcion: ");
            String opcion = sc.nextLine();
            switch (opcion) {
                case "1":
                    System.out.print("Nombre del cliente: ");
                    String cliente = sc.nextLine();
                    System.out.print("Hora de la cita (ej: 10:00): ");
                    String hora = sc.nextLine();
                    System.out.println("\nServicio base:");
                    System.out.println("  1. Corte de Cabello  (Bs20)");
                    System.out.println("  2. Peinado           (Bs15)");
                    System.out.println("  3. Lavado            (Bs10)");
                    System.out.print("Elige servicio: ");
                    String opServicio = sc.nextLine();
                    Servicio servicio;
                    switch (opServicio) {
                        case "2": servicio = new ServicioBase("Peinado", 15.0); break;
                        case "3": servicio = new ServicioBase("Lavado", 10.0); break;
                        default:  servicio = new ServicioBase("Corte de Cabello", 20.0);
                    }
                    System.out.println("\nExtras (escribe s/n):");
                    System.out.print("  Agregar Tinte    (+Bs25)? ");
                    if (sc.nextLine().equalsIgnoreCase("s")) {
                        servicio = new ConTinte(servicio);
                    }
                    System.out.print("  Agregar Mascarilla (+Bs15)? ");
                    if (sc.nextLine().equalsIgnoreCase("s")) {
                        servicio = new ConMascarilla(servicio);
                    }
                    System.out.print("  Agregar Keratina (+Bs40)? ");
                    if (sc.nextLine().equalsIgnoreCase("s")) {
                        servicio = new ConKeratina(servicio);
                    }
                    System.out.println("\nServicio final: " + servicio.getNombre() +
                        " = Bs" + servicio.getPrecio());
                    gestor.agendarCita(new Cita(cliente, hora, servicio));
                    break;

                case "2":
                    gestor.mostrarCitas();
                    break;

                case "3":
                    continuar = false;
                    System.out.println("\nHasta luego!");
                    break;

                default:
                    System.out.println("Opcion no valida, intenta de nuevo.");
            }
        }

        sc.close();
    }
}
    
