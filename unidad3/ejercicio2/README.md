# Ejercicio 2

## Explicacion

En este ejercicio se implementa el patron Factory Method para crear conexiones a diferentes motores de base de datos. La clase abstracta `DatabaseCreator` declara un metodo factory `createConnection()`, y sus subclasses `SQLiteCreator` y `PostgreSQLCreator` sobrescriben este metodo para retornar sus respectivas conexiones configuradas.

La interfaz DatabaseConnection declara el metodo `executeTestQuery()`, el cual cada conector implementa de forma distinta dependiendo del motor de base de datos. En el main se demuestra como obtener una conexion SQLite y una conexion PostgreSQL mediante sus creadores respectivos, mostrando que la logica de negocio que usa la conexion no necesita conocer los detalles de creacion, ya que esta queda encapsulada en los creadores concretos.

## Imagen

![imagen de consola](../../imagenes/2imagenejercicio2.png)
