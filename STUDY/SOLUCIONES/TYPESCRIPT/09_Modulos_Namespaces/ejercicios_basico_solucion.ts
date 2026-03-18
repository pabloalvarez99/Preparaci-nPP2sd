// ============================================
// EJERCICIOS BASICO - MODULOS Y NAMESPACES - SOLUCION
// ============================================

/**
 * Crea un namespace Colores con constantes para colores comunes
 * y una funcion esColorValido que verifica si un string es un color conocido.
 */
namespace Colores {
    export const ROJO = "#FF0000";
    export const VERDE = "#00FF00";
    export const AZUL = "#0000FF";

    export function esColorValido(color: string): boolean {
        const coloresConocidos = [ROJO, VERDE, AZUL];
        return coloresConocidos.includes(color);
    }
}

/**
 * Crea un namespace Geometria con funciones para calcular areas.
 */
namespace Geometria {
    export function areaCirculo(radio: number): number {
        return Math.PI * radio * radio;
    }

    export function areaRectangulo(base: number, altura: number): number {
        return base * altura;
    }

    export function areaTriangulo(base: number, altura: number): number {
        return (base * altura) / 2;
    }
}

/**
 * Crea un namespace Formato con funciones para formatear datos.
 */
namespace Formato {
    export function moneda(valor: number): string {
        return "$" + valor.toLocaleString("en-US", {
            minimumFractionDigits: 2,
            maximumFractionDigits: 2,
        });
    }

    export function porcentaje(valor: number): string {
        return `${valor}%`;
    }

    export function rellenarCeros(num: number, largo: number): string {
        return String(num).padStart(largo, "0");
    }
}

// Pruebas
console.log(Colores.esColorValido("#FF0000")); // true
console.log(Geometria.areaCirculo(5));          // ~78.54
console.log(Formato.moneda(1234.5));            // "$1,234.50"
console.log(Formato.rellenarCeros(5, 3));       // "005"
