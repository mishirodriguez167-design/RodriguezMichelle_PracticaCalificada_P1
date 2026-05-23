# PRACTICA CALIFICADA 01 - PATRONES DE DISEÑO

## Estudiante:
Rodriguez Rodriguez Michelle Antonella
## 1. Descripción del problema abordado:
El presente proyecto desarrolla una tienda virtual funcional desde consola que simula el proceso básico de compra en un sistema de comercio electrónico, permitiendo agregar productos a un carrito, aplicar descuentos, seleccionar métodos de pago y generar notificaciones automáticas al confirmar una compra. La solución busca demostrar cómo los patrones de diseño Strategy, Adapter y Observer contribuyen a construir aplicaciones más organizadas, flexibles y fáciles de mantener, resolviendo problemas relacionados con la gestión dinámica de promociones, la integración de servicios de pago externos y la automatización de notificaciones dentro de un entorno de Programación Orientada a Objetos.


## 2. Explicación breve de cada patrón dentro del contexto de la tienda:
### 2.1. Patrón Strategy:
Este patrón permite encapsular cada algoritmo de descuento en clases independientes, facilitando el cambio dinámico de comportamiento sin modificar la lógica principal del sistema. Gracias a ello, la tienda puede incorporar nuevas promociones en el futuro de manera sencilla y escalable.

### 2.2. Patrón Adapter:
En el proyecto, el sistema de la tienda trabaja mediante una interfaz común de procesamiento de pagos, mientras que servicios externos, como PayPal, poseen métodos propios que no pueden utilizarse directamente. El Adapter actúa como un puente entre ambos componentes, permitiendo que el sistema procese pagos externos sin alterar la arquitectura interna de la tienda. Esto mejora la interoperabilidad y facilita la integración de nuevas plataformas de pago.

### 2.3. Patrón Observer:
El patrón Observer se emplea para automatizar las notificaciones generadas después de confirmar una compra. Una vez realizada la orden, distintos componentes del sistema deben reaccionar simultáneamente, como el envío de correos al cliente, la actualización del inventario y la notificación al administrador. Mediante este patrón, todos los observadores registrados reciben automáticamente la notificación del evento ocurrido, evitando dependencias directas entre los componentes. Esto permite que el sistema sea más flexible, modular y fácil de ampliar con nuevos tipos de notificaciones en el futuro.


## 3. Ejemplo de salida en consola:
```txt
Laptop agregado al carrito.
Mouse agregado al carrito.
Auriculares agregado al carrito.

Total original: S/ 3340.0
Descuento aplicado: 10.0%

Compra confirmada por S/ 3006.0

Pago realizado con Paypal: PEN 3006.0

Enviando correo al cliente...
Actualizando inventario...
Notificando al administrador...