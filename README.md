# Pregunta 1 - Reservas de hotel (JUnit 5 y Mockito)

Proyecto Maven con Java 17. Implementa cinco pruebas unitarias basadas en los requisitos del examen.

## Ejecutar

Desde la carpeta del proyecto:

```bash
mvn test
```

## Casos incluidos

1. Campos en blanco.
2. Código de habitación inválido.
3. Nombre con menos de cuatro letras.
4. Fecha no futura.
5. Registro correcto.

Mockito simula `ReservaRepository` y verifica que solo se guarde una reserva cuando los datos son válidos.

## Nota sobre TDD y Git

Para demostrar TDD en GitHub, realiza los commits durante el proceso, no todos al final. Este proyecto contiene el estado final funcional; si necesitas evidenciar el proceso TDD real, crea los commits conforme vayas escribiendo primero cada prueba, ejecutándola en rojo y luego implementando el código para ponerla en verde. No inventes capturas ni commits retroactivos.
