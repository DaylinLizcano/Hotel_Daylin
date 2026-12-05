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
// METODOS PRIVADOS
    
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
    
    private Reserva buscarReservaVigente(String documento) {
        for (Reserva r : reservas) {
            boolean esVigente = r.getEstado().equalsIgnoreCase("ACTIVA")
                             || r.getEstado().equalsIgnoreCase("REASIGNADA");
            if (esVigente && r.getDocumento().equalsIgnoreCase(documento)) {
                return r;
            }
        }
        return null;
    }
    private Reserva buscarReservaVigentePorHabitacion(Habitacion hab) {
        for (Reserva r : reservas) {
            boolean esVigente = r.getEstado().equalsIgnoreCase("ACTIVA")
                             || r.getEstado().equalsIgnoreCase("REASIGNADA");
            if (esVigente && r.getHabitacion().getNumero().equalsIgnoreCase(hab.getNumero())) {
                return r;
            }
        }
        return null;
    }

    private Habitacion buscarMasBarata(String tipoDeseado, int personas) {
        Habitacion mejor = null;
        for (Habitacion h : habitaciones) {
            if (h.getEstado().equalsIgnoreCase("DISPONIBLE")
                    && h.getTipo().equalsIgnoreCase(tipoDeseado)
                    && h.getCapacidad() >= personas) {
                if (mejor == null || h.getPrecioPorNoche() < mejor.getPrecioPorNoche()) {
                    mejor = h;
                }
            }
        }
        return mejor;
    }
    
    

     public String reservar(String documento, String nombre, int personas, int noches, String tipo) {
        if (documento == null || documento.isEmpty()) {
            return "ERROR: el documento es obligatorio";
        }
        if (nombre == null || nombre.isEmpty()) {
            return "ERROR: el nombre es obligatorio";
        }
        if (tipo == null || tipo.isEmpty()) {
            return "ERROR: el tipo es obligatorio";
        }
        if (personas < 1) {
            return "ERROR: las personas deben ser 1 o mas";
        }
        if (noches < 1 || noches > 30) {
            return "ERROR: las noches van de 1 a 30";
        }
        
        Reserva vigente = buscarReservaVigente(documento);
        if (vigente != null) {
            return "ERROR: ya tiene la reserva " + vigente.getNumero() + " vigente"; 
        }
        
        Habitacion elegida = buscarMasBarata(tipo, personas);
        if (elegida == null) {
            return "ERROR: no hay " + tipo + " disponible para " + personas + " personas";
        }
        
        Reserva nueva = new Reserva(consecutivo, documento, nombre, personas, noches, elegida);
        consecutivo++;
        elegida.setEstado("OCUPADA");
        reservas.add(nueva);

        return "Reserva " + nueva.getNumero() + " en la " + elegida.getNumero()
             + ", total $" + nueva.getTotal();
    }
     
    // RF3. Reportar dano - boton "Reportar dano"
     
    public String reportarDano(String numero) {
        
        if (numero == null || numero.isEmpty()) {
            return "ERROR: el numero es obligatorio";
        }

        Habitacion hab = buscarHabitacion(numero);
        if (hab == null) {
            return "ERROR: no existe la habitacion " + numero;
        }
        if (hab.getEstado().equalsIgnoreCase("MANTENIMIENTO")) {
            return "ERROR: ya esta en mantenimiento";
        }

        String estadoAnterior = hab.getEstado();
        hab.setEstado("MANTENIMIENTO");

        if (!estadoAnterior.equalsIgnoreCase("OCUPADA")) {
            return "Habitacion " + hab.getNumero() + " en mantenimiento (estaba libre)";
        }

        Reserva res = buscarReservaVigentePorHabitacion(hab);
        if (res == null) {
            return "Habitacion " + hab.getNumero() + " en mantenimiento";
        }

        Habitacion reemplazo = buscarReemplazo(hab.getTipo(), res.getPersonas());

        if (reemplazo != null) {
            reemplazo.setEstado("OCUPADA");
            res.setHabitacion(reemplazo);
            res.setEstado("REASIGNADA");

            return res.getNombre() + ": REASIGNADA a la " + reemplazo.getNumero()
                 + " (" + reemplazo.getTipo() + "), total sigue en $" + res.getTotal();
        } else {
            res.setEstado("CANCELADA");
            return res.getNombre() + ": CANCELADA, devolver $" + res.getTotal();
        }
    }
    
//METODO PRIVADO 
    
private Habitacion buscarReemplazo(String tipoActual, int personas) {
        
        Habitacion candidata = buscarMasBarata(tipoActual, personas);
        if (candidata != null) {
            return candidata;
        }

        
        if (tipoActual.equalsIgnoreCase("SENCILLA")) {
            candidata = buscarMasBarata("DOBLE", personas);
            if (candidata != null) {
                return candidata;
            }
            return buscarMasBarata("SUITE", personas);
        }

        
        if (tipoActual.equalsIgnoreCase("DOBLE")) {
            return buscarMasBarata("SUITE", personas);
        }

        return null;
    }
}