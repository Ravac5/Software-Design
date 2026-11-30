# Ejercicio 2.2

## Explicacion

En este ejercicio se aplica el patron Factory Method para encapsular la lógica de selección y construcción de objetos con interfaces similares pero comportamientos subyacentes distintos. La interfaz `almacenamiento` declara los métodos `guardar(String archivo, String contenido)` y `recuperar(String archivo)`, y sus implementaciones concretas `almacenamientoLocal` y `almacenamientoNube` presentan comportamientos distintos para disco local y almacenamiento en la nube respectivamente.

La clase abstracta `creadorAlmacenamiento` declara el método factory `crearAlmacenamiento()`, y sus subclasses `creadorAlmacenamientoLocal` y `creadorAlmacenamientoNube` sobrescriben este método para retornar sus respectivos conectores. La lógica que decide qué creador instanciar (en el main separada del negocio) está aislada de la lógica de negocio que gestiona los archivos, cumpliendo la restricción técnica.

En el main se demuestra cómo el cliente solicita el tipo de almacenamiento deseado a la estructura creadora, obteniendo el conector configurado sin necesidad de conocer las clases concretas, y se comprueba que ambos tipos de almacenamiento cumplen la misma interfaz pero con comportamientos subyacentes distintos.

## Imagen

![imagen de consola](../../imagenes/2imagenejercicio2.2.png)
