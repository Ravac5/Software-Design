# Ejercicio 2.1

## Explicacion

En este ejercicio se implementa una configuracion general para una biblioteca utilizando el patron Singleton. La clase libraryConfig tiene sus atributos privados, un constructor privado y un metodo getInstance() con doble verificacion y volatile, por lo que los modulos de prestamos y consultas siempre obtienen la misma instancia.

La configuracion guarda el nombre de la biblioteca, la cantidad maxima de libros por socio y el plazo de devolucion. Los setters validan que el nombre no este vacio y que los valores numericos sean mayores que cero, dejando intactos los valores anteriores cuando la validacion falla. En el main se crean los dos modulos, se comprueba mediante una comparacion de identidad (==) que ambos comparten el mismo objeto, se modifican los valores desde la configuracion y se verifica que los dos modulos reflejan los cambios.

## Imagen

![imagen de consola](../../imagenes/imagenejercicio2.1.png)
