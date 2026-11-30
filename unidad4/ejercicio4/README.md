# Ejercicio 4

## Explicacion

En este ejercicio se diseña un Observer funcional para notificar automaticamente al departamento de compras y al sistema de marketing cuando el inventario de un producto cae por debajo de un umbral minimo. La interface `observadorStock` declara el metodo comun `actualizar(String producto, int stockActual, int stockMinimo)`, de modo que cada observador recibe los datos necesarios para decidir que accion tomar.

La clase abstracta `sujetoStock` administra la lista de departamentos suscritos y expone `suscribir()`, `desuscribir()` y `notificarObservadores()`. La clase concreta `producto` encapsula los datos de inventario en campos privados (`nombre`, `stock` y `stockMinimo`) y solo permite modificarlos a traves de operaciones controladas como `vender()` y `reabastecer()`, protegiendolos contra cambios externos no autorizados.

Despues de cada venta, `producto` evalua la condicion `stock < stockMinimo` y solo entonces dispara la notificacion. Los observadores `departamentoCompras` y `sistemaMarketing` reaccionan de forma distinta a los mismos datos: compras calcula una cantidad de reabastecimiento y marketing decide entre activar una campana de liquidacion o pausarla si el producto esta agotado.

En el main se simulan varias ventas, se comprueba que no hay alertas mientras el stock esta en el minimo o por encima, se genera una alerta al bajar del umbral, se reabastece el producto y finalmente se desuscribe marketing para demostrar que solo los departamentos interesados reciben la notificacion.

## Imagen

![imagen de consola](../../imagenes/3imagenejercicio4.png)
