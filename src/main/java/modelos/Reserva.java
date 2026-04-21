package modelos;

import lombok.Data;

import java.time.LocalDate;
import java.time.LocalTime;

@Data
public class Reserva {
    private long id;
    private Cliente cliente;
    private LocalDate fecha;
    private LocalTime hora;
    private int numPersonas;
    private double importePrevisto;
    private EstadoReserva estado;
    private String zona;

    private static long contador = 1;

    public Reserva(Cliente cliente, LocalDate fecha, LocalTime hora, int numPersonas, double importePrevisto, EstadoReserva estado, String zona) {
        this.id = contador++;
        this.cliente = cliente;
        this.fecha = fecha;
        this.hora = hora;
        this.numPersonas = numPersonas;
        this.importePrevisto = importePrevisto;
        this.estado = estado;
        this.zona = zona;
    }

    @Override
    public String toString() {
        final StringBuffer sb = new StringBuffer("Reserva");
        sb.append("ID: ").append(id);
        sb.append(" | ").append(cliente);
        sb.append(" | ").append(fecha).append(hora);
        sb.append(" | ").append(numPersonas).append(" pers.");
        sb.append(" | ").append(importePrevisto).append("€");
        sb.append(" | ").append(estado);
        sb.append(" | ").append(zona);
        return sb.toString();

    }
}