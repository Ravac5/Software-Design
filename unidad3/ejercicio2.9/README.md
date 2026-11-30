# Ejercicio 2.9

## Explicacion

En este ejercicio se diseña una fábrica avanzada de sensores ambientales para IoT que combina el Factory Method con principios SOLID y gestión de estado de conexiones. La interface `sensor` define el contrato común de `inicializar()`, `leerDatos()`, `getEstado()` y `getMetricas()`, asegurando que todos los sensores implementen el ciclo de vida del dispositivo.

La clase abstracta `factorodiaSensor` declara el metodo factory `crearSensor()` y un metodo `registrarYCrear(String parametros)` que combina la creacion del sensor con su validación inicial y registro de métricas. Este método template incluye manejo de excepciones robusto: verifica que el sensor no sea nulo, valida los parámetros de inicialización y reporta apropiadamente si falla la inicialización.

Las factorías concretas `factoramodbus`, `factorai2c` y `factoraspis` sobrescriben `crearSensor()` para instanciar sus respectivos sensores, cada una con manejo de excepciones try-catch para capturar errores durante la instanciación. El diseño permite registrar nuevas factorías de protocolos en tiempo de ejecución sin modificar el código base de la aplicación, cumpliendo con el principio Open/Closed (SOLID): la extensión del sistema (nuevos protocolos) no requiere modificar el código existente, solo agregar nuevas factorías.

En el main se demuestra la creación de tres tipos de sensores (ModBus, I2C, SPI) mediante sus factorias respectivas, mostrando la inicialización, el estado operativo y las métricas registradas para cada protocolo.

## Imagen

![imagen de consola](../../imagenes/2imagenejercicio2.9.png)
