# Ejercicio 2.4

## Explicacion

En este ejercicio se aplica el patron Observer para implementar un sistema de alertas de precio en una lista de deseos. La interface `observadorPrecio` declara el metodo comun `actualizar(String nombreProducto, double precioAnterior, double precioNuevo, double porcentajeRebaja)`, que implementan los canales interesados en recibir avisos ante cambios de valor comercial.

La clase abstracta `sujetoPrecio` administra la coleccion de observadores mediante una `CopyOnWriteArrayList`, lo que permite suscribir o desuscribir canales de forma dinamica durante la ejecucion sin comprometer la notificacion en curso. El sujeto no conoce las clases concretas de los canales, solo la interface `observadorPrecio`.

La clase concreta `producto` encapsula los datos de valor comercial (`nombre` y `precioActual`) como atributos privados, protegiendolos contra modificaciones externas no autorizadas. La actualizacion del precio se realiza exclusivamente mediante `actualizarPrecio(double nuevoPrecio)`, que valida el valor ingresado, actualiza el estado interno y evalua la regla de negocio: solo se notifica a los observadores cuando el nuevo precio es inferior al registrado previamente. En ese caso, se calcula el porcentaje de rebaja y se envía a los canales vinculados a ese producto.

Los observadores `notificacionEmail` y `notificacionPanelWeb` procesan los datos recibidos basándose en el porcentaje de rebaja aplicado. El correo simulado clasifica la alerta como "Gran oferta" cuando la rebaja es del 20% o superior, mientras que el panel web asigna una prioridad alta, media o baja según el porcentaje recibido.

En el main se crean dos productos con distintos canales suscritos, demostrando que las notificaciones son selectivas y llegan exclusivamente a los observadores vinculados al artículo modificado. También se verifica que los aumentos de precio, los valores repetidos y los precios inválidos no generen alertas.

## Imagen

![imagen de consola](../../imagenes/3imagen1ejercicio2.4.png)
![imagen de consola](../../imagenes/3imagen2ejercicio2.4.png)
