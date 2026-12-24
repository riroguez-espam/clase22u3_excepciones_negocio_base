#!/usr/bin/env python3
"""Hook PreToolUse para validar reglas de manejo de excepciones en archivos Java."""

import json
import re
import sys
from typing import Any


# Define las expresiones regulares de practicas prohibidas en Java y su mensaje de rechazo
PROHIBITED_PATTERNS: tuple[tuple[str, re.Pattern[str]], ...] = (
    # Detecta bloques catch vacios o con solo comentarios
    (
        "Bloque catch vacio detectado. Maneja o propaga la excepcion explicitamente.",
        re.compile(
            r"\bcatch\s*\([^)]+\)\s*\{\s*(?://[^\n]*\s*|/\*[\s\S]*?\*/\s*)*\}"
        ),
    ),
    # Detecta el lanzamiento generico de Exception
    (
        "Uso prohibido de 'throw new Exception(...)'. Lanza una excepcion de negocio concreta.",
        re.compile(r"\bthrow\s+new\s+(?:java\.lang\.)?Exception\s*\("),
    ),
    # Detecta la captura amplia de Throwable o Error
    (
        "Uso prohibido de 'catch (Throwable ...)' o 'catch (Error ...)'. Captura excepciones especificas.",
        re.compile(r"\bcatch\s*\(\s*(?:java\.lang\.)?(?:Throwable|Error)\b"),
    ),
)


# Obtiene la ruta del archivo objetivo para verificar si corresponde a un archivo .java
def extract_target_path(args: dict[str, Any]) -> str:
    """Extrae la ruta del archivo objetivo desde los argumentos de la herramienta."""
    for key in ("path", "Path", "file_path", "target_file"):
        value = args.get(key)
        if isinstance(value, str) and value:
            return value
    return ""


# Extrae el codigo nuevo o modificado desde los argumentos para poder inspeccionarlo
def extract_code_fragments(args: dict[str, Any]) -> list[str]:
    """Recopila los fragmentos de codigo propuestos en la edicion o escritura."""
    fragments: list[str] = []
    for key in ("content", "Content", "replacement", "Replacement", "new_string", "new_text"):
        value = args.get(key)
        if isinstance(value, str) and value:
            fragments.append(value)

    edits = args.get("edits") or args.get("Edits")
    if isinstance(edits, list):
        for item in edits:
            if isinstance(item, dict):
                rep = item.get("replacement") or item.get("Replacement")
                if isinstance(rep, str) and rep:
                    fragments.append(rep)

    return fragments


# Valida si el codigo Java propuesto incumple alguna regla prohibida y retorna allow o deny
def validate_payload(payload: dict[str, Any]) -> dict[str, str]:
    """Evalua la llamada de herramienta y devuelve decision 'allow' o 'deny'."""
    tool_call = payload.get("toolCall")
    if isinstance(tool_call, dict):
        args = tool_call.get("args") or {}
    else:
        args = payload.get("tool_input") or payload.get("args") or {}

    if not isinstance(args, dict):
        return {"decision": "allow"}

    target_path = extract_target_path(args)
    if not target_path.lower().endswith(".java"):
        return {"decision": "allow"}

    code_text = "\n".join(extract_code_fragments(args))
    if not code_text:
        return {"decision": "allow"}

    for reason, pattern in PROHIBITED_PATTERNS:
        if pattern.search(code_text):
            return {"decision": "deny", "reason": reason}

    return {"decision": "allow"}


# Lee la entrada JSON desde stdin, valida que tenga formato correcto y muestra el resultado
def main() -> int:
    """Punto de entrada del hook: lee JSON por stdin y emite el veredicto en JSON."""
    raw_input = sys.stdin.read().strip()
    if not raw_input:
        print(json.dumps({"decision": "allow"}))
        return 0

    try:
        payload = json.loads(raw_input)
    except json.JSONDecodeError as exc:
        print(
            json.dumps(
                {
                    "decision": "deny",
                    "reason": f"Entrada JSON invalida en el hook: {exc.msg}",
                }
            )
        )
        return 0

    if not isinstance(payload, dict):
        print(json.dumps({"decision": "allow"}))
        return 0

    result = validate_payload(payload)
    print(json.dumps(result, ensure_ascii=False))
    return 0


if __name__ == "__main__":
    raise SystemExit(main())
