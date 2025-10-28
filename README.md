# Patrones de Diseño en Java  
## 1. Builder (Pizzería)  
## 2. Observer (Broker / Bolsa)

---

## 1. Ejercicio Pizzería (Patrón Builder fluido)

### Objetivo
Modelar la creación de pizzas de forma flexible usando el patrón Builder (constructor).  
El objetivo es:
- Poder definir pizzas base (Hawaiana, Vegetariana…).
- Permitir personalización (tamaño, tipo de masa, ingredientes extra).
- Evitar constructores con mil parámetros.
- Producir objetos inmutables una vez creados.

## 2. Ejercicio Broker Firm

### Objetivo
Simular un sistema de avisos de mercado bursátil usando el patrón de diseño **Observer**.

La idea es simple:
- Existe una entidad que genera eventos del mercado (sube/baja una acción, alerta de precio, etc.).
- Hay observadores (brokers) que están suscritos y reciben esas alertas automáticamente.
- Cuando el mercado publica una novedad, todos los brokers suscritos son notificados.

Esto evita que cada broker tenga que estar preguntando todo el rato “¿ha pasado algo ya?” y mantiene bajo acoplamiento entre productor y consumidores.

## Tecnologías usadas

- **Java 21**  
- **IntelliJ IDEA**  
- **GitHub**  
