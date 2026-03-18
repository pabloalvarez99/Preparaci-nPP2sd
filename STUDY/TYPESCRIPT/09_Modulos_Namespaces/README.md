# 09 - Modulos y Namespaces

Definicion:
Los modulos ES permiten organizar codigo en archivos separados usando import/export.
TypeScript soporta modulos ES nativos, namespaces, re-exports y barrel files.

Ejemplos:
```typescript
// math.ts - exportar
export function sumar(a: number, b: number): number {
    return a + b;
}
export const PI = 3.14159;

// app.ts - importar
import { sumar, PI } from "./math";

// export default
export default class Logger { /* ... */ }

// re-export (barrel file index.ts)
export { sumar } from "./math";
export { default as Logger } from "./logger";
```

Archivos:
- README.md
- ejercicios.ts
- ejercicios_basico.ts
- ejercicios_intermedio.ts
- ejercicios_avanzado.ts
- ejercicios_extra.ts
- integracion.ts
