# Ejercicio 7

## Explicacion

En este ejercicio se implementa un Observer con suscripciones filtradas por categoria tematica para un portal de noticias digital. La interface `observadorNoticias` declara el metodo comun `recibir(noticia noticia)`, de modo que todos los lectores reciben el objeto de la noticia publicada.

La clase `noticia` es inmutable y contiene el titulo, la categoria y el autor del articulo. La enumeracion `categoriaNoticia` define los topicos disponibles: `TECNOLOGIA`, `DEPORTES` y `ECONOMIA`.

La clase `gestorPublicaciones` actua como intermediario central de eventos filtrados por clave tematica. Mantiene un mapa de `categoriaNoticia` a listas de observadores, por lo que cada lector solo queda registrado en las categorias que le interesan. El metodo `publicar()` busca la lista correspondiente a la categoria de la noticia y notifica exclusivamente a esos suscriptores.

La clase `lector` implementa `observadorNoticias` y representa la bandeja de avisos de un usuario. En el main se registran tres lectores en distintas categorias, se publican noticias de cada topico y se comprueba que cada aviso llega solo a los suscriptores correspondientes. Luego se cancelan algunas suscripciones y se publican nuevas noticias para verificar el filtrado selectivo y el caso de una categoria sin suscriptores.

## Imagen

![imagen de consola](../../imagenes/3imagenejercicio7.png)
