# 04 - Funciones

Definicion:
Las funciones en TypeScript permiten tipar parametros y valores de retorno,
usar parametros opcionales y por defecto, rest parameters, arrow functions
y sobrecargas de funciones (overloads).

Ejemplos:
```typescript
// Funcion con tipos explicitos
function sumar(a: number, b: number): number {
  return a + b;
}

// Arrow function
const duplicar = (n: number): number => n * 2;

// Parametros opcionales y por defecto
function saludar(nombre: string, saludo: string = "Hola"): string {
  return `${saludo}, ${nombre}!`;
}

// Rest parameters
function sumarTodos(...nums: number[]): number {
  return nums.reduce((acc, n) => acc + n, 0);
}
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
