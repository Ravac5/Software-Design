# Ejercicio 2.8

## Explicacion

En este ejercicio se implementa un registro compartido de movimientos de insumos utilizando el patron Singleton. La clase supplyRegistry mantiene una unica instancia con la lista privada de movimientos; los sectores de deposito, consultorios y laboratorio se representan con objetos supplySector que obtienen la misma instancia del registro.

Cada movimiento se guarda en un objeto movement inmutable con codigo de insumo, tipo (entrada o salida), cantidad, sector y fecha. Antes de registrar una salida se calcula el saldo actual del insumo a partir de sus movimientos; si no existe una entrada inicial o la cantidad supera el saldo, la operacion se rechaza. Las cantidades deben ser positivas.

El registro permite consultar el historial completo, filtrar por insumo, por sector o por ambos, y calcular el saldo de cada insumo. Las consultas devuelven copias no modificables y no existen metodos para editar o eliminar movimientos. En el main se cargan saldos iniciales mediante entradas, se registran salidas desde los tres sectores, se consultan los filtros y se comprueban las validaciones.

## Imagen

![imagen de consola](../../imagenes/imagenejercicio2.8.png)
