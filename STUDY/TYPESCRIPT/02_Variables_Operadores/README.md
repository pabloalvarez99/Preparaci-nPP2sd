# 02 - Variables y Operadores

Definicion:
En TypeScript usamos let (variable reasignable) y const (constante). TypeScript
infiere el tipo automaticamente en muchos casos. Los operadores aritmeticos,
de comparacion y logicos funcionan como en JavaScript, pero con la seguridad
del tipado estatico. Los template literals permiten interpolar variables en strings.

Ejemplos:
```typescript
// let vs const
let contador: number = 0;
contador = 1; // OK
const PI: number = 3.14159;
// PI = 3; // ERROR: no se puede reasignar const

// Inferencia de tipos
let nombre = "Ana"; // TypeScript infiere tipo string
let edad = 25;      // TypeScript infiere tipo number

// Operadores aritmeticos
let suma = 10 + 5;       // 15
let modulo = 10 % 3;     // 1

// Operadores de comparacion
let igual = 5 === 5;       // true (comparacion estricta)
let diferente = 5 !== "5"; // true

// Operadores logicos
let y = true && false;  // false
let o = true || false;  // true
let no = !true;         // false

// Template literals
let saludo = `Hola, ${nombre}! Tienes ${edad} anios.`;

// typeof
let tipo = typeof nombre; // "string"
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
