# 06 - Interfaces y Types

Definicion:
Las interfaces y type aliases permiten definir la forma de los objetos en TypeScript.
Las interfaces se pueden extender, mientras que los types soportan uniones e intersecciones.
Ambos permiten propiedades opcionales y readonly.

Ejemplos:
```typescript
// Interface
interface Usuario {
  nombre: string;
  edad: number;
  email?: string; // opcional
  readonly id: number;
}

// Type alias
type Punto = {
  x: number;
  y: number;
};

// Union type
type Resultado = string | number;

// Intersection type
type Empleado = Usuario & { puesto: string };

// Literal types
type Direccion = "norte" | "sur" | "este" | "oeste";

// Extending interfaces
interface Admin extends Usuario {
  permisos: string[];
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
