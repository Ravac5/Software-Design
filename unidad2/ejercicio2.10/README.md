# Ejercicio 2.10

## Explicacion

En este ejercicio se implementa un administrador concurrente de turnos de consultorio utilizando el patron Singleton. La clase appointmentManager utiliza el idiom holder para crear la instancia de forma segura ante concurrencia y protege la agenda y las reservas con un ReentrantLock.

La agenda se carga con horarios disponibles por profesional y fecha. Cada horario se representa con un appointmentSlot inmutable, y cada reserva con un appointment que vincula el horario con el paciente. La operacion reserve() verifica dentro del mismo bloqueo si el horario pertenece a la agenda, si ya esta ocupado y recien entonces registra la reserva, por lo que la comprobacion y la asignacion son atomicas. cancel() elimina la reserva y libera el horario; si el turno no existe, devuelve null sin modificar la agenda.

En el main se crean la recepcion y el puesto de autoservicio, se comprueba con == que comparten el mismo administrador y se cargan horarios para dos profesionales. Luego veinte hilos intentan reservar el mismo turno: solo uno lo consigue y los demas reciben OCCUPIED. Despues se reservan otros horarios desde ambos componentes, se cancela un turno existente, se comprueba que cancelar un turno inexistente no cambia la agenda y se validan los casos de error.

## Imagen

![imagen de consola](../../imagenes/imagen1ejercicio2.10.png)
![imagen de consola](../../imagenes/imagen2ejercicio2.10.png)
