# Ejercicio 2.1

## Explicacion

En este ejercicio se implementa el patron Observer con un caso de uso sencillo: un boton de interfaz grafica que notifica automaticamente a sus oyentes cuando el usuario hace clic sobre el. La interface `observadorClic` declara el metodo comun `alHacerClic(String nombreBoton)`, que deben implementar todos los manejadores interesados.

La clase abstracta `sujetoBoton` mantiene una coleccion interna generica (`List<observadorClic>`) y ofrece los metodos `registrarObservador()`, `eliminarObservador()` y `notificarClic()`. De esta forma el boton no conoce las clases concretas de las ventanas ni de los demas manejadores, solo trabaja con la interface `observadorClic`.

La clase concreta `boton` hereda de `sujetoBoton` y expone `simularClic()`. Cada vez que se simula un clic, el boton notifica automaticamente a todos los observadores registrados. Los observadores `ventanaPrincipal` y `registroClics` implementan `observadorClic` y reaccionan de forma distinta al mismo evento.

En el main se registran ambos observadores, se simulan dos clics para comprobar la notificacion multiple, se elimina el registro de clics y se vuelve a simular un clic para demostrar que solo los observadores suscritos reciben el aviso.

## Imagen

![imagen de consola](../../imagenes/3imagenejercicio2.1.png)
