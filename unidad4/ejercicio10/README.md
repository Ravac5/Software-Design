# Ejercicio 10

## Explicacion

En este ejercicio se desarrolla un Observer de grado empresarial para notificar cambios en el perfil de riesgo de un cliente bancario a los subsistemas regulatorios obligatorios. La interface `observadorRegulatorio` declara el nombre del observador y el metodo `notificarCambio(perfilRiesgo perfil)`, de modo que todos los subsistemas comparten un contrato unico.

La clase `perfilRiesgo` es inmutable y transporta el identificador del cliente y los niveles de riesgo anterior y nuevo. La clase `registroNotificacion` tambien es inmutable: guarda el momento del evento, la lista de observadores notificados con exito y la lista de incidencias ocurridas, ademas de ofrecer `huboIncidencias()` para consultar el resultado.

La clase abstracta `sujetoRegulatorio` gestiona la lista de observadores con `CopyOnWriteArrayList`, lo que permite suscribir o desuscribir mientras otro hilo realiza una notificacion. El metodo `notificarObservadores()` recorre la lista de forma secuencial y envuelve cada llamada en un `try/catch` individual: si un subsistema falla, la incidencia se registra y la notificacion continua con los demas.

La clase concreta `clienteRiesgo` protege su estado con metodos `synchronized` y valida que el nuevo nivel sea distinto al actual antes de disparar el evento. Los subsistemas `sistemaCumplimientoLegal`, `sistemaPrevencionLavado` y `sistemaReportesRegulatorios` ejecutan sus acciones regulatorias, mientras que `sistemaAuditoriaExterna` lanza una excepcion intencional para demostrar el aislamiento de fallos.

En el main se actualiza el nivel de riesgo varias veces, se imprime el registro inmutable de cada notificacion y se comprueba que un fallo en la auditoria externa no impide la ejecucion de los demas observadores. Finalmente se desuscribe la auditoria y se realiza una ultima actualizacion sin incidencias.

## Imagen

![imagen de consola](../../imagenes/3imagenejercicio10.png)
