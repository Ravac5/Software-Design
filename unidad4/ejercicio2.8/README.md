# Ejercicio 2.8

## Explicacion

En este ejercicio se refactoriza un diseño acoplado de gestión de inventario hacia una estructura basada en el patron Observer. En un diseño heredado, la clase de producto o inventario suele contener llamadas directas a módulos concretos como facturación y estadísticas, lo que genera acoplamiento rígido: cualquier cambio en esos receptores obliga a modificar la lógica principal del inventario.

La refactorización elimina esas dependencias directas introduciendo la interface `observadorInventario`, que define el contrato unificado `actualizar(eventoInventario evento)`. La clase abstracta `sujetoInventario` administra la lista de oyentes con una `CopyOnWriteArrayList` y expone métodos para suscribir, desuscribir y notificar observadores, sin conocer implementaciones concretas.

La clase `productoInventario` conserva únicamente la responsabilidad de gestionar su propio stock. Cuando se produce un ingreso o egreso válido, actualiza el stock, crea un `eventoInventario` con los metadatos del cambio y notifica a su lista abstracta de oyentes. No contiene referencias a módulos de facturación ni de estadísticas.

Los módulos `moduloFacturacion` y `moduloEstadisticas` implementan `observadorInventario` y reaccionan de forma independiente al evento recibido. El módulo de facturación genera un registro cuando hay un egreso, mientras que el módulo de estadísticas acumula movimientos e unidades ingresadas/egresadas. La clase principal actúa como punto de composición, registrando los observadores, pero la lógica de negocio del inventario permanece desacoplada de los detalles concretos de los receptores.

## Imagen

![imagen de consola](../../imagenes/3imagenejercicio2.8.png)
