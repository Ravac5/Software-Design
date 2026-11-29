# Ejercicio 2.3

## Explicacion

En este ejercicio se implementa un catalogo compartido de libros utilizando el patron Singleton. La clase bookCatalog mantiene una unica instancia y un mapa privado de libros; la pantalla del personal y la pantalla de consulta obtienen siempre la misma instancia, por lo que los cambios se ven reflejados de inmediato.

Cada libro se guarda en un objeto book inmutable con codigo, titulo, autor y cantidad de ejemplares. El catalogo rechaza codigos duplicados, titulos vacios y cantidades negativas. La busqueda se puede realizar por titulo o autor, y la cantidad de ejemplares se actualiza reemplazando el libro por una nueva version con la cantidad indicada.

En el main se crean las dos pantallas, se comprueba mediante una comparacion de identidad (==) que comparten el mismo catalogo, se agregan libros desde la pantalla del personal y se consultan desde la pantalla de consulta sin volver a cargar los datos. Tambien se actualiza la cantidad de ejemplares, se realizan busquedas por titulo y autor, y se comprueban las validaciones.

## Imagen

![imagen de consola](../../imagenes/imagenejercicio2.3.png)
