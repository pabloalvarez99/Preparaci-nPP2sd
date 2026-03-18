// ============================================
// EJERCICIOS EXTRA - CONTROL DE FLUJO
// ============================================

/**
 * Retorna true si el string es un palindromo (ignora mayusculas/minusculas).
 */
function esPalindromo(texto: string): boolean {
    // TODO: usa for comparando caracteres
    return false;
}

/**
 * Dado un array de numeros, retorna el segundo mayor.
 * Si todos son iguales o hay menos de 2 elementos, retorna null.
 */
function segundoMayor(numeros: number[]): number | null {
    // TODO: recorre una vez manteniendo dos variables
    return null;
}

/**
 * Comprime un string contando caracteres consecutivos repetidos.
 * "aaabbc" -> "a3b2c1"
 */
function comprimirString(texto: string): string {
    // TODO: usa while o for con conteo
    return "";
}

/**
 * Retorna todos los numeros primos menores o iguales a n (Criba de Eratostenes).
 */
function cribaEratostenes(n: number): number[] {
    // TODO: implementa la criba con arrays y for
    return [];
}

/**
 * Dado un array de parentesis '(' y ')', retorna true si estan balanceados.
 */
function parentesisBalanceados(s: string): boolean {
    // TODO: usa for con un contador
    return false;
}

// Pruebas
console.log(esPalindromo("Anita lava la tina")); // depende de espacios
console.log(segundoMayor([3,1,4,1,5,9])); // 5
console.log(comprimirString("aaabbc"));     // "a3b2c1"
console.log(cribaEratostenes(20));          // [2,3,5,7,11,13,17,19]
console.log(parentesisBalanceados("(())")); // true
