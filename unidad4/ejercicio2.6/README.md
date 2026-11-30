# Ejercicio 2.6

## Explicacion

En este ejercicio se aplica el patron Observer para propagar en tiempo real las variaciones de cotización de divisas a distintos paneles de visualización. La interface `observadorCotizacion` define el contrato común `actualizar(cotizacion cotizacionActualizada)`, que implementan todos los paneles interesados en recibir los cambios.

La clase abstracta `sujetoCotizacion` centraliza la gestión de suscriptores mediante una `CopyOnWriteArrayList`, lo que permite agregar o quitar observadores de forma segura incluso durante el proceso de notificación. Esto evita errores ante modificaciones simultáneas de la lista mientras se envían las actualizaciones.

La clase `cotizacion` encapsula la estructura de datos enviada a los observadores: divisa, valor anterior, valor actual y diferencia porcentual respecto al ciclo anterior. Al recibir este objeto, cada panel dispone de la información necesaria para redibujar o actualizar su vista sin realizar consultas adicionales ni acoplarse al origen de los datos.

La clase concreta `plataformaCambio` actúa como punto centralizado de notificación. Su método `actualizarCotizacion(String divisa, double nuevoValor)` valida la entrada, recupera la cotización anterior de la divisa específica, calcula la diferencia porcentual, genera el nuevo objeto `cotizacion` y lo envía inmediatamente a todos los paneles suscritos.

Los observadores `graficoTendencia`, `tablaConversion` y `alarmaLimite` procesan la misma estructura de cotización con responsabilidades distintas: el gráfico determina la tendencia, la tabla recalcula una conversión base y la alarma evalúa si la variación porcentual supera el umbral configurado. En el main se simulan actualizaciones sucesivas de USD y EUR, se demuestra la notificación inmediata a todos los paneles y se verifica la desuscripción dinámica.

## Imagen

![imagen de consola](../../imagenes/3imagen1ejercicio2.6.png)
![imagen de consola](../../imagenes/3imagen2ejercicio2.6.png)
