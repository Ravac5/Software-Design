# Ejercicio 2.2

## Explicacion

En este ejercicio se aplica el patron Observer para desacoplar el estado de la red informatica de sus representaciones visuales. La interface `observadorRed` declara el metodo comun `actualizar(estadoRed estado)`, que implementan todos los componentes visuales interesados.

La clase abstracta `sujetoRed` encapsula la gestion de la lista de suscriptores mediante `CopyOnWriteArrayList`, una estructura segura ante suscripciones o desuscripciones que ocurran mientras se esta notificando. El monitor no conoce las clases concretas de los componentes visuales, solo la interface `observadorRed`.

La clase concreta `monitorRed` mantiene el estado actual de la conexion y expone `cambiarEstado(estadoRed)`. La enumeracion `estadoRed` define los valores `CONECTADO`, `DESCONECTADO` e `INTERMITENTE`. Cada vez que el estado cambia, el monitor notifica automaticamente a todos los componentes suscritos, sin que estos realicen consultas periodicas (polling).

Los componentes `iconoBarraHerramientas` y `textoBarraEstado` reaccionan de forma pasiva a la notificacion: el primero actualiza el icono visual y el segundo el mensaje de la barra de estado. En el main se cambia el estado varias veces, se desuscribe el texto de estado y se comprueba que solo el icono sigue recibiendo las actualizaciones.

## Imagen

![imagen de consola](../../imagenes/3imagenejercicio2.2.png)
