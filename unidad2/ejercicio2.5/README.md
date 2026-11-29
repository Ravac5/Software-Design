# Ejercicio 2.5

## Explicacion

En este ejercicio se implementa un gestor concurrente de reservas para una sala de lectura con diez lugares utilizando el patron Singleton. La clase reservationManager utiliza el idiom holder para crear la instancia de forma segura ante solicitudes concurrentes y protege el conjunto de socios reservados con un ReentrantLock.

La operacion reserve() verifica dentro del mismo bloqueo si el socio ya tiene una reserva, si quedan lugares y recien entonces registra la reserva, por lo que la comprobacion de disponibilidad y el registro son una operacion atomica. cancel() elimina la reserva y libera el lugar; si el socio no existe, devuelve false sin modificar la disponibilidad.

En el main se lanzan treinta solicitudes concurrentes de socios diferentes, se comprueba que solo se aceptan diez, que la disponibilidad nunca es negativa, que las reservas activas nunca superan los diez lugares y que todos los hilos obtuvieron la misma instancia. Luego se prueba el rechazo de una reserva duplicada, la cancelacion de una reserva existente y la cancelacion de una reserva inexistente.

## Imagen

![imagen de consola](../../imagenes/imagenejercicio2.5.png)
