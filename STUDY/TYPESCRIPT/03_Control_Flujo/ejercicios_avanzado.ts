// ============================================
// EJERCICIOS AVANZADO - CONTROL DE FLUJO
// ============================================

/**
 * Implementa FizzBuzz: retorna un array de strings de 1 a n.
 * Si el numero es divisible por 3: "Fizz"
 * Si es divisible por 5: "Buzz"
 * Si es divisible por ambos: "FizzBuzz"
 * Si no, el numero como string.
 */
function fizzBuzz(n: number): string[] {
    // TODO: usa for con multiples condiciones
    return [];
}

/**
 * Dado un array de numeros, retorna los dos numeros que suman target.
 * Retorna [i, j] con los indices, o [-1, -1] si no existen.
 */
function dosQueSuman(numeros: number[], target: number): [number, number] {
    // TODO: usa doble for
    return [-1, -1];
}

/**
 * Implementa busqueda binaria. Retorna el indice del elemento en un array
 * ordenado, o -1 si no existe.
 */
function busquedaBinaria(arr: number[], target: number): number {
    // TODO: usa while con low/high
    return -1;
}

/**
 * Genera un triangulo de Pascal de n filas.
 * Ejemplo para n=4: [[1],[1,1],[1,2,1],[1,3,3,1]]
 */
function trianguloPascal(n: number): number[][] {
    // TODO: usa for anidados
    return [];
}

/**
 * Ordena un array de numeros usando bubble sort. Retorna nuevo array.
 */
function bubbleSort(arr: number[]): number[] {
    // TODO: implementa bubble sort con for anidados
    return [];
}

// Pruebas
console.log(fizzBuzz(15).slice(-3));    // ["13","14","FizzBuzz"]
console.log(dosQueSuman([2,7,11,15], 9)); // [0, 1]
console.log(busquedaBinaria([1,3,5,7,9], 5)); // 2
console.log(trianguloPascal(4));
console.log(bubbleSort([5,3,1,4,2]));   // [1,2,3,4,5]
