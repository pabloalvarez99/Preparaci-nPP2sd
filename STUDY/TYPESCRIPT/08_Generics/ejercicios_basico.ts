// ============================================
// EJERCICIOS BASICO - GENERICS
// ============================================

/**
 * Retorna el primer elemento de un array generico.
 */
function primero<T>(arr: T[]): T | undefined {
    // TODO: retorna arr[0]
    return undefined;
}

/**
 * Retorna el ultimo elemento de un array generico.
 */
function ultimo<T>(arr: T[]): T | undefined {
    // TODO: retorna el ultimo elemento
    return undefined;
}

/**
 * Envuelve un valor en un array.
 */
function envolver<T>(valor: T): T[] {
    // TODO: retorna [valor]
    return [];
}

/**
 * Crea un par (tupla) de dos valores de tipos potencialmente distintos.
 */
function crearPar<A, B>(a: A, b: B): [A, B] {
    // TODO: retorna la tupla
    return [a, b];
}

/**
 * Retorna true si el array contiene el elemento dado.
 */
function contiene<T>(arr: T[], elem: T): boolean {
    // TODO: busca elem en arr
    return false;
}

// Pruebas
console.log(primero([10, 20, 30]));        // 10
console.log(ultimo(["a", "b", "c"]));      // "c"
console.log(envolver(42));                  // [42]
console.log(crearPar("hola", 5));          // ["hola", 5]
console.log(contiene([1, 2, 3], 2));       // true
