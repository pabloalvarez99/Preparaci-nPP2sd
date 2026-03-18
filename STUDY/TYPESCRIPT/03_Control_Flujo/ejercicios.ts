// ============================================
// EJERCICIOS GENERALES - CONTROL DE FLUJO
// ============================================

/**
 * Retorna "positivo", "negativo" o "cero" segun el numero.
 */
function clasificarNumero(n: number): string {
    // TODO: usa if/else
    return "";
}

/**
 * Dado un mes (1-12), retorna la estacion del anio.
 * 12,1,2 = "invierno", 3,4,5 = "primavera", 6,7,8 = "verano", 9,10,11 = "otono"
 */
function estacionDelAnio(mes: number): string {
    // TODO: usa switch
    return "";
}

/**
 * Cuenta cuantos numeros del array son mayores que el umbral.
 */
function contarMayores(numeros: number[], umbral: number): number {
    // TODO: usa for...of
    return 0;
}

/**
 * Retorna el primer numero negativo del array, o null si no hay.
 */
function primerNegativo(numeros: number[]): number | null {
    // TODO: usa for con break
    return null;
}

/**
 * Genera un array con los primeros n numeros de Fibonacci.
 */
function fibonacci(n: number): number[] {
    // TODO: usa while
    return [];
}

// Pruebas
console.log(clasificarNumero(5));    // "positivo"
console.log(estacionDelAnio(7));     // "verano"
console.log(contarMayores([1,5,3,8,2], 3)); // 2
console.log(primerNegativo([1,2,-3,4]));     // -3
console.log(fibonacci(7));           // [0,1,1,2,3,5,8]
