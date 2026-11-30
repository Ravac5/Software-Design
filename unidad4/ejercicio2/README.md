# Ejercicio 2

## Explicacion

En este ejercicio se aplica el patron Observer para desacoplar el estado central de un reproductor multimedia de sus multiples representaciones visuales. La interface `observadorReproductor` declara el metodo comun `actualizar(estadoReproduccion estado, String cancion)`, que implementan todas las vistas interesadas en reflejar el estado de reproduccion.

La clase abstracta `sujetoReproductor` encapsula la gestion de la lista de observadores de forma segura: los metodos `registrarObservador()` y `eliminarObservador()` estan sincronizados, y `notificarObservadores()` trabaja sobre una copia de la lista para evitar modificaciones concurrentes durante la notificacion. De esta forma el motor no conoce las clases concretas de las vistas, solo la interface `observadorReproductor`.

La clase concreta `reproductorMultimedia` mantiene el estado (`REPRODUCIENDO`, `PAUSADO`, `DETENIDO`) y el titulo de la cancion actual. Sus metodos `reproducir()`, `pausar()`, `detener()` y `cambiarCancion()` actualizan el estado y notifican automaticamente a todas las vistas suscritas, sin que estas realicen consultas periodicas (polling).

Las vistas `barraControl`, `ventanaMiniatura` y `widgetPantallaPrincipal` implementan `observadorReproductor` y reaccionan de forma pasiva a cada notificacion. En el main se suscriben las tres vistas, se cambia el estado y la cancion varias veces, y finalmente se desuscribe la ventana de miniatura para comprobar que solo las vistas activas reciben las actualizaciones.

## Imagen

![imagen de consola](../../imagenes/3imagenejercicio2.png)
