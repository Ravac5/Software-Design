# Ejercicio 9

## Explicacion

En este ejercicio se diseña una fábrica avanzada de conectores IoT para telemetría que combina el Factory Method con principios SOLID y gestión de estado de conexiones. La interface `conectorIoT` define el contrato común de `inicializar()`, `conectar()`, `desconectar()`, `getEstado()` y `getMetricas()`, asegurando que todos los conectores implementen el ciclo de vida del canal de comunicación.

La clase abstracta `factoriaConectorIoT` declara el metodo factory `crearConector()` y un método `registrarYCrear(String host, int puerto, String credenciales)` que combina la creacion del conector con su validación inicial y registro de métricas. Este método template incluye manejo de excepciones robusto: verifica que el conector no sea nulo, valida los parámetros de inicialización y reporta apropiadamente si falla la inicialización.

Las factorías concretas `factoriaMqttFactory`, `factoriaHttpFactory` y `factoriaCoapFactory` sobrescriben `crearConector()` para instanciar sus respectivos conectores, cada una con manejo de excepciones try-catch para capturar errores durante la instanciación. El diseño permite registrar nuevas factorías de protocolos en tiempo de ejecución sin modificar el código base de la aplicación, cumpliendo con el principio Open/Closed (SOLID): la extensión del sistema (nuevos protocolos) no requiere modificar el código existente, solo agregar nuevas factorías.

En el main se demuestra la creación de tres tipos de conectores IoT (MQTT, HTTP, CoAP) mediante sus factorias respectivas, mostrando la inicialización, el estado operativo y las métricas registradas para cada protocolo.

## Imagen

![imagen de consola](../../imagenes/2imagenejercicio9.png)
