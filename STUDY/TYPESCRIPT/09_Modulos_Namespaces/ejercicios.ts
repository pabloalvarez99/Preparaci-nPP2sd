// ============================================
// EJERCICIOS GENERALES - MODULOS Y NAMESPACES
// ============================================
// Nota: Estos ejercicios simulan modulos en un solo archivo.
// En la practica, cada export iria en su propio archivo.

/**
 * Ejercicio 1: Crea un namespace Matematica con funciones sumar, restar, multiplicar.
 */
namespace Matematica {
    // TODO: exporta las tres funciones
}

/**
 * Ejercicio 2: Crea un namespace Validador con funciones para validar datos.
 */
namespace Validador {
    export function esEmailValido(email: string): boolean {
        // TODO: valida formato basico de email
        return false;
    }

    export function esNumeroPositivo(n: number): boolean {
        // TODO
        return false;
    }

    export function noEstaVacio(texto: string): boolean {
        // TODO
        return false;
    }
}

/**
 * Ejercicio 3: Simula un modulo de utilidades de string.
 * Funciones: capitalizar, contarPalabras, truncar(texto, maxLen).
 */
namespace StringUtils {
    export function capitalizar(texto: string): string {
        // TODO: primera letra mayuscula
        return "";
    }

    export function contarPalabras(texto: string): number {
        // TODO
        return 0;
    }

    export function truncar(texto: string, maxLen: number): string {
        // TODO: corta y agrega "..." si excede maxLen
        return "";
    }
}

/**
 * Ejercicio 4: Simula un modulo de conversion de unidades.
 */
namespace Conversion {
    export function celsiusAFahrenheit(c: number): number {
        // TODO
        return 0;
    }

    export function kmAMillas(km: number): number {
        // TODO
        return 0;
    }

    export function kgALibras(kg: number): number {
        // TODO
        return 0;
    }
}

// Pruebas
console.log(Validador.esEmailValido("test@mail.com")); // true
console.log(StringUtils.capitalizar("hola mundo"));     // "Hola mundo"
console.log(StringUtils.truncar("hola mundo cruel", 10)); // "hola mundo..."
console.log(Conversion.celsiusAFahrenheit(100));         // 212
