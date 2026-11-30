# Ejercicio 2.5

## Explicacion

En este ejercicio se aplica el patron Observer para automatizar la respuesta de dispositivos domóticos ante cambios en la luminosidad exterior. La interface `observadorLuz` declara el metodo comun `actualizar(int nivelLuminosidad)`, que implementan todos los dispositivos actuadores interesados en recibir las variaciones reportadas por el sensor.

La clase abstracta `sujetoLuz` encapsula la gestion de suscriptores mediante una `CopyOnWriteArrayList`, permitiendo agregar o quitar dispositivos en tiempo de ejecución sin afectar la notificación en curso. El sensor no conoce las clases concretas de los actuadores, solo la interface `observadorLuz`, lo que garantiza un bajo acoplamiento.

La clase concreta `sensorFotoelectrico` representa el sujeto observable: mantiene la ubicación y el nivel de luminosidad como datos internos protegidos, valida los valores recibidos y expone `actualizarLuminosidad(int nuevoNivel)` como operación controlada. Cuando el nivel cambia, notifica de forma simultánea a todos los dispositivos vinculados.

Los actuadores `persianaMotorizada` y `luzInterior` reaccionan de manera independiente al mismo evento. La persiana ejecuta una respuesta mecánica (apertura, cierre parcial o cierre completo) y la luz interior ejecuta una respuesta eléctrica (atenuación o ajuste de intensidad), ambas en función del nivel de luminosidad recibido. La incorporación de un nuevo dispositivo automatizado solo requiere crear una clase que implemente `observadorLuz` y suscribirla al sensor, sin modificar el código fuente del sensor.

En el main se simulan variaciones de luminosidad sobre dos sensores fotoeléctricos independientes, se observa la activación simultánea de los actuadores vinculados, se desuscribe dinámicamente un dispositivo y se comprueba el rechazo de un nivel inválido.

## Imagen

![imagen de consola](../../imagenes/3imagenejercicio2.5.png)
