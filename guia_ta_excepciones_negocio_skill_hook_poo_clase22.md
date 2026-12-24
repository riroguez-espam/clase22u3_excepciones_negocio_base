# Guia de Trabajo Autonomo (TA) — Excepciones de Negocio, Skill y Hook Python (POO Sesion 22)

**Asignatura:** Programacion Orientada a Objetos (`CDS-0201`) — Unidad 3, Semana 11  
**Fecha:** Miercoles 23 de diciembre de 2026 | **Docente:** Ing. Luiggi Alexander Jalca Saltos

## Parte 1 — Guia Visual y 2 Ejercicios Sencillos de Preguntas (Responder en el informe)

### Tabla guia resuelta — Casos de prueba de `Main.java` (solo referencia)
Esta tabla **ya esta resuelta como guia visual** (no es necesario llenarla ni copiarla):

| Caso | Entradas enviadas | Excepcion lanzada | Salida real en consola |
| :-: | :--- | :--- | :--- |
| `1` | `("TECLADO-MEC", 2, 45.50, stock=10)` | Ninguna | `[200 OK] Pedido confirmado: TECLADO-MEC x2 | Total=91.00` |
| `2` | `("", 1, 20.00, stock=5)` | `DatosPedidoInvalidosException` | `[400 PRODUCTO] El nombre del producto es obligatorio.` |
| `3` | `("MOUSE-PRO", 0, 25.00, stock=8)` | `DatosPedidoInvalidosException` | `[400 CANTIDAD] La cantidad debe ser mayor que cero.` |
| `4` | `("MONITOR-24", 5, 180.00, stock=3)` | `StockInsuficienteException` | `[409 STOCK_INSUFICIENTE] Stock insuficiente para MONITOR-24: disponible=3, solicitado=5.` |

### Ejercicio 1 — Analisis de Escenarios de Fallo
Observando la tabla guia anterior, responde de forma breve en la **Seccion 2** de tu informe:
1. ¿Que diferencia existe en la respuesta entre un dato invalido (`[400]`) y una regla de negocio incumplida (`[409]`)?
2. ¿Por que `ControladorErroresCentral` debe capturar primero `StockInsuficienteException` antes que `NegocioException`?
3. Si un pedido llega con `cantidad = -2` y `stockDisponible = 1`, ¿que excepcion se dispara primero y por que?

### Ejercicio 2 — Preguntas Cortas de Analisis
Responde de forma breve y clara en la **Seccion 2** de tu informe:
1. ¿Por que es preferible lanzar una excepcion de negocio concreta en lugar de `throw new Exception("error")`?
2. ¿Que diferencia practica existe entre validar precondiciones de entrada (`DatosPedidoInvalidosException`) y validar reglas de negocio (`StockInsuficienteException`)?
3. ¿Que ventajas aporta un controlador centralizado de errores frente a escribir `try-catch` en cada metodo?
4. ¿Que riesgo provoca dejar un bloque `catch` vacio o capturar `Throwable` en un sistema en produccion?

---

## Parte 2 — Taller en Java (`3 TODO`), Skill y Hook Python

### 2.1 Completar los `3 TODO` en `src/`
1. **`TODO 1` (`src/StockInsuficienteException.java`):** inicializar `codigoError = "STOCK_INSUFICIENTE"`, mensaje descriptivo con `producto`, `disponible` y `solicitado`, y conservar los getters.
2. **`TODO 2` (`src/ValidadorPedido.java`):** agregar validaciones defensivas (`producto` nulo/vacio, `cantidad <= 0`, `precioUnitario <= 0`) lanzando `DatosPedidoInvalidosException`, y validar stock lanzando `StockInsuficienteException`.
3. **`TODO 3` (`src/ControladorErroresCentral.java`):** capturar `StockInsuficienteException` (`[409 ...]`), `DatosPedidoInvalidosException` (`[400 ...]`) y `NegocioException` (`[422 ...]`), devolviendo `[200 OK]` cuando la operacion tiene exito.

