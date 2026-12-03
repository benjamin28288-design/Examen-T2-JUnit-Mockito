package pe.exament2.reservas;

import java.time.LocalDate;

public class ReservaService {
    private final ReservaRepository repository;

    public ReservaService(ReservaRepository repository) {
        this.repository = repository;
    }

    public String registrar(String habitacion, String cliente, LocalDate fecha) {
        validarDatosRequeridos(habitacion, cliente, fecha);

        validarHabitacion(habitacion);


        String nombreLimpio = cliente.trim();


        if (!fecha.isAfter(LocalDate.now())) {
            throw new IllegalArgumentException("Debe ingresar una fecha valida");
        }

        repository.guardar(new Reserva(habitacion.trim(), nombreLimpio, fecha));
        return "El registro ha sido exitoso";
    }

    private boolean esVacio(String valor) {
        return valor == null || valor.isBlank();
    }
    private void validarDatosRequeridos(
            String habitacion,
            String cliente,
            LocalDate fecha) {

        if (esVacio(habitacion) || esVacio(cliente) || fecha == null) {
            throw new IllegalArgumentException(
                    "Debe ingresar los datos requeridos"
            );
        }
    }
    private void validarHabitacion(String habitacion) {
        if (!habitacion.matches("[1-3][0-9]{2}")) {
            throw new IllegalArgumentException(
                    "Ingrese una habitación valida"
            );
        }
    }
}
