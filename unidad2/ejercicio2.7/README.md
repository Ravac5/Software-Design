# Ejercicio 2.7

## Explicacion

En este ejercicio se implementa un generador central de numeros de atencion utilizando el patron Singleton. La clase ticketGenerator mantiene una unica instancia con el contador y el historial de numeros entregados. Las tres terminales de recepcion obtienen la misma instancia y solicitan numeros a traves del metodo requestNumber(), sin acceso directo al contador.

Cada solicitud incrementa el contador y crea un objeto ticket inmutable con el numero consecutivo y el identificador de la terminal que lo solicito. El historial se devuelve como una copia no modificable, y getLastNumber() permite consultar el ultimo numero emitido sin incrementar el contador.

En el main se crean las terminales T1, T2 y T3, se comprueba con == que todas comparten el mismo generador y se realizan veintiuna solicitudes alternadas. Luego se consulta varias veces el ultimo numero para comprobar que no cambia, se pide un numero mas y se valida que el historial no contiene repetidos y que los numeros son consecutivos desde uno.

## Imagen

![imagen de consola](../../imagenes/imagen1ejercicio2.7.png)
![imagen de consola](../../imagenes/imagen2ejercicio2.7.png)
