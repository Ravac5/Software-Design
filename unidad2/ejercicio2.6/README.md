# Ejercicio 2.6

## Explicacion

En este ejercicio se implementa una configuracion general para un hospital utilizando el patron Singleton con inicializacion diferida. La clase hospitalConfig utiliza el idiom holder, por lo que la instancia se crea recien en la primera llamada a getInstance(); las llamadas posteriores reutilizan la misma instancia. Un contador interno permite comprobar que el constructor se ejecuta una sola vez.

La configuracion guarda el nombre del hospital, el horario de apertura y cierre y la duracion predeterminada de los turnos. Los setters validan que el nombre no este vacio, que la duracion sea positiva y que el horario de cierre sea posterior al de apertura. El metodo setSchedule permite modificar ambos horarios juntos para evitar estados intermedios invalidos.

En el main se crean los modulos de recepcion y consultorios, se comprueba mediante una comparacion de identidad (==) que comparten la misma configuracion, se modifican los parametros desde recepcion y se verifica que consultorios ve los cambios inmediatamente. Tambien se comprueba que mil llamadas adicionales a getInstance() no crean nuevas instancias.

## Imagen

![imagen de consola](../../imagenes/imagenejercicio2.6.png)
