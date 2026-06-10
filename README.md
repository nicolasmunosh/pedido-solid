# pedidos-solid

Proyecto desarrollado en Java para aplicar los principios SOLID mediante un sistema de procesamiento de pedidos.

## Descripción

El proyecto implementa un caso de uso para procesar pedidos aplicando descuentos, guardar la información del pedido y notificar al cliente. El diseño sigue los principios SOLID para garantizar un código mantenible, extensible y desacoplado.

## Principios SOLID aplicados

### Single Responsibility Principle (SRP)
Cada clase tiene una única responsabilidad.

### Open/Closed Principle (OCP)
Las políticas de descuento pueden extenderse sin modificar el servicio principal.

### Liskov Substitution Principle (LSP)
Las implementaciones de PoliticaDescuento pueden sustituirse entre sí.

### Interface Segregation Principle (ISP)
Las interfaces son pequeñas y específicas.

### Dependency Inversion Principle (DIP)
El servicio depende de abstracciones y no de implementaciones concretas.

## Clases e Interfaces

### Pedido
Representa la información de un pedido.

### ProcesarPedidoUseCase
Define el contrato para procesar pedidos.

### ProcesarPedidoService
Implementa la lógica principal del procesamiento.

### PedidosRepository
Abstracción para almacenar pedidos.

### PedidosRepositoryMemoria
Implementación simple del repositorio.

### NotificadorPedido
Abstracción para enviar notificaciones.

### EmailNotificador
Implementación de notificación por correo.

### PoliticaDescuento
Abstracción para calcular descuentos.

### DescuentoClienteRegular
Aplica descuento para clientes regulares.

### DescuentoClienteVip
Aplica descuento para clientes VIP.

## Instrucciones de ejecución

1. Abrir el proyecto en IntelliJ IDEA.
2. Ejecutar la clase Main.java.
3. Verificar la salida en consola.

## Resultado esperado

Valor final: 80000.0

Pedido guardado: Nicolas

Correo enviado a Nicolas
