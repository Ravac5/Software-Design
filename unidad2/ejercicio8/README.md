# Ejercicio 8

## Explicacion

Este ejercicio refactoriza un diseño en el que los consumidores llamaban estáticamente a PaymentGateway.getInstance(). Ahora PaymentGateway es una interfaz con el método pay, y CheckoutService recibe una implementación por constructor, de modo que solo depende del contrato. Para probarlo alcanza con crear un doble de prueba que implemente PaymentGateway (por ejemplo FakePaymentGateway) y pasárselo a CheckoutService, sin tocar la pasarela real. La instancia única se conserva dentro de PaymentGatewayImpl (constructor privado y getInstance), pero getInstance() se invoca únicamente en el punto de composición (main).

## Imagen

![imagen de consola](../../imagenes/imagenejercicio8.png)
