# TypeScript Learning Project - Desde Cero

Curso completo de TypeScript con 12 temas progresivos. Cada tema tiene ejercicios
organizados por nivel de dificultad (basico, intermedio, avanzado, extra).

## Quick Start

```bash
# Instalar TypeScript y ts-node globalmente
npm install -g typescript ts-node

# Ejecutar un ejercicio
ts-node ejercicios_basico.ts

# O compilar y ejecutar
tsc ejercicios_basico.ts && node ejercicios_basico.js
```

## Estructura

```
TYPESCRIPT/
├── 01_Entorno_Tipos_Basicos/     # Setup, string, number, boolean, any, unknown
├── 02_Variables_Operadores/      # let/const, operadores, template literals
├── 03_Control_Flujo/             # if, switch, for, while, ternario
├── 04_Funciones/                 # Arrow functions, parametros, overloads
├── 05_Arrays_Tuplas_Enums/       # Arrays tipados, tuplas, enums
├── 06_Interfaces_Types/          # Interfaces, type aliases, unions
├── 07_Clases_OOP/                # Clases, herencia, abstract, modifiers
├── 08_Generics/                  # Funciones/clases genericas, constraints
├── 09_Modulos_Namespaces/        # import/export, modulos ES
├── 10_Tipos_Avanzados/           # Mapped, conditional, utility types
├── 11_Async_Promises/            # Promises, async/await, manejo de errores
└── 12_Proyecto_Integrador/       # Proyecto completo combinando todo
```

## Archivos por tema

| Archivo | Nivel | Descripcion |
|---------|-------|-------------|
| `README.md` | - | Explicacion del tema con ejemplos |
| `ejercicios_basico.ts` | Principiante | Conceptos fundamentales |
| `ejercicios_intermedio.ts` | Intermedio | Combinacion de conceptos |
| `ejercicios_avanzado.ts` | Avanzado | Problemas complejos |
| `ejercicios_extra.ts` | Extra | Desafios adicionales |
| `ejercicios.ts` | General | Mezcla de niveles |
| `integracion.ts` | Integrador | Combina todo el tema |

## Ruta de Aprendizaje

```
FASE 1: FUNDAMENTOS (Semana 1-2)
┌─────────────────────────────────────────┐
│  01 Entorno y Tipos Basicos             │
│  02 Variables y Operadores              │
│  03 Control de Flujo                    │
└─────────────────┬───────────────────────┘
                  ▼
FASE 2: FUNCIONES Y DATOS (Semana 3-4)
┌─────────────────────────────────────────┐
│  04 Funciones                           │
│  05 Arrays, Tuplas y Enums              │
└─────────────────┬───────────────────────┘
                  ▼
FASE 3: TIPOS Y OOP (Semana 5-7)
┌─────────────────────────────────────────┐
│  06 Interfaces y Types                  │
│  07 Clases y OOP                        │
│  08 Generics                            │
└─────────────────┬───────────────────────┘
                  ▼
FASE 4: AVANZADO (Semana 8-10)
┌─────────────────────────────────────────┐
│  09 Modulos y Namespaces                │
│  10 Tipos Avanzados                     │
│  11 Async y Promises                    │
└─────────────────┬───────────────────────┘
                  ▼
FASE 5: PROYECTO (Semana 11-12)
┌─────────────────────────────────────────┐
│  12 Proyecto Integrador                 │
└─────────────────────────────────────────┘
```

## Autocorreccion

Las soluciones estan en `STUDY/SOLUCIONES/TYPESCRIPT/`. Usalas solo despues de intentar.

## Requisitos

- **Node.js** 18+
- **TypeScript** (`npm install -g typescript`)
- **ts-node** (`npm install -g ts-node`)
- **Editor** VS Code con extension "TypeScript and JavaScript Language Features"
