# Ejercicio 2.8

## Explicacion

En este ejercicio se refactoriza un diseño acoplado que utilizaba estructuras condicionales anidadas para instanciar manualmente diferentes tipos de importadores de archivos (CSV, TAR, GZ) hacia un patrón Factory Method que gestiona la creación de componentes generadores de reportes aplicando reglas de negocio especficas por formato. La interface `importadora` declara el metodo `importar(String archivo)` y `getFormato()`, asegurando que cada importador implemente una lectura previa de los datos financieros antes de realizar la exportacion efectiva.

La clase abstracta `factoradeImportadora` define un metodo template `procesarImportacion(String archivo)` que combina la validacion interna con la creacion del objeto importador concreto a traves del metodo abstracto `crearImportador()`. Este patron encapsula la logica de negocio (validacion) en conjunto con la creacion del objeto, de modo que el codigo cliente invoca `procesarImportacion()` sin necesidad conocer los detalles de validacion o creacion.

Las clases `csvimportadora`, `xmlimportadora` y `jsonimportadora` encapsulan por completo la lgica de lectura correspondiente: cada una tiene metodos privados de lectura y parseo específicos para su formato. En el main se demuestra el refactoring: el codigo cliente ahora utiliza factorias en lugar de bloques condicionales if-else if para seleccionar y construir el importador adecuado, resultando en un codigo mas limpio, mantenimiento mas facil y adherencia al principio de responsabilidad única.

## Imagen

![imagen de consola](../../imagenes/2imagenejercicio2.8.png)
