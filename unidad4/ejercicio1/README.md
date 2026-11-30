# Ejercicio 1

## Explicacion

En este ejercicio se implementa el patron Observer mediante la relacion de uno a muchos entre una estacion meteorologica observable y las pantallas que dependen de ella. La interface `observador` declara el metodo comun `actualizar(double temperatura)`, que deben implementar todos los dispositivos interesados en recibir los cambios.

La clase abstracta `sujetoObservable` mantiene una coleccion interna generica (`List<observador>`) y ofrece los metodos `registrarObservador()`, `eliminarObservador()` y `notificarObservadores()`. De esta forma el sujeto no conoce las clases concretas de las pantallas, solo trabaja con la interface `observador`, cumpliendo con la restriccion tecnica de desacoplamiento.

La clase concreta `estacionMeteorologica` hereda de `sujetoObservable` y expone `setTemperatura(double)`. Cada vez que se actualiza la temperatura, la estacion notifica automaticamente a todos los observadores suscritos. Las pantallas `pantallaSalon`, `pantallaOficina` y `pantallaExterior` implementan `observador` y reaccionan de forma distinta a la misma actualizacion.

En el main se registran las tres pantallas, se modifica la temperatura para comprobar la notificacion multiple, se desvincula la pantalla de la oficina y se vuelve a actualizar la temperatura para demostrar que solo los observadores suscritos reciben el aviso.

## Imagen

![imagen de consola](../../imagenes/3imagenejercicio1.png)
