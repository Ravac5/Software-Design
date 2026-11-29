# Ejercicio 10

## Explicacion

En este ejercicio se implementa un auditor central de seguridad utilizando el patron Singleton. La clase securityAudit es final, tiene una unica instancia creada de forma segura y su constructor privado esta protegido con un AtomicBoolean, por lo que un intento de crear otra instancia por reflexion lanza una excepcion. Tambien se bloquea la clonacion y, como la clase implementa Serializable, readResolve devuelve siempre la instancia existente para que la deserializacion no genere un duplicado.

Cada evento de auditoria se guarda como un objeto auditEvent inmutable con numero de secuencia, marca temporal, identificador de sesion, accion, hash anterior y hash propio. La secuencia se asigna dentro de un ReentrantLock, lo que garantiza un orden cronologico estricto aunque varios hilos registren eventos al mismo tiempo; ademas, la marca temporal se ajusta para que nunca retroceda. La traza se almacena en una CopyOnWriteArrayList, que permite lecturas concurrentes sin bloquear las escrituras.

Para detectar alteraciones, cada evento encadena el hash SHA-256 del evento anterior. El metodo verifyIntegrity() recorre la traza y recalcula la cadena, mientras que getAuditTrail() devuelve una copia no modificable y getTotalRecords() informa la cantidad de registros almacenados. En el main se registran eventos desde varios hilos, se comprueba que getInstance() devuelve la misma instancia, se imprime la traza completa y se demuestra que la reflexion, la deserializacion y la clonacion no pueden duplicar el Singleton.

## Imagen

![imagen de consola](../../imagenes/imagenejercicio10.png)
