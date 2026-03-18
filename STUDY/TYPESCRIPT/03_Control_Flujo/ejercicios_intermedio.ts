// ============================================
// EJERCICIOS INTERMEDIO - CONTROL DE FLUJO
// ============================================

/**
 * Retorna true si el numero es primo.
 */
function esPrimo(n: number): boolean {
    // TODO: usa for con condiciones
    return false;
}

/**
 * Dado un array de strings, retorna solo los que tienen longitud mayor a minLen.
 * Usa for...of.
 */
function filtrarPorLongitud(palabras: string[], minLen: number): string[] {
    // TODO: itera con for...of y acumula
    return [];
}

/**
 * Invierte un string usando un bucle (sin .reverse()).
 */
function invertirString(texto: string): string {
    // TODO: usa for descendente
    return "";
}

/**
 * Cuenta cuantas vocales tiene un texto (a, e, i, o, u, sin tildes).
 */
function contarVocales(texto: string): number {
    // TODO: usa for...of y switch o includes
    return 0;
}

/**
 * Retorna el factorial de n usando while. factorial(0) = 1.
 */
function factorial(n: number): number {
    // TODO: usa while
    return 0;
}

// Pruebas
console.log(esPrimo(7));                            // true
console.log(filtrarPorLongitud(["hi","hello","hey"], 2)); // ["hello","hey"]
console.log(invertirString("hola"));                // "aloh"
console.log(contarVocales("murcielago"));           // 5
console.log(factorial(5));                           // 120
