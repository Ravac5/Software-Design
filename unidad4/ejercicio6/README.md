# Ejercicio 6

## Explicacion

En este ejercicio se aplica el patron Observer para propagar en tiempo real las cotizaciones de un activo financiero hacia distintos paneles de inversionistas. La interface `observadorCotizacion` declara el metodo comun `actualizar(cotizacion cotizacion)`, de modo que todos los paneles reciben el mismo objeto de cotizacion ya calculado.

La clase `cotizacion` es inmutable: todos sus campos son `final` y solo se exponen mediante getters. Esto permite compartir una unica instancia entre todos los observadores sin copiar datos ni sobrecargar la memoria, y evita que un panel modifique la informacion recibida.

La clase abstracta `sujetoCotizacion` administra la lista de suscriptores con `CopyOnWriteArrayList`, una estructura pensada para escenarios donde la lista se recorre con frecuencia y puede ser modificada por otro hilo durante el envio. Asi, suscribir o desuscribir un panel mientras se notifica no provoca errores de modificacion concurrente.

La clase concreta `activoFinanciero` mantiene el precio actual del activo. En `actualizarPrecio()` calcula la variacion porcentual respecto al valor anterior, construye la `cotizacion` y la envia inmediatamente a todos los paneles suscritos. Los paneles `panelGraficoLineas`, `panelTablaResumen` y `panelAlertasVolatilidad` reaccionan de forma distinta: el grafico muestra la tendencia, la tabla presenta el resumen y el panel de alertas solo emite un aviso cuando la variacion supera su umbral configurado.

En el main se actualiza el precio varias veces, se observa el calculo de la variacion porcentual, se desuscribe el panel de tabla y se comprueba que los paneles restantes siguen recibiendo las notificaciones.

## Imagen

![imagen de consola](../../imagenes/3imagenejercicio6.png)
