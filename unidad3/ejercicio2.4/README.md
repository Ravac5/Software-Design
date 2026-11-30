# Ejercicio 2.4

## Explicacion

En este ejercicio se diseña un Factory Method que gestiona la creación de componentes generadores de documentos aplicando reglas de negocio específicas por formato. La interfaz `factura` declara los métodos `generar()` y `validar()`, asegurando que cada generador implemente una validación previa de los datos monetarios antes de la emisión efectiva.

La clase abstracta `factoriaFactura` define un método template `emitir(String cliente, double subtotal, double impuesto)` que combina la validación interna con la creación del objeto generador concreto a través del método abstracto `crearFactura()`. Este patrón encapsula la lógica de negocio (validación) en conjunto con la creación del objeto, de modo que el código cliente invoca `emitir()` sin necesidad de conocer los detalles de validación o creación.

Las clases `facturaPDF` y `facturaTicket` encapsulan por completo la lógica de formato correspondiente: cada una tiene sus métodos privados de validación y generación específicos para su formato. En el main se demuestra la emisión de facturas en ambos formatos mediante sus factorias respectivas, y se comprueba que la validación adecuadamente rechaza los datos inválidos (cliente vacío, montos negativos).

## Imagen

![imagen de consola](../../imagenes/2imagenejercicio2.4.png)
