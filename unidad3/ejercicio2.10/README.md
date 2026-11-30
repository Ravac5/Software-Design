# Ejercicio 10

## Explicacion

En este ejercicio se desarrolla un Factory Method robusto de grado empresarial para la emisión de títulos de propiedad electrónicos. La interface `tituloPropiedad` define el contrato común de `getCodigoValidacion()`, `getFirmaDigital()`, `getFormatoDocumento()` y `validarIntegridad()`, asegurando que todos los documentos tributarios implementen las propiedades requeridas por las normativas registrales.

La clase abstracta `factoradiaTitulo` declara el metodo factory `crearTitulo()` y un metodo `validarDatosObligatorios(String jurisdiccion, String identificacion, String fecha)` que valida la presencia de datos jurisdiccionales críticos antes de permitir la creación del documento. Este patrón combina la fábrica method con validación previa, impidiendo la creación de documentos fiscales si los datos obligatorios de la jurisdicción no están presentes en el contexto de la solicitud, cumpliendo con la restricción técnica de impedir la creación si faltan datos.

Las factorías concretas `factoriaTituloFederal` y `factoriaTituloEstatal` sobrescriben `crearTitulo()` para generar títulos con reglas específicas de cada jurisdicción: el Federal genera títulos con formato A4 y validación criptográfica, y el Estatal genera títulos con formato Carta. Cada factoría encapsula por completo la lógica de formato y firma digital correspondiente a su jurisdicción.

El código cliente (`main`) solicita la creación de títulos de propiedad indicando solo la jurisdicción deseada a la estructura creadora, y la validación de datos obligatorios se realiza a través del método `validarDatosObligatorios()` en la clase base, rechazando adecuadamente las solicitudes con datos incompletos. En el main se demuestra la generación exitosa de títulos para ambas jurisdicciones, incluyendo código de validación, firma digital, formato de documento y validación de integridad.

## Imagen

![imagen de consola](../../imagenes/2imagenejercicio10.png)
