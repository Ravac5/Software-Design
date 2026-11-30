# Ejercicio 2.6

## Explicacion

En este ejercicio se aplica el patron Factory Method para manejar la propagacion y creacion dinamica de servicios de calculo logistico en una plataforma de comercio electronico. La interface `servicioEnvio` define el contrato comun de `calcularCosto(double peso, double distancia)` y `getTiempoEntrega()`, asegurando que cada servicio de transporte implemente sus propias reglas de tarificacion y plazos de entrega.

La clase abstracta `factoradiaEnvio` declara el metodo factory `crearServicioEnvio()` y un metodo `validarDestino(String pais, String codigoPostal)` que valida los datos de entrega antes de crear el servicio. Este patron encapsula la logica de negocio (validacion de datos de destino) en conjunto con la creacion del servicio, de modo que el codigo cliente invoca `crearServicioEnvio()` y `validarDestino()` sin necesidad de conocer los detalles de creacion o validacion.

Las subclases `factoriaCorreoTradicional`, `factoriaEnvioExpreso` y `factoriaRetiroSucursal` sobrescriben `crearServicioEnvio()` para instanciar sus respectivos servicios de transporte, cada una con sus caracteristicas propias (costos, tiempos). En el main el cliente solicita el tipo de envio deseado a la estructura creadora, y la validacion del destino se realiza a traves del metodo `validarDestino()` en la clase base, sin necesidad de condicionales en el codigo cliente.

En el main se demuestra la creacion de los tres tipos de servicios de envio (tradicional, expreso y retiro en sucursal) mediante sus factorias respectivas, mostrando el calculo de costos, los tiempos de entrega y la validacion de datos de destino.

## Imagen

![imagen de consola](../../imagenes/2imagenejercicio2.6.png)
