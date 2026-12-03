package pe.exament2.reservas;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.time.LocalDate;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.verifyNoInteractions;

@ExtendWith(MockitoExtension.class)
class ReservaServiceTest {

    @Mock
    private ReservaRepository repository;

    private ReservaService service;

    @BeforeEach
    void configurar() {
        service = new ReservaService(repository);
    }

    @Test
    void caso1_datosEnBlanco_muestraMensajeRequerido() {
        IllegalArgumentException error = assertThrows(IllegalArgumentException.class,
                () -> service.registrar(" ", "Carlos", LocalDate.now().plusDays(1)));

        assertEquals("Debe ingresar los datos requeridos", error.getMessage());
        verifyNoInteractions(repository);
    }

    @Test
    void caso2_habitacionConFormatoInvalido_muestraMensajeDeHabitacion() {

        IllegalArgumentException error = assertThrows(
                IllegalArgumentException.class,
                () -> service.registrar(
                        "450",
                        "Carlos",
                        LocalDate.now().plusDays(1)
                )
        );

        assertEquals(
                "Ingrese una habitación valida",
                error.getMessage()
        );

        verifyNoInteractions(repository);
    }
    @Test
    void caso3_nombreConMenosDeCuatroLetras_muestraMensajeDeNombre() {

        IllegalArgumentException error = assertThrows(
                IllegalArgumentException.class,
                () -> service.registrar(
                        "205",
                        "Ana",
                        LocalDate.now().plusDays(1)
                )
        );

        assertEquals(
                "Recuerde que el nombre del cliente debe contener al menos cuatro caracteres",
                error.getMessage()
        );

        verifyNoInteractions(repository);
    }
    @Test
    void caso4_fechaActual_noPermiteRegistrar() {

        IllegalArgumentException error = assertThrows(
                IllegalArgumentException.class,
                () -> service.registrar(
                        "205",
                        "Carlos",
                        LocalDate.now()
                )
        );

        assertEquals(
                "Debe ingresar una fecha valida",
                error.getMessage()
        );

        verifyNoInteractions(repository);
    }
    @Test
    void caso5_datosValidos_registraCorrectamente() {

        LocalDate fechaFutura = LocalDate.now().plusDays(3);

        String resultado = service.registrar(
                "205",
                "Ana Maria",
                fechaFutura
        );

        assertEquals(
                "El registro ha sido exitoso",
                resultado
        );

        verify(repository).guardar(
                new Reserva("205", "Ana Maria", fechaFutura)
        );
    }
}
