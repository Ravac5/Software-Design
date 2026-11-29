# Ejercicio 10

## Explicacion

En este ejercicio se desarrolla un Factory Method robusto de grado empresarial para la emisión de comprobantes fiscales electrónicos. La interface `comprobanteFiscal` define el contrato común de `getNumeroAutorizacion()`, `getSelloDigital()`, `getFormatoXML()` y `validarIntegridad()`, asegurando que todos los documentos fiscales implementen las propiedades requeridas por las normativas tributarias.

La clase abstracta `factoriaComprobanteFiscal` declara el metodo factory `crearComprobante()` y un metodo `validarDatosObligatorios(String pais, String rfc, String fecha)` que valida la presencia de datos jurisdiccionales críticos antes de permitir la creación del documento. Este patrón combina la fábrica method con validación previa, impidiendo la creación de documentos fiscales si los datos obligatorios de la jurisdicción no están presentes en el contexto de la solicitud, cumpliendo con la restricción técnica de impedir la creación si faltan datos.

Las factorías concretas `factoriaComprobanteMX` y `factoriaComprobanteAR` sobrescriben `crearComprobante()` para generar comprobantes con reglas específicas de cada país: el MX genera CFDI con validación criptográfica simulada y el AR genera factura con formato AFIP. Cada factoría encapsula por completo la lógica de formato y firma digital correspondiente a su jurisdicción.

El código cliente (`main`) solicita la creación de comprobantes indicando solo el país deseado a la estructura creadora, y la validación de datos obligatorios se realiza a través del método `validarDatosObligatorios()` en la clase base, rechazando adecuadamente las solicitudes con datos incompletos. La salida demuestra la generación exitosa de comprobantes para ambos países, incluyendo número de autorización, sello digital, formato XML y validación de integridad.

## Imagen

![imagen de consola](../../imagenes/2imagenejercicio10.png)
