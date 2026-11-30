# Ejercicio 8

## Explicacion

En este ejercicio se aplica el patron Factory Method para refactorizar un diseño acoplado que utilizaba estructuras condicionales anidadas para instanciar manualmente diferentes tipos de compresores de archivos (ZIP, TAR, GZ). La interface `compresor` define el contrato común de `comprimir(String archivo)` y `getFormato()`, y sus implementaciones concretas `zipCompresor`, `tarCompresor` y `gzCompresor` encapsulan la lógica de cada formato específico.

La clase abstracta `factoradeCompresion` declara el metodo factory `crearCompresor()` y un metodo `procesarCompresion(String archivo)` que combina la creacion del objeto con su uso, de modo que el codigo cliente invoca `procesarCompresion()` sin necesidad de conocer los detalles de creacion. Cada subclase de factory (`zipFactory`, `tarFactory`, `gzFactory`) sobrescribe `crearCompresor()` para instanciar su respectivo compresor, lo que cumple estrictamente con el principio de responsabilidad única al separar la lógica de seleccion de la lógica de compresión.

En el main se demuestra el refactoring: el codigo cliente ahora utiliza factorias en lugar de bloques condicionales if-else if para seleccionar y construir el compresor adecuado, resultando en un codigo más limpio, mantenimiento más fácil y adherencia al principio de responsabilidad única.

## Imagen

![imagen de consola](../../imagenes/2imagenejercicio8.png)
