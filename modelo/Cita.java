package peluqueria.modelo;
public class Cita {
    private String cliente;
    private String hora;
    private Servicio servicio;
    public Cita(String cliente, String hora, Servicio servicio) {
        this.cliente  = cliente;
        this.hora     = hora;
        this.servicio = servicio;
    }
    public String   getCliente()  { 
        return cliente;  
    }
    public String   getHora()     { 
        return hora;    
     }
    public Servicio getServicio() {
         return servicio; 
    }
}