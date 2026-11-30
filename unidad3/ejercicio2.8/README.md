# Ejercicio 2.8

## Explicacion

En este ejercicio se refactoriza un diseño acoplado que utilizaba estructuras condicionales anidadas para instanciar manualmente diferentes tipos de importadores de archivos (CSV, XML, JSON) hacia un patrón Factory Method que encapsula la selección y creación del importador adecuado para cada formato. La interface `importadora` declara el metodo `importar(String archivo)` y `getFormato()`, asegurando que cada importador implemente la lectura de los datos correspondiente a su formato.

La clase abstracta `factoradeImportadora` define un metodo template `procesarImportacion(String archivo)` que combina la creacion del objeto importador concreto a traves del metodo abstracto `crearImportadora()` con su uso para procesar el archivo. Este patron encapsula la logica de seleccion y creacion del importador en conjunto con su uso, de modo que el codigo cliente invoca `procesarImportacion()` sin necesidad de conocer los detalles de validacion o creacion.

Las clases `csvimportadora`, `xmlimportadora` y `jsonimportadora` encapsulan por completo la lógica de lectura correspondiente: cada una tiene metodos privados de lectura y parseo específicos para su formato. En el main se demuestra el refactoring: el codigo cliente ahora utiliza factorias en lugar de bloques condicionales if-else if para seleccionar y construir el importador adecuado, resultando en un codigo mas limpio, mantenimiento mas facil y adherencia al principio de responsabilidad única.

## Imagen

![imagen de consola](../../imagenes/2imagenejercicio2.8.png)
