package modelo;

public class Habitacion {
    private String numero;
    private String tipo;
    private int capacidad;
    private double precioPorNoche;
    private String estado;

    public Habitacion(String numero, String tipo, int capacidad, double precioPorNoche) {
        this.numero = numero;
        this.tipo = tipo;
        this.capacidad = capacidad;
        this.precioPorNoche = precioPorNoche;
        this.estado = "DISPONIBLE";
    }

    public String getNumero() {
        return numero;
    }

    public String getTipo() {
        return tipo;
    }

    public int getCapacidad() {
        return capacidad;
    }

    public double getPrecioPorNoche() {
        return precioPorNoche;
    }

    public String getEstado() {
        return estado;
    }

    public void setEstado(String estado) {
        this.estado = estado;
    }
}