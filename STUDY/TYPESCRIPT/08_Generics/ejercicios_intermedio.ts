// ============================================
// EJERCICIOS INTERMEDIO - GENERICS
// ============================================

/**
 * Implementa una funcion generica map que transforma cada elemento.
 */
function miMap<T, U>(arr: T[], fn: (item: T) => U): U[] {
    // TODO: aplica fn a cada elemento
    return [];
}

/**
 * Implementa una funcion generica filter.
 */
function miFilter<T>(arr: T[], fn: (item: T) => boolean): T[] {
    // TODO: retorna solo los elementos que cumplen fn
    return [];
}

/**
 * Retorna un objeto con las claves "min" y "max" de un array.
 * Constraint: T debe ser comparable con < y >.
 */
function minMax<T extends number | string>(arr: T[]): { min: T; max: T } | null {
    // TODO: encuentra min y max
    return null;
}

/**
 * Crea un Map generico a partir de dos arrays: uno de claves y otro de valores.
 */
function crearMapa<K, V>(claves: K[], valores: V[]): Map<K, V> {
    // TODO: combina ambos arrays en un Map
    return new Map();
}

/**
 * Implementa una funcion que agrupa elementos por una clave.
 */
function agruparPor<T, K extends string | number>(
    arr: T[],
    fn: (item: T) => K
): Record<string, T[]> {
    // TODO: agrupa usando la funcion como clave
    return {};
}

// Pruebas
console.log(miMap([1, 2, 3], x => x * 2));       // [2, 4, 6]
console.log(miFilter([1, 2, 3, 4], x => x > 2)); // [3, 4]
console.log(minMax([3, 1, 4, 1, 5]));             // { min: 1, max: 5 }
console.log(crearMapa(["a", "b"], [1, 2]));       // Map { 'a' => 1, 'b' => 2 }
