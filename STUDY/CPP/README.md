# C++ Learning Project - Desde Cero

Curso completo de C++ con 12 temas progresivos. Cada tema tiene ejercicios
organizados por nivel de dificultad (basico, intermedio, avanzado, extra).

## Quick Start

```bash
# Compilar un ejercicio
g++ -std=c++17 -o programa ejercicios_basico.cpp

# Ejecutar
./programa
```

## Estructura

```
CPP/
├── 01_Entorno_Tipos_Basicos/     # Compilacion, cout/cin, tipos primitivos
├── 02_Variables_Operadores/      # const, operadores, casting, auto
├── 03_Control_Flujo/             # if/else, switch, for, while, do-while
├── 04_Funciones/                 # Prototipos, sobrecarga, recursion, referencias
├── 05_Arrays_Strings/            # Arrays, vector, string, busqueda
├── 06_Punteros_Referencias/      # Punteros, new/delete, smart pointers
├── 07_Structs_Enums/             # struct, enum class, typedef
├── 08_Clases_OOP/                # Clases, constructores, operadores
├── 09_Herencia_Polimorfismo/     # Herencia, virtual, abstract, interfaces
├── 10_Templates_STL/             # Templates, containers, algorithms
├── 11_Manejo_Errores_IO/         # Excepciones, fstream, serialization
├── 12_Proyecto_Integrador/       # Proyecto completo combinando todo
└── CHEATSHEET_CPP.md             # Referencia rapida de sintaxis
```

## Archivos por tema

| Archivo | Nivel | Descripcion |
|---------|-------|-------------|
| `README.md` | - | Explicacion del tema con ejemplos |
| `ejercicios_basico.cpp` | Principiante | Conceptos fundamentales |
| `ejercicios_intermedio.cpp` | Intermedio | Combinacion de conceptos |
| `ejercicios_avanzado.cpp` | Avanzado | Problemas complejos |
| `ejercicios_extra.cpp` | Extra | Desafios adicionales |
| `ejercicios.cpp` | General | Mezcla de niveles |
| `integracion.cpp` | Integrador | Combina todo el tema |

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
│  05 Arrays y Strings                    │
│  06 Punteros y Referencias              │
└─────────────────┬───────────────────────┘
                  ▼
FASE 3: OOP (Semana 5-7)
┌─────────────────────────────────────────┐
│  07 Structs y Enums                     │
│  08 Clases y OOP                        │
│  09 Herencia y Polimorfismo             │
└─────────────────┬───────────────────────┘
                  ▼
FASE 4: AVANZADO (Semana 8-10)
┌─────────────────────────────────────────┐
│  10 Templates y STL                     │
│  11 Manejo de Errores e I/O             │
└─────────────────┬───────────────────────┘
                  ▼
FASE 5: PROYECTO (Semana 11-12)
┌─────────────────────────────────────────┐
│  12 Proyecto Integrador                 │
└─────────────────────────────────────────┘
```

## Autocorreccion

Las soluciones estan en `STUDY/SOLUCIONES/CPP/`. Usalas solo despues de intentar.

## Requisitos

- **Compilador** C++17 (g++, clang++, o MSVC)
- **Editor** VS Code con extension C/C++ de Microsoft
