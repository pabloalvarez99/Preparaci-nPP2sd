# PreparacionPP2sd — Guía Claude

Repositorio educativo multi-lenguaje. Práctica progresiva de Java, Python, C++, Rust y TypeScript organizada por niveles. No hay deploy, DB ni auth — el "producto" son los ejercicios y sus soluciones.

## Prioridad del proyecto

- **Activo**: `STUDY/JAVA/` (foco principal — POO, patrones, exámenes simulacro).
- **Activo secundario**: `STUDY/PYTHON/`, `STUDY/CPP/`, `STUDY/RUST/`, `STUDY/TYPESCRIPT/` (12 temas cada uno).
- **Soluciones**: `STUDY/SOLUCIONES/<LENGUAJE>/` — referencia para autocorrección.
- **Pausado / legacy**: `_ARCHIVO/` (proyectos antiguos, PDFs, ejercicios C++ legacy). No tocar salvo migración explícita.
- Código nuevo por defecto va a `STUDY/<LENGUAJE>/<NN_Tema>/` siguiendo numeración existente.

## Bitácora obligatoria

`bitacora.md` en root — único doc de contexto durable del proyecto. Se actualiza:
- Al final de sesión.
- Tras cambio significativo (nuevo tema, nuevo ejercicio resuelto, refactor de estructura, fix de solución incorrecta).
- Tras commit/push relevante.

Formato: fecha → qué se hizo → qué falta → hallazgos. Comprimido, sin paja.

## Ciclo de cierre obligatorio

Al completar feature/fix/refactor visible, ejecutar en orden **sin pedir confirmación**:

1. Actualizar `bitacora.md` con cambio.
2. Verificar:
   - **Java**: `javac <archivo>.java && java <Clase>` o compilar dir afectado.
   - **Python**: `python -m py_compile <archivo>.py` + ejecutar si aplica.
   - **C++**: `g++ -std=c++17 -Wall <archivo>.cpp -o /tmp/a && /tmp/a`.
   - **Rust**: `cargo check` / `cargo run` en crate afectado.
   - **TypeScript**: `tsc --noEmit <archivo>.ts` o `ts-node <archivo>.ts`.
3. Commit Conventional Commits con `Co-Authored-By: Claude <noreply@anthropic.com>`.
4. `git push`.
5. **No aplica deploy** — proyecto sin target de despliegue.
6. Segunda pasada `bitacora.md` con SHA del commit + estado final.

**No aplica** a: WIP, lectura/exploración pura, debug sin cambio persistido.

## Workflow

- **Plan mode** para tareas de 3+ pasos (refactor estructural, nuevo tema completo, migración).
- **Subagentes** para research paralelo (ej: comparar idiomas/idioms entre lenguajes, auditar consistencia entre `STUDY/` y `SOLUCIONES/`).
- **Verificar antes de done**: compilar/ejecutar el ejercicio, no solo "se ve bien".
- **Fix root cause**: si una solución está mal, corregir y documentar el por qué — no parchear.

## Core principles

- **Simplicity first**: ejercicios didácticos. Código claro > código ingenioso.
- **No laziness**: si la solución compila pero es subóptima para el tema, mejorarla — el código es material de estudio.
- **Minimal impact**: no reorganizar dirs ni renombrar archivos sin pedido explícito; rompe progreso del usuario.

## Stack overview

```
STUDY/
  JAVA/          JDK 17+, sin build system, archivos sueltos por tema
  PYTHON/        Python 3.10+, sin venv obligatorio
  CPP/           g++ / clang con C++17
  RUST/          rustc + cargo (algunos temas como crates)
  TYPESCRIPT/    Node 18+, ts-node, tsc
  SOLUCIONES/    Espejo de STUDY/ con respuestas
_ARCHIVO/        Legacy — no modificar
```

Convenciones:
- Numeración `01_`, `02_`, ... mantiene orden didáctico. Insertar nuevo tema = renombrar todos los siguientes (preferir append).
- Nombres de ejercicio: `ejercicios_basico`, `ejercicios_intermedio`, `ejercicios_avanzado`, `ejercicios_extra`, `integracion`.
- READMEs por tema: descripción + objetivos + ejercicios listados.

Comandos clave:
- Java: `javac Archivo.java && java Clase`
- Python: `python archivo.py`
- C++: `g++ -std=c++17 -Wall archivo.cpp -o out && ./out`
- Rust: `cargo run` (en crate) o `rustc archivo.rs && ./archivo`
- TypeScript: `ts-node archivo.ts` o `tsc && node archivo.js`

## Obsidian Mind Vault

Segundo cerebro compartido entre todos los proyectos.

- **Path**: `C:\Users\Administrator\Documents\obsidian-mind\`
- **Mapa**:
  - `brain/Gotchas.md` — trampas, errores recurrentes, comportamientos no obvios.
  - `brain/Patterns.md` — patrones reutilizables (>2 usos).
  - `brain/Key Decisions.md` — decisiones irreversibles o de alto impacto.
  - `brain/North Star.md` — visión, prioridades de largo plazo.
  - `brain/Skills.md` — capacidades aprendidas.
  - `brain/Memories.md` — contexto durable cross-proyecto.
  - `reference/PreparacionPP2sd Architecture.md` — snapshot estructural de este repo.
  - `work/active/` — features en curso.
  - `work/archive/` — features cerrados.
  - `work/incidents/` — postmortems.

### Protocolo inicio de sesión

1. Leer `brain/Gotchas.md` filtrando `## PreparacionPP2sd — *`.
2. Leer `brain/Key Decisions.md` si la tarea toca arquitectura/estructura del repo.
3. Leer `work/active/<feature>.md` si se continúa una feature abierta.

### Protocolo cierre de sesión

APPEND (no sobrescribir):
- Trampas nuevas → `brain/Gotchas.md` bajo `## PreparacionPP2sd — <tema>`.
- Decisiones irreversibles → `brain/Key Decisions.md`.
- Patrones repetidos >2 veces → `brain/Patterns.md`.
- Features abiertos → `work/active/<feature>.md`.
- Cambios estructurales del repo → `reference/PreparacionPP2sd Architecture.md`.

### Formato vault (caveman comprimido)

- Bullets / líneas, sin artículos.
- Causalidad con `X → Y`.
- Abreviaciones: fn, impl, req, res, config, etc.
- Errores citados exactos en backticks.
- No prosa larga.

### Reglas vault

- **APPEND no sobrescribir**.
- Header `## PreparacionPP2sd — <tema>` separa contextos entre proyectos.
- Verificar antes de citar (vault puede estar stale).
- No duplicar bitácora del repo en el vault.
- Paths con espacios entre comillas dobles.

## Reglas CLI globales

- Leer archivos antes de editar; no re-leer salvo cambio.
- Skip files >100KB salvo que sean necesarios.
- Preferir CLI directo (`gh`, `git`, `javac`, `cargo`, `tsc`, `python`) sobre MCP equivalents.
- Errores: citar mensaje exacto, identificar root cause, fix una vez — no reintentar a ciegas.
- Output: sin saludos, recaps, sign-offs ni disculpas. Code blocks con language tag. Edits = solo líneas cambiadas.
- Accuracy: nunca adivinar APIs, versiones, flags, SHAs, nombres de paquete — leer código o docs primero.
