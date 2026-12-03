package pe.exament2.reservas;

import java.time.LocalDate;

public record Reserva(String habitacion, String cliente, LocalDate fecha) { }
