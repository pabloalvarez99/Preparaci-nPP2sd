// ============================================
// EJERCICIOS GENERALES - MODULOS Y NAMESPACES - SOLUCION
// ============================================
// Nota: Estos ejercicios simulan modulos en un solo archivo.
// En la practica, cada export iria en su propio archivo.

/**
 * Ejercicio 1: Crea un namespace Matematica con funciones sumar, restar, multiplicar.
 */
namespace Matematica {
    export function sumar(a: number, b: number): number {
        return a + b;
    }

    export function restar(a: number, b: number): number {
        return a - b;
    }

    export function multiplicar(a: number, b: number): number {
        return a * b;
    }
}

/**
 * Ejercicio 2: Crea un namespace Validador con funciones para validar datos.
 */
namespace Validador {
    export function esEmailValido(email: string): boolean {
        return /^[^\s@]+@[^\s@]+\.[^\s@]+$/.test(email);
    }

    export function esNumeroPositivo(n: number): boolean {
        return n > 0;
    }

    export function noEstaVacio(texto: string): boolean {
        return texto.trim().length > 0;
    }
}

/**
 * Ejercicio 3: Simula un modulo de utilidades de string.
 */
namespace StringUtils {
    export function capitalizar(texto: string): string {
        if (texto.length === 0) return "";
        return texto.charAt(0).toUpperCase() + texto.slice(1);
    }

    export function contarPalabras(texto: string): number {
        if (texto.trim().length === 0) return 0;
        return texto.trim().split(/\s+/).length;
    }

    export function truncar(texto: string, maxLen: number): string {
        if (texto.length <= maxLen) return texto;
        return texto.slice(0, maxLen) + "...";
    }
}

/**
 * Ejercicio 4: Simula un modulo de conversion de unidades.
 */
namespace Conversion {
    export function celsiusAFahrenheit(c: number): number {
        return (c * 9) / 5 + 32;
    }

    export function kmAMillas(km: number): number {
        return km * 0.621371;
    }

    export function kgALibras(kg: number): number {
        return kg * 2.20462;
    }
}

// Pruebas
console.log(Validador.esEmailValido("test@mail.com")); // true
console.log(StringUtils.capitalizar("hola mundo"));     // "Hola mundo"
console.log(StringUtils.truncar("hola mundo cruel", 10)); // "hola mundo..."
console.log(Conversion.celsiusAFahrenheit(100));         // 212