Compila y ejecuta despues de cada `TODO`:
```bash
javac -d out src/*.java
java -cp out Main
```

### 2.2 Crear tu Skill
Crea el archivo `.agents/skills/excepciones-negocio-java/SKILL.md` documentando:
- Convencion de excepciones de dominio con `codigoError`.
- Validaciones defensivas tempranas.
- Control centralizado sin trazas internas expuestas.
- Prohibicion de `catch` vacios y de `throw new Exception(...)`.

### 2.3 Crear tu Hook Python (`PreToolUse`)
Crea `.agents/validar-negocio.py`, `.agents/hooks.json` (Antigravity) y `.cursor/hooks.json` (Cursor) para bloquear ediciones `.java` con:
- Bloque `catch` vacio.
- `throw new Exception(...)` generico.
- `catch (Throwable ...)` o `catch (Error ...)`.

Prueba el Hook con al menos **1 caso `allow`** y **2 casos `deny`** desde terminal:
```powershell
'{"toolCall":{"name":"edit_file","args":{"path":"src/Prueba.java","replacement":"catch (Exception e) { }"}}}' | python .agents/validar-negocio.py
'{"toolCall":{"name":"write_file","args":{"path":"src/Prueba.java","content":"throw new Exception("fallo");"}}}' | python .agents/validar-negocio.py
'{"toolCall":{"name":"edit_file","args":{"path":"src/Prueba.java","replacement":"catch (StockInsuficienteException e) { return e.getMessage(); }"}}}' | python .agents/validar-negocio.py
```

> **Importante:** Las pruebas de ejecucion de la **Skill** y del **Hook** (salidas `deny` y `allow`) se **revisaran y calificaran mediante capturas de pantalla** incluidas en el informe PDF.

---

## Parte 3 — Informe PDF (con 6 puntos de IA ESPAM MFL) y Flujo Completo de GitHub

Descarga y usa la plantilla adjunta en Moodle: **`Plantilla_Informe_Practica_Con_IA_ESPAM.docx`**.

El informe exportado a PDF debe respetar el orden exacto de las 5 secciones de la plantilla:
- **Seccion 1:** Objetivo de la practica.
- **Seccion 2:** Respuestas a los **2 ejercicios sencillos de preguntas** (Ejercicio 1 y Ejercicio 2 de la Parte 1).
- **Seccion 3:** Capturas de compilacion/ejecucion Java en consola, **capturas de ejecucion de la Skill** y **capturas de pruebas `deny`/`allow` del Hook Python**.
- **Seccion 4 (`4.1`–`4.6`) — Declaracion etica de uso de IA (ESPAM MFL):** completar obligatoriamente los 6 puntos (`4.1` Herramientas y version, `4.2` Proposito pedagogico, `4.3` Anexo de prompts, `4.4` Juicio critico y depuracion, `4.5` Contrastacion bibliografica, `4.6` Probidad academica y sustentacion).
- **Seccion 5 (`5.1`–`5.3`):** Conclusiones (`5.1`), recomendaciones (`5.2`) y enlace a tu **repositorio publico de GitHub** (`5.3`).

### Flujo completo de GitHub (sesion de 3 horas)
Entrega **exclusivamente mediante repositorio publico en GitHub** (no se aceptan archivos comprimidos `.zip`):
1. Crea un **Issue** por cada `TODO` (`TODO 1`, `TODO 2`, `TODO 3`).
2. Crea una **rama** independiente desde `main` para cada `TODO` (ej. `feat/todo1-stock-exception`).
3. Realiza `commit` claros y envia la rama (`git push`).
4. Abre un **Pull Request** hacia `main`, revisa los cambios y realiza el *merge*.
5. Agrega en el repositorio tu Skill, tu Hook Python y la configuracion `hooks.json`.
6. Pega en Moodle el enlace de tu repositorio publico y sube tu informe PDF.
