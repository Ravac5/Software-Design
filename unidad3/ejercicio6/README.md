# Ejercicio 6

## Explicacion

En este ejercicio se aplica el patron Factory Method para manejar la propagacion y creacion dinamica de servicios de procesamiento financiero en una plataforma de comercio electronico. La interface `metodoPago` define el contrato comun de `procesarPago(double monto)` y `generarComprobante()`, asegurando que cada pasarela implementa sus propias reglas de recargo o validacion.

La clase abstracta `fabricaMetodoPago` declara el metodo factory `crearMetodoPago()` y un metodo `validarMonto(double monto, metodoPago metodo)` que combina la validacion de requisitos minimos de la pasarela seleccionada con el procesamiento efectivo. Este patron encapsula la logica de negocio (validacion de montos minimos) en conjunto con la creacion del objeto.

Las subclases `tarjetaCreditoFactory`, `transferenciaBancariaFactory` y `monederoDigitalFactory` sobrescriben `crearMetodoPago()` para instanciar sus respectivas pasarelas, cada una con sus caracteristicas propias (recargos, montos minimos). En el main el cliente solicita la creacion del metodo de pago indicando solo el tipo deseado a la estructura creadora, y la validacion del monto se realiza a traves del metodo template `validarMonto()` en la clase base, sin necesidad de condicionales en el codigo cliente.

## Imagen

![imagen de consola](../../imagenes/2imagenejercicio6.png)
