# Codigo Base — Excepciones de Negocio, Validaciones y Control Centralizado (POO Sesion 22)

**Asignatura:** Programacion Orientada a Objetos (`CDS-0201`) — Unidad 3, Semana 11 (23/12/2026)  
**Docente:** Ing. Luiggi Alexander Jalca Saltos

## Estructura del proyecto
- `src/NegocioException.java` — excepcion base verificada de dominio.
- `src/DatosPedidoInvalidosException.java` — excepcion no verificada para validaciones de entrada.
- `src/StockInsuficienteException.java` — **`TODO 1`**.
- `src/ValidadorPedido.java` — **`TODO 2`**.
- `src/ControladorErroresCentral.java` — **`TODO 3`**.
- `src/Main.java` — 4 casos de prueba en consola.
- `guia_ta_excepciones_negocio_skill_hook_poo_clase22.md` — guia completa de ejercicios, Skill, Hook Python, informe PDF y flujo GitHub.

## Compilar y ejecutar
El proyecto compila desde el primer momento y tras completar cada `TODO` de forma independiente:
```bash
javac -d out src/*.java
java -cp out Main
```

## Flujo de entrega en GitHub
Sigue el flujo completo **`Issue -> rama -> commit -> Pull Request -> main`** para cada `TODO` en tu repositorio publico.  
Recuerda incluir las respuestas a los **2 ejercicios sencillos de preguntas TA**, **capturas de pantalla de la ejecucion de la Skill y del Hook Python (`deny`/`allow`)**, los **6 apartados de declaratoria de IA (`4.1`–`4.6`)** y las **Conclusiones, Recomendaciones y Enlace GitHub (`5.1`–`5.3`)** en tu informe PDF usando `Plantilla_Informe_Practica_Con_IA_ESPAM.docx`.
