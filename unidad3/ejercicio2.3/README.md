# Ejercicio 2.3

## Explicacion

En este ejercicio se utiliza el patron Factory Method para estandarizar la creacion de objetos de notificacion en una plataforma de monitoreo. La interface `canalAlerta` define el contrato común de `enviar(String mensaje)`, y sus implementaciones concretas `consolaAlerta` y `archivoAlerta` presentan comportamientos distintos pero compatibles.

La clase abstracta `fabricaAlerta` declara el metodo factory `crearAlerta()`, y sus subclasses `fabricaConsola` y `fabricaArchivo` sobrescriben este metodo para producir sus respectivos alertadores. Las clases consumidoras interactuan exclusivamente con la interfaz abstracta `canalAlerta`, y la creacion de objetos queda resuelta a traves de los metodos de factory correspondientes.

En el main se demuestra como crear y enviar alertas por consola y archivo mediante sus factorias respectivas, mostrando que el codigo cliente interactua exclusivamente con la interfaz abstracta y que la creacion de objetos se realiza a traves de los metodos de factory.

## Imagen

![imagen de consola](../../imagenes/2imagenejercicio2.3.png)
