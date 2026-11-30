# Ejercicio 2.1

## Explicacion

En este ejercicio se introduce el patron Factory Method con un caso de uso sencillo: la generacion de perfiles de usuario para una red social universitaria. La interface `perfil` define el contrato comun de `getRol()` y `getPermisos()`, y sus implementaciones concretas `estudiante` y `docente` cada una con su rol y permisos caracteristicos.

La clase abstracta `fabricaPerfiles` declara el metodo factory `crearPerfil()`, y sus subclases `fabricaEstudiante` y `fabricaDocente` sobrescriben este metodo para instanciar sus respectivos perfiles. El codigo cliente (`main`) no utiliza operadores de instanciacion directa (`new estudiante()` o `new docente()`), sino que invoca el metodo factory abstracto `crearPerfil()` a traves de las factorias concretas, lo que encapsula la logica de creacion y permite agregar nuevos tipos de perfiles en el futuro sin modificar el codigo cliente.

En el main se demuestra la creacion de perfiles de estudiante y docente indicando solo el tipo deseado a la estructura creadora, mostrando que cada uno recibe su rol y permisos segun su clase, y que el codigo cliente trabaja exclusivamente con la interfaz `perfil`.

## Imagen

![imagen de consola](../../imagenes/2imagenejercicio2.1.png)
