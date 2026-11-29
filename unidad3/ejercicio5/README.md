# Ejercicio 5

## Explicacion

En este ejercicio se aplica el patron Factory Method para controlar la creacion de personajes complejos en un videojuego de rol. La interface `personaje` define el contrato con `mostrarAtributos()` y `getTipo()`, y sus implementaciones concretas `guerrero`, `mago` y `arquero` cada una con sus estadisticas iniciales y armas propias.

La clase abstracta `fabricaPersonaje` declara el metodo factory `crearPersonaje()` y un metodo `asignarArmaInicial()` que encapsula la logica de asignacion automatica del arma despues de crear el personaje. Las subclases `guerreroFactory`, `magoFactory` y `arqueroFactory` sobrescriben `crearPersonaje()` para instanciar sus respectivos personajes, de modo que la logica de asignacion de atributos e inicializacion reside dentro de los productos concretos y las factorias, evitando condicionales gigantescos en el cliente.

En el main se demuestra la creacion de los tres tipos de personajes indicando solo el tipo deseado a la estructura creadora, mostrando que cada uno recibe su vida, ataque, defensa y arma inicial caracteristicos segun su clase.

## Imagen

![imagen de consola](../../imagenes/2imagenejercicio5.png)
