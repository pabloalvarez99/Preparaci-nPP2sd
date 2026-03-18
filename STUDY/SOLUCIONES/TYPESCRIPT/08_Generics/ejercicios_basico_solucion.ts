// ============================================
// EJERCICIOS BASICO - GENERICS - SOLUCION
// ============================================

/**
 * Retorna el primer elemento de un array generico.
 */
function primero<T>(arr: T[]): T | undefined {
    return arr[0];
}

/**
 * Retorna el ultimo elemento de un array generico.
 */
function ultimo<T>(arr: T[]): T | undefined {
    return arr[arr.length - 1];
}

/**
 * Envuelve un valor en un array.
 */
function envolver<T>(valor: T): T[] {
    return [valor];
}

/**
 * Crea un par (tupla) de dos valores de tipos potencialmente distintos.
 */
function crearPar<A, B>(a: A, b: B): [A, B] {
    return [a, b];
}

/**
 * Retorna true si el array contiene el elemento dado.
 */
function contiene<T>(arr: T[], elem: T): boolean {
    return arr.includes(elem);
}

// Pruebas
console.log(primero([10, 20, 30]));        // 10
console.log(ultimo(["a", "b", "c"]));      // "c"
console.log(envolver(42));                  // [42]
console.log(crearPar("hola", 5));          // ["hola", 5]
console.log(contiene([1, 2, 3], 2));       // true
