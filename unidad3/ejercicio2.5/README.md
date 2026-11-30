# Ejercicio 2.5

## Explicacion

En este ejercicio se aplica el patron Factory Method para controlar la creacion de enemigos complejos en un videojuego de accion. La interface `enemigo` define el contrato comun con `getSalud()`, `getDaño()`, `getVelocidad()` y `getTipo()`, y sus implementaciones concretas `soldadoRaso` y `droneCombate` cada una con sus atributos de salud, ataque y velocidad propios.

La clase abstracta `fabricaEnemigos` declara el metodo factory `crearEnemigo()`, y sus subclases `fabricaSoldadoRaso` y `fabricaDroneCombate` sobrescriben este metodo para instanciar sus respectivos enemigos, de modo que la logica de asignacion de atributos iniciales reside dentro de los productos concretos y las factorias, evitando condicionales gigantescos en el cliente.

En el main se demuestra la creacion de los dos tipos de enemigos indicando solo el tipo deseado a la estructura creadora, mostrando que cada uno recibe sus atributos caracteristicos de salud, ataque y velocidad segun su clase, y que el codigo cliente trabaja exclusivamente con la interfaz `enemigo`.

## Imagen

![imagen de consola](../../imagenes/2imagenejercicio2.5.png)
