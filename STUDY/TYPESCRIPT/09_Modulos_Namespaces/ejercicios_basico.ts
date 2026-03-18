// ============================================
// EJERCICIOS BASICO - MODULOS Y NAMESPACES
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
        // TODO: verifica si el color es uno de los conocidos
        return false;
    }
}

/**
 * Crea un namespace Geometria con funciones para calcular areas.
 */
namespace Geometria {
    export function areaCirculo(radio: number): number {
        // TODO: PI * r^2
        return 0;
    }

    export function areaRectangulo(base: number, altura: number): number {
        // TODO
        return 0;
    }

    export function areaTriangulo(base: number, altura: number): number {
        // TODO
        return 0;
    }
}

/**
 * Crea un namespace Formato con funciones para formatear datos.
 */
namespace Formato {
    export function moneda(valor: number): string {
        // TODO: retorna "$1,234.56" formato
        return "";
    }

    export function porcentaje(valor: number): string {
        // TODO: retorna "75.5%" por ejemplo
        return "";
    }

    export function rellenarCeros(num: number, largo: number): string {
        // TODO: "5" con largo 3 -> "005"
        return "";
    }
}

// Pruebas
console.log(Colores.esColorValido("#FF0000")); // true
console.log(Geometria.areaCirculo(5));          // ~78.54
console.log(Formato.moneda(1234.5));            // "$1,234.50"
console.log(Formato.rellenarCeros(5, 3));       // "005"
