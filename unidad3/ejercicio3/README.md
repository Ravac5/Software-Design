# Ejercicio 3

## Explicacion

En este ejercicio se aplica el patron Factory Method para estandarizar la creacion de objetos de notificacion en una plataforma multiplataforma. La interfaz `notification` define el contrato común de `sendMessage(String message)`, y sus implementaciones concretas `emailnotification` y `smsnotification` presentan comportamientos distintos pero compatibles.

La clase abstracta `notificationfactory` declara el metodo factory `createNotification()`, y sus subclasses `emailfactory` y `smsfactory` sobrescriben este metodo para producir sus respectivos notificadores. El metodo `deliver(String message)` en la clase base encapsula la logica de uso: crea el notificador y ejecuta el envio, por lo que el codigo consumidor solo necesita invocar `deliver()` sin preocuparse por la clase concreta.

En el main se demuestra como crear y enviar notificaciones por email y SMS mediante sus factorias correspondientes, mostrando que el codigo cliente interactua exclusivamente con la interfaz abstracta y que la creacion de objetos queda resolvida a traves de los metodos de factory.

## Imagen

![imagen de consola](../../imagenes/imagenejercicio3.png)
