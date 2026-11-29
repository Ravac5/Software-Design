# Ejercicio 2.4

## Explicacion

En este ejercicio se implementa un administrador unico de prestamos utilizando el patron Singleton. La clase loanManager mantiene una unica instancia y un mapa privado de prestamos activos indexado por el identificador del ejemplar fisico. Los dos mostradores obtienen la misma instancia, por lo que comparten el estado.

Cada prestamo se guarda en un objeto loan inmutable con identificador del ejemplar, socio y fecha. Si un ejemplar ya esta prestado, el administrador rechaza el nuevo prestamo; una devolucion elimina el prestamo activo y habilita el ejemplar nuevamente. Una devolucion de un ejemplar sin prestamo activo se rechaza sin modificar el estado.

En el main se crean dos mostradores, se comprueba mediante una comparacion de identidad (==) que comparten el mismo administrador, se registra un prestamo desde el primer mostrador y se demuestra que el segundo no puede prestar el mismo ejemplar. Luego se presta otro ejemplar del mismo titulo (con identificador distinto), se consultan los prestamos activos por socio, se registra una devolucion y se comprueba que el ejemplar queda habilitado.

## Imagen

![imagen de consola](../../imagenes/imagenejercicio2.4.png)
