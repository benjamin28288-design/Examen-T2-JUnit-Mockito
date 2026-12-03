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
        validarNombre(cliente);
        validarFecha(fecha);








        repository.guardar(new Reserva(habitacion.trim(), cliente.trim(), fecha));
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
    private void validarNombre(String cliente) {

        String nombreLimpio = cliente.trim();

        boolean soloLetrasYEspacios =
                nombreLimpio.matches("(?U)[\\p{L} ]+");

        long cantidadLetras = nombreLimpio.codePoints()
                .filter(Character::isLetter)
                .count();

        if (!soloLetrasYEspacios || cantidadLetras < 4) {
            throw new IllegalArgumentException(
                    "Recuerde que el nombre del cliente debe contener al menos cuatro caracteres"
            );
        }
    }
    private void validarFecha(LocalDate fecha) {
        if (!fecha.isAfter(LocalDate.now())) {
            throw new IllegalArgumentException(
                    "Debe ingresar una fecha valida"
            );
        }
    }
}
