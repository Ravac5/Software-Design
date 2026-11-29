# Ejercicio 2.2

## Explicacion

En este ejercicio se implementa un registro centralizado de actividades para una biblioteca utilizando el patron Singleton. La clase activityLog mantiene una unica instancia y una coleccion privada de eventos; los sectores de prestamos, devoluciones y atencion a socios registran sus actividades en ese mismo registro.

Cada evento se guarda en un objeto activity inmutable con fecha, hora, sector y descripcion. El historial se devuelve en el orden en que se incorporaron los eventos, se puede filtrar por sector y se puede consultar la cantidad total de registros. Las consultas devuelven copias no modificables de la coleccion, por lo que no es posible alterar el registro desde afuera.

En el main se crean los tres sectores, se comprueba mediante una comparacion de identidad (==) que todos comparten la misma instancia, se registran actividades, se muestra el historial completo, se filtra por sector y se comprueba que las consultas no permiten modificar la coleccion interna.

## Imagen

![imagen de consola](../../imagenes/imagenejercicio2.2.png)
