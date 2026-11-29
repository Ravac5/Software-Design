# Ejercicio 2.9

## Explicacion

En este ejercicio se implementa una cola compartida de impresion administrativa utilizando el patron Singleton. La clase printManager utiliza el idiom holder para crear la instancia de forma segura ante solicitudes concurrentes y protege la cola, la lista de procesados y el conjunto de identificadores conocidos con un ReentrantLock.

Cada documento se guarda en un objeto printJob inmutable con identificador unico, nombre, sector y cantidad de paginas. El identificador se registra al encolar, por lo que un documento duplicado se rechaza. La cola es FIFO, de modo que los documentos se procesan en el mismo orden en que fueron incorporados. La impresion se simula imprimiendo un mensaje por cada trabajo.

En el main se crean diez hilos que envian tres documentos cada uno, totalizando treinta documentos. Se comprueba que todos los hilos obtuvieron la misma instancia, se intenta encolar un documento duplicado y luego se procesa la cola completa de forma secuencial. Finalmente se verifica que cada documento se proceso exactamente una vez y se emite un informe con el total de trabajos, paginas y documentos por sector.

## Imagen

![imagen de consola](../../imagenes/imagen1ejercicio2.9.png)
![imagen de consola](../../imagenes/imagen2ejercicio2.9.png)
![imagen de consola](../../imagenes/imagen3ejercicio2.9.png)
