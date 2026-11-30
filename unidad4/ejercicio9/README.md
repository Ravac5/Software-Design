# Ejercicio 9

## Explicacion

En este ejercicio se disena un motor avanzado de eventos para una arquitectura de microservicios simulada. La interface `observadorEvento` declara el metodo comun `manejar(evento evento)`, que implementan todos los servicios suscriptores.

La clase `evento` es inmutable y transporta un identificador de tipo (`tipo`) y un `payload` de datos representado como un mapa de solo lectura. La clase `tiposEvento` centraliza los identificadores disponibles, como `UsuarioRegistrado` y `PagoAprobado`.

El `busEventos` actua como intermediario central. Mantiene un mapa indexado por tipo de evento (`Map<String, List<observadorEvento>>`) para enrutar cada publicacion directamente a los servicios interesados, sin recorrer suscriptores de otras categorias. La estructura usa `ConcurrentHashMap` y `CopyOnWriteArrayList` para soportar suscripciones y publicaciones concurrentes de forma segura.

La publicacion envuelve cada llamada a `manejar()` en un bloque `try/catch`: si un observador lanza una excepcion, el bus la reporta y continua notificando a los demas. Asi, el fallo de un oyente no interrumpe el despacho del evento.

Los servicios `servicioAuditoria`, `servicioNotificaciones`, `servicioFacturacion` y `servicioMonitoreo` se suscriben a los tipos que les interesan. `servicioMonitoreo` lanza intencionalmente una excepcion para demostrar el aislamiento de fallos. En el main se publican eventos de usuario y de pago, se comprueba que cada uno llega solo a sus suscriptores, se desuscribe un servicio y se publica un evento sin suscriptores.

## Imagen

![imagen de consola](../../imagenes/3imagenejercicio9.png)
