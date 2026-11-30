# Ejercicio 4

## Explicacion

En este ejercicio se diseña un Factory Method que gestiona la creacion de componentes generadores de reportes aplicando reglas de negocio especficas por formato. La interfaz `reportExporter` declara el metodo `validateAndExport(String[] data)` y `getFormatName()`, asegurando que cada exportador implemente una validacion previa de los datos financieros antes de la exportacion efectiva.

La clase abstracta `reportExporterFactory` define un metodo template `exportReport(String[] data)` que combina la validacion interna con la creacion del objeto exportador concreto a traves del metodo abstracto `createExporter()`. Este patron encapsula la logica de negocio (validacion) en conjunto con la creacion del objeto, de modo que el codigo cliente invoca `exportReport()` sin necesidad de conocer los detalles de validacion o creacion.

Las clases `pdfExporter` y `csvExporter` encapsulan por completo la lógica de formato correspondiente: cada una tiene metodos privados de validacion y exportacion específicos para su formato. En el main se demuestra exportar el mismo conjunto de datos financieros en ambos formatos mediante sus factorias respectivas.

## Imagen

![imagen de consola](../../imagenes/2imagenejercicio4.png)
