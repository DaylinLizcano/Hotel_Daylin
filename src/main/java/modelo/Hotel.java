package modelo;

import java.util.ArrayList;

/**
- Clase contenedora del sistema: implemente aqui la logica.
- Use ArrayList para guardar los objetos. Cree en el paquete modelo las demas clases que necesite.
- NO cambie el nombre ni los parametros de estos metodos: el controlador los usa tal cual.
 */
public class Hotel {
    
    private ArrayList<Habitacion> habitaciones;
    private ArrayList<Reserva> reservas;
    private int consecutivo;
    
    public Hotel() {
        this.habitaciones = new ArrayList<>();
        this.reservas = new ArrayList<>();
        this.consecutivo = 1;
    }
// METODOS AUXILIARES 
    
    private Habitacion buscarHabitacion(String numero){
        for(Habitacion h: habitaciones){
            if(h.getNumero().equalsIgnoreCase(numero)){
                return h;
            }
        }
        return null;
    }
    
// RF1. 
    
    public String registrarHabitacion(String numero, String tipo, int capacidad, double precioNoche) {
        if (numero == null || numero.isEmpty()) {
            return "ERROR: el numero es obligatorio";
        }
        if (buscarHabitacion(numero) != null) {
            return "ERROR: " + numero + " ya existe";
        }
        if (tipo == null || tipo.isEmpty()) {
            return "ERROR: el tipo es obligatorio";
        }
        if (capacidad < 1 || capacidad > 6) {
            return "ERROR: la capacidad va de 1 a 6";
        }
        if (precioNoche <= 0) {
            return "ERROR: el precio debe ser mayor que 0";
        }
        
        Habitacion nueva = new Habitacion(numero, tipo, capacidad, precioNoche);
        habitaciones.add(nueva);
        
        return "Habitacion registrada: " + nueva.getNumero();
    }
    
    // RF1. Habitaciones - boton "Ver estado"
    
    public String verEstado() {
        if (habitaciones.isEmpty()) {
            return "No hay habitaciones";
        }
        
        String mensaje = "=== HABITACIONES ===\n";
        for (Habitacion h : habitaciones) {
            mensaje = mensaje + h.getNumero() + " (" + h.getTipo() + ") Cap: " + h.getCapacidad()
                    + " - $" + h.getPrecioPorNoche() + " -> " + h.getEstado() + "\n";
        }
        
        mensaje = mensaje + "\n=== RESERVAS ===\n";
        if (reservas.isEmpty()) {
            mensaje = mensaje + "No hay reservas\n";
        } else {
            for (Reserva r : reservas) {
                mensaje = mensaje + "Reserva " + r.getNumero() + " | " + r.getNombre()
                        + " (Doc: " + r.getDocumento() + ") | Hab: " + r.getHabitacion().getNumero()
                        + " | Total: $" + r.getTotal() + " -> " + r.getEstado() + "\n";
            }
        }
        return mensaje;
    }
    
    // RF2. Reservar - boton "Reservar"
    public String reservar(String documento, String nombre, int personas, int noches, String tipo) {
        return "reservar: sin implementar";
    }
    // RF3. Reportar dano - boton "Reportar dano"
    public String reportarDano(String numero) {
        return "reportarDano: sin implementar";
    }
}
