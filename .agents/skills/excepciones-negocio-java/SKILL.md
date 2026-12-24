---
name: excepciones-negocio-java
description: Convenciones y buenas practicas para excepciones de dominio con codigoError, validaciones defensivas tempranas y control centralizado de errores en Java.
---

# Excepciones de Negocio y Control Centralizado en Java

Aplica estas reglas al diseñar, implementar o revisar clases de dominio, validadores y controladores de errores en proyectos Java orientados a objetos.

## 1. Convencion de excepciones de dominio con `codigoError`

- Toda excepcion verificada de negocio debe heredar de una clase base de dominio (por ejemplo `NegocioException`) que encapsule un `codigoError` estable en mayusculas (ej. `STOCK_INSUFICIENTE`) y un mensaje claro para el usuario/cliente.
- Las subclases de dominio deben conservar atributos inmutables (`final`) con el contexto del fallo y exponer getters para que el controlador pueda construir respuestas consistentes.
- Usa `Locale.US` al formatear numeros decimales en mensajes y resumenes (`String.format(Locale.US, ...)`).

## 2. Validaciones defensivas tempranas

- Valida las precondiciones de entrada **al inicio del metodo** (fail-fast) antes de ejecutar reglas de negocio o calculos:
  - Cadenas obligatorias (`producto == null || producto.trim().isEmpty()`).
  - Cantidades y montos positivos (`cantidad <= 0`, `precioUnitario <= 0`).
- Lanza excepciones de validacion de entrada (`DatosPedidoInvalidosException` con el nombre del `campo` afectado) separadas de las excepciones de reglas de negocio (`StockInsuficienteException`).

## 3. Control centralizado sin trazas internas expuestas

- Centraliza el manejo de excepciones en un unico punto (`ControladorErroresCentral`) en lugar de duplicar bloques `try-catch` en cada metodo de negocio.
- Ordena los bloques `catch` de **mayor a menor especificidad** (primero `StockInsuficienteException`, luego `DatosPedidoInvalidosException` y finalmente `NegocioException`).
- Devuelve mensajes limpios y codificados (`[200 OK]`, `[400 CAMPO]`, `[409 CODIGO]`, `[422 CODIGO]`) **sin exponer `printStackTrace()` ni detalles internos** al usuario final.

## 4. Practicas estrictamente prohibidas

- **Prohibido dejar bloques `catch` vacios** (ni siquiera con solo comentarios): toda excepcion capturada debe manejarse o propagarse explicitamente.
- **Prohibido lanzar `throw new Exception(...)` generico**: utiliza siempre una excepcion de negocio o validacion concreta.
- **Prohibido capturar `Throwable` o `Error`** en logica de aplicacion.
