# Ejercicio 8

## Explicacion

En este ejercicio se refactoriza un diseno acoplado, en el que la clase de tareas llamaba directamente al modulo de correo y al modulo de estadisticas, hacia un patron Observer basado en interfaces abstractas e inversion de control. La interface `observadorTarea` declara el metodo comun `actualizar(eventoTarea evento)`, que implementan todos los modulos receptores.

La clase `eventoTarea` es un objeto inmutable que transporta el identificador, el titulo, el estado anterior y el estado nuevo de la tarea. Asi los observadores reciben exactamente los datos del cambio sin necesidad de consultar la tarea ni conocer su implementacion interna.

La clase `tarea` actua como sujeto observable y conserva unicamente la responsabilidad de gestionar su propio estado y notificar a su lista abstracta de oyentes. Ya no contiene llamadas fijas a `moduloCorreo` ni a `moduloEstadisticas`; solo conoce la interface `observadorTarea`. Los modulos `moduloCorreo` y `moduloEstadisticas` se suscriben de forma independiente y reaccionan al evento segun su propia logica.

En el main se muestra el diseno anterior en un bloque comentado y luego la version refactorizada: la tarea cambia de estado, los observadores suscritos reciben el evento, se desuscribe el modulo de correo y se comprueba que solo el modulo de estadisticas sigue recibiendo las actualizaciones. De esta forma ninguna clase de negocio conoce los detalles concretos de los receptores.

## Imagen

![imagen de consola](../../imagenes/3imagenejercicio8.png)
