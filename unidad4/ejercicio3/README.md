# Ejercicio 3

## Explicacion

En este ejercicio se aplica el patron Observer para canalizar los eventos de negocio de un sistema de gestion de empleados hacia multiples receptores de auditoria independientes. La interface `observadorAuditoria` declara el metodo comun `auditar(String mensaje)`, que implementan todos los modulos interesados en recibir los eventos.

La clase abstracta `sujetoAuditoria` mantiene la coleccion de observadores y ofrece los metodos `suscribir()` y `desuscribir()`, lo que permite registrar o quitar auditores dinamicamente durante la ejecucion del programa. El metodo `notificarEvento()` recorre una copia de la lista y envia el mensaje a cada auditor suscrito.

La clase concreta `sistemaEmpleados` contiene la logica de negocio (`altaEmpleado()`, `bajaEmpleado()` y `modificarEmpleado()`). Cada operacion actualiza los datos y dispara un evento de auditoria a traves de `notificarEvento()`, sin llamar directamente a las clases de escritura en consola o archivo, cumpliendo con la restriccion de desacoplamiento.

Los auditores `auditoriaConsola` y `auditoriaArchivo` implementan `observadorAuditoria`: el primero imprime el evento en consola y el segundo lo agrega a un archivo de bitacora. En el main se suscriben ambos, se realizan operaciones de alta, modificacion y baja, luego se desuscribe el auditor de consola y finalmente se vuelve a suscribir, demostrando la suscripcion y desuscripcion dinamica.

## Imagen

![imagen de consola](../../imagenes/3imagenejercicio3.png)
