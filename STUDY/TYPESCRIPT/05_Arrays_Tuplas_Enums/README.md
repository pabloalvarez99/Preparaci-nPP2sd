# 05 - Arrays, Tuplas y Enums

Definicion:
Los arrays en TypeScript se tipan para contener un tipo especifico de elementos.
Las tuplas son arrays de longitud fija con tipos definidos para cada posicion.
Los enums permiten definir conjuntos de constantes con nombre.

Ejemplos:
```typescript
// Arrays tipados
const numeros: number[] = [1, 2, 3];
const nombres: Array<string> = ["Ana", "Luis"];

// Tupla: tipo fijo por posicion
const persona: [string, number] = ["Ana", 25];

// Enum numerico
enum Direccion {
  Arriba,    // 0
  Abajo,     // 1
  Izquierda, // 2
  Derecha    // 3
}

// Enum de string
enum Color {
  Rojo = "ROJO",
  Verde = "VERDE",
  Azul = "AZUL"
}

// Readonly array
const fijo: readonly number[] = [1, 2, 3];
// fijo.push(4); // Error: no se puede modificar
```

Archivos:
- README.md
- ejercicios.ts
- ejercicios_basico.ts
- ejercicios_intermedio.ts
- ejercicios_avanzado.ts
- ejercicios_extra.ts
- integracion.ts

Ejercicios:
- Ver `ejercicios.ts`, `ejercicios_basico.ts`, `ejercicios_intermedio.ts`, `ejercicios_avanzado.ts`, `ejercicios_extra.ts`, `integracion.ts`.
