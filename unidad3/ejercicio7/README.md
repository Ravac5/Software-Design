# Ejercicio 7

## Explicacion

En este ejercicio se implementa el patron Factory Method para coordinar la creacion de familias de objetos visuales coherentes bajo un entorno con reglas de diseno especificas. La interface `componentegrafico` define el contrato comun de `renderizar()`, `manejarEvento(String evento)` y `getEstilo()`, asegurando que todos los componentes graficos implementen un contrato estricto de renderizado grafico.

La clase abstracta `factorialografico` declara los metodos factory `crearBoton()` y `crearCampoTexto()`, y un metodo `renderizarComponente()` que encapsula la logica de renderizado. Las subclases `factorosescritoriooscuro` y `factoriamovilminimalista` se especializan en producir componentes con propiedades estéticas homogéneas, garantizando que los componentes generados sean compatibles entre si y no mezclen estilos en pantalla.

En el main el usuario selecciona el estilo visual deseado, y la fábrica correspondiente crea tanto el boton como el campo de texto con las caracteristicas esteticas apropiadas para ese tema. La validacion final confirma que ambos componentes comparten el mismo estilo, evitando mezclas incoherentes en la pantalla.

## Imagen

![imagen de consola](../../imagenes/2imagenejercicio7.png)
