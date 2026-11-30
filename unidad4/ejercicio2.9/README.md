# Ejercicio 2.9

## Explicacion

En este ejercicio se implementa un motor asíncrono de eventos para monitoreo de servidores, combinando el patron Observer con un bus de eventos centralizado. La interface `observadorEvento` define el contrato unificado `procesar(eventoSistema evento)`, que implementan los microservicios suscriptores.

El evento `eventoSistema` encapsula la información estructurada requerida: tipo de alerta, nivel de severidad, origen y mensaje descriptivo. El enum `tipoAlerta` permite categorizar las incidencias (`CPU_ALTA`, `MEMORIA_INSUFICIENTE`, `FALLO_DISCO`), mientras que `severidad` representa el código de gravedad del evento.

La clase `busEventos` actúa como gestor centralizado. Indexa los suscriptores por tipo de alerta mediante un `ConcurrentMap<tipoAlerta, CopyOnWriteArrayList<observadorEvento>>`, optimizando el enrutamiento para despachar cada evento exclusivamente a los observadores registrados en esa categoría. El despacho se realiza de forma asíncrona mediante un `ExecutorService`, y la estructura concurrente permite gestionar suscripciones bajo alta concurrencia.

Para garantizar robustez, el bus captura las excepciones lanzadas por observadores individuales durante el procesamiento. De esta forma, un fallo en un oyente no interrumpe la notificación al resto de los componentes suscritos. En el main se registran servicios por categoría, se publica un evento de CPU donde un servicio inestable falla, se verifica que el siguiente observador igualmente recibe la alerta, y se comprueba el filtrado por tipo y la desuscripción dinámica.

## Imagen

![imagen de consola](../../imagenes/3imagenejercicio2.9.png)
