# Tienda Virtual

Este proyecto es una aplicación de tienda virtual desarrollada con Spring Boot que demuestra el uso de patrones de diseño como **Decorator** y **Facade** para gestionar el procesamiento de órdenes y notificaciones.

## Arquitectura del Proyecto

La aplicación está estructurada en los siguientes paquetes principales:

- `decorator/`: Implementación del patrón Decorator para el servicio de órdenes.
- `facade/`: Implementación del patrón Facade para simplificar las notificaciones.
- `DecoratorConfig.java`: Configuración de Spring para construir la cadena de decoradores.

## Patrón Decorator

El patrón Decorator permite agregar responsabilidades adicionales a un objeto dinámicamente, sin modificar su estructura base. En este proyecto, se utiliza para enriquecer el servicio de procesamiento de órdenes con validación, logging y auditoría.

### Composición de la Cadena de Decoradores

La cadena se construye en `DecoratorConfig` de la siguiente manera:

1. **AuditoriaDecorator**: Registra el inicio de la auditoría y luego audita el resultado final de la orden procesada.
2. **ValidacionDecorator**: Valida que el ID de la orden no esté vacío y que el monto esté dentro del rango permitido (1000 a 50,000,000).
3. **LoggingDecorator**: Registra el inicio del procesamiento, mide el tiempo y registra el resultado.
4. **OrdenServicioBase**: Servicio base que procesa la orden y devuelve "PROCESADA:<ordenId>".

La cadena completa es: `AuditoriaDecorator` → `ValidacionDecorator` → `LoggingDecorator` → `OrdenServicioBase`.

Cada decorador implementa la interfaz `OrdenServicio` y envuelve otro `OrdenServicio`, permitiendo composición flexible.

### Ejemplo de Log de Ejecución

Cuando se procesa una orden válida, el log muestra las capas en orden:

```
[AUDITORIA] Iniciando auditoria para orden ORD-001
[VALIDACION] Orden ORD-001 validada correctamente.
[LOG] Iniciando procesamiento: ORD-001
BASE: Procesando orden ORD-001 por $50000.0
[LOG] Completado en 1ms. Resultado: PROCESADA:ORD-001
[AUDITORIA] 2026-03-23T... — Orden: ORD-001 — Resultado: PROCESADA:ORD-001
```

## Patrón Facade

El patrón Facade proporciona una interfaz simplificada para un conjunto de interfaces en un subsistema. En este proyecto, `NotificacionFacade` oculta la complejidad de enviar notificaciones a través de múltiples canales (email, SMS, push).

### Uso del Facade

Con una sola llamada a `notificarCompraExitosa()`, el cliente puede enviar notificaciones por los tres canales:

```java
notificacionFacade.notificarCompraExitosa(correo, telefono, pushToken, ordenId);
```

Esto invoca internamente:
- `EmailService.enviar()`
- `SMSService.enviar()`
- `PushService.enviar()`

## Pruebas

Las pruebas están en `DecoratorTest.java` y cubren:
- Procesamiento de órdenes válidas.
- Propagación de excepciones para órdenes inválidas.
- Funcionamiento individual de decoradores.

Ejecuta las pruebas con: `./mvnw test`

## Cómo Ejecutar

1. Clona el repositorio.
2. Ejecuta `./mvnw spring-boot:run` para iniciar la aplicación.
3. Las pruebas se pueden ejecutar con `./mvnw test`.

## Dependencias

- Spring Boot
- JUnit 5 para pruebas
