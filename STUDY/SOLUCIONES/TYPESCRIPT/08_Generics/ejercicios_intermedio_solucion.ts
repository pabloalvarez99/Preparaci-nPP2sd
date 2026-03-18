// ============================================
// EJERCICIOS INTERMEDIO - GENERICS - SOLUCION
// ============================================

/**
 * Implementa una funcion generica map que transforma cada elemento.
 */
function miMap<T, U>(arr: T[], fn: (item: T) => U): U[] {
    const resultado: U[] = [];
    for (const item of arr) {
        resultado.push(fn(item));
    }
    return resultado;
}

/**
 * Implementa una funcion generica filter.
 */
function miFilter<T>(arr: T[], fn: (item: T) => boolean): T[] {
    const resultado: T[] = [];
    for (const item of arr) {
        if (fn(item)) {
            resultado.push(item);
        }
    }
    return resultado;
}

/**
 * Retorna un objeto con las claves "min" y "max" de un array.
 * Constraint: T debe ser comparable con < y >.
 */
function minMax<T extends number | string>(arr: T[]): { min: T; max: T } | null {
    if (arr.length === 0) return null;
    let min = arr[0];
    let max = arr[0];
    for (const item of arr) {
        if (item < min) min = item;
        if (item > max) max = item;
    }
    return { min, max };
}

/**
 * Crea un Map generico a partir de dos arrays: uno de claves y otro de valores.
 */
function crearMapa<K, V>(claves: K[], valores: V[]): Map<K, V> {
    const mapa = new Map<K, V>();
    const len = Math.min(claves.length, valores.length);
    for (let i = 0; i < len; i++) {
        mapa.set(claves[i], valores[i]);
    }
    return mapa;
}

/**
 * Implementa una funcion que agrupa elementos por una clave.
 */
function agruparPor<T, K extends string | number>(
    arr: T[],
    fn: (item: T) => K
): Record<string, T[]> {
    const resultado: Record<string, T[]> = {};
    for (const item of arr) {
        const clave = String(fn(item));
        if (!resultado[clave]) {
            resultado[clave] = [];
        }
        resultado[clave].push(item);
    }
    return resultado;
}

// Pruebas
console.log(miMap([1, 2, 3], x => x * 2));       // [2, 4, 6]
console.log(miFilter([1, 2, 3, 4], x => x > 2)); // [3, 4]
console.log(minMax([3, 1, 4, 1, 5]));             // { min: 1, max: 5 }
console.log(crearMapa(["a", "b"], [1, 2]));       // Map { 'a' => 1, 'b' => 2 }
