# Ejercicio 2.10

## Explicacion

En este ejercicio se implementa un Observer de grado empresarial para la auditoría de riesgo en cuentas corporativas. La interface `observadorRegulatorio` define el contrato común `procesar(eventoRiesgo evento)` y expone el nombre de la entidad, permitiendo que el sujeto observable notifique a subsistemas regulatorios sin acoplarse a implementaciones concretas.

La clase `cuentaCorporativa` actúa como sujeto observable. Encapsula los datos sensibles de la cuenta y su nivel de riesgo, exponiendo la modificación únicamente mediante `actualizarNivelRiesgo(...)`, método sincronizado para controlar la ejecución secuencial ante entornos concurrentes. La lista de observadores se gestiona con `CopyOnWriteArrayList`, lo que garantiza seguridad en escenarios multihilo complejos durante altas, bajas y recorridos de notificación.

Ante cada cambio de riesgo, el sujeto genera un `eventoRiesgo` inmutable con los datos relevantes y notifica secuencialmente a todos los observadores regulatorios obligatorios. Cada notificación se ejecuta dentro de un bloque de aislamiento de errores: si un subsistema falla, la excepción se captura, se registra la incidencia y la notificación continúa con los demás observadores, evitando fallos en cascada.

El resultado de la operación se consolida en un `registroAuditoria` inmutable, que contiene la cuenta, el cambio de nivel, la marca de tiempo y una lista no modificable de `resultadoNotificacion`. Cada resultado indica qué entidad fue notificada exitosamente y cuál reportó una incidencia de procesamiento. En el main se demuestra una notificación exitosa, una falla aislada en el subsistema regulatorio internacional y la verificación de inmutabilidad del registro de auditoría.

## Imagen

![imagen de consola](../../imagenes/3imagenejercicio2.10.png)
