# Ejercicio 5

## Explicacion

En este ejercicio se aplica el patron Observer en un escenario de multiples sujetos observables y multiples observadores para un sistema de seguridad contra incendios. La interface `observadorHumo` declara el metodo comun `alertar(String idSensor, String ubicacion, int nivelHumo)`, que implementan todos los sistemas de respuesta.

La clase abstracta `sujetoSensor` mantiene la lista de observadores y expone `suscribir()`, `desuscribir()` y `notificarEmergencia()`. La clase concreta `sensorHumo` representa cada fuente de peligro con su identificador, su ubicacion exacta y su umbral de deteccion. Cuando el nivel de humo alcanza el umbral, el sensor envia la senal de emergencia a todos los sistemas suscritos a esa fuente.

Los sistemas de respuesta `centralAlarmas`, `sistemaRociadores` y `servicioConserjeria` implementan `observadorHumo`. Cada uno puede suscribirse a uno o varios sensores, por lo que un mismo dispositivo puede escuchar varias fuentes de peligro simultaneamente y reaccionar de acuerdo con la zona afectada. En el main, los rociadores se suscriben solo a las plantas de mayor riesgo, mientras que la central y conserjeria escuchan las tres plantas.

Para demostrar que se pueden agregar nuevos tipos de dispositivos sin modificar el codigo de los sensores, el main crea despues el `sistemaEvacuacion` y lo suscribe a las tres fuentes. Los sensores no cambian: solo conocen la interface `observadorHumo`, cumpliendo con el principio Open/Closed.

## Imagen

![imagen de consola](../../imagenes/3imagenejercicio5.png)
