# Ejercicio 2.3

## Explicacion

En este ejercicio se aplica el patron Observer para canalizar los cambios de puntuacion de un videojuego hacia multiples receptores independientes. La interface `observadorPuntuacion` declara el metodo comun `actualizar(int puntuacion, int puntosGanados, String motivo)`, que implementan todos los componentes interesados en recibir las actualizaciones.

La clase abstracta `sujetoPuntuacion` mantiene la coleccion de oyentes en una `CopyOnWriteArrayList`, lo que permite suscribir o desuscribir componentes dinamicamente durante la ejecucion sin interrumpir una notificacion en curso. La clase concreta `marcadorPuntuacion` conserva la puntuacion acumulada y expone `sumarPuntos()`, que valida la cantidad, actualiza el total y notifica a todos los observadores suscritos.

La logica de puntuacion no contiene llamadas directas a las clases de renderizado ni de persistencia: solo conoce la interface `observadorPuntuacion`. Los componentes `pantallaJuego` y `sistemaRecords` reaccionan de forma independiente al mismo evento; la pantalla muestra la puntuacion actual y el registro de records evalua si se alcanzo un nuevo maximo historico.

En el main se suman puntos por destruir obstaculos y recolectar objetos, se desuscribe temporalmente la pantalla de juego, se comprueba que el sistema de records sigue recibiendo las actualizaciones y finalmente se vuelve a suscribir la pantalla. Asi se demuestra la suscripcion y desuscripcion dinamica de los oyentes.

## Imagen

![imagen de consola](../../imagenes/3imagenejercicio2.3.png)
