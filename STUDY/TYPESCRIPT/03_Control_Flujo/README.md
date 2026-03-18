# 03 - Control de Flujo

Definicion:
El control de flujo determina el orden en que se ejecutan las instrucciones.
TypeScript hereda las estructuras de JavaScript: if/else, switch, for, while, do-while,
for...of, for...in, y el operador ternario.

Ejemplos:
```typescript
// if/else con tipos
function clasificar(nota: number): string {
    if (nota >= 90) return "A";
    else if (nota >= 70) return "B";
    else return "C";
}

// for...of (itera valores)
const frutas: string[] = ["manzana", "pera", "uva"];
for (const fruta of frutas) {
    console.log(fruta);
}

// switch con tipos literales
type Dia = "lunes" | "martes" | "miercoles";
function esDiaLaboral(dia: Dia): boolean {
    switch (dia) {
        case "lunes":
        case "martes":
        case "miercoles":
            return true;
        default:
            return false;
    }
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
