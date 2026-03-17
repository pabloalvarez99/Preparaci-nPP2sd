# 01 - Entorno y Tipos Basicos

Definicion:
TypeScript es un superset de JavaScript que agrega tipado estatico. Se compila
a JavaScript para ejecutarse. Los tipos basicos son: string, number, boolean,
null, undefined, any, unknown, void y never.

Configuracion del entorno:
1. Instalar Node.js (https://nodejs.org)
2. Instalar TypeScript: `npm install -g typescript`
3. Instalar ts-node: `npm install -g ts-node`
4. Ejecutar archivos: `ts-node archivo.ts`

Ejemplos:
```typescript
// Anotaciones de tipo basicas
let nombre: string = "Ana";
let edad: number = 25;
let activo: boolean = true;

// null y undefined
let vacio: null = null;
let indefinido: undefined = undefined;

// any y unknown
let cualquiera: any = "hola";
cualquiera = 42; // no da error

let desconocido: unknown = "hola";
// desconocido.toUpperCase(); // ERROR: hay que verificar el tipo primero

// void y never
function saludar(): void {
  console.log("Hola");
}

function lanzarError(msg: string): never {
  throw new Error(msg);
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
