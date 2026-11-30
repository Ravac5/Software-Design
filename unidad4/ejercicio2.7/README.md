# Ejercicio 2.7

## Explicacion

En este ejercicio se aplica el patron Observer para modelar un sistema de suscripciones a canales de video streaming con notificaciones filtradas por emisor. La interface `observadorCanal` define un contrato unificado mediante el metodo `recibir(video videoPublicado)`, permitiendo que todos los clientes observadores reciban los metadatos del video publicado sin acoplarse a la implementación concreta del canal.

La clase `video` encapsula los metadatos del contenido publicado: identificador del canal, título, creador y duración. Este objeto es la estructura de datos que se propaga a los suscriptores al momento de la publicación.

Cada `canal` actúa como un sujeto independiente que mantiene su propia lista de suscriptores mediante una `CopyOnWriteArrayList`, garantizando seguridad ante modificaciones durante la notificación. La clase `gestorCanales` funciona como gestor de eventos indexado por identificador de emisor, utilizando un `Map<String, canal>` para enrutar las operaciones de suscripción, cancelación y publicación al canal correspondiente.

La clase `usuario` implementa `observadorCanal` y representa al cliente que recibe una alerta emergente cuando un canal al que está suscrito publica un nuevo video. En el main se registran múltiples canales independientes, se suscriben usuarios a distintos canales, se verifica que las alertas llegan solo a los seguidores del canal que publica y se comprueba la cancelación de suscripción.

## Imagen

![imagen de consola](../../imagenes/3imagenejercicio2.7.png)
