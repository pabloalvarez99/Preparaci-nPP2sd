// ============================================
// EJERCICIOS INTERMEDIO - ASYNC Y PROMISES
// ============================================

/**
 * Ejecuta un array de funciones async en secuencia (una tras otra).
 * Retorna un array con todos los resultados.
 */
async function ejecutarEnSecuencia<T>(
    tareas: Array<() => Promise<T>>
): Promise<T[]> {
    // TODO: ejecuta cada tarea esperando la anterior
    return [];
}

/**
 * Implementa un timeout: si la promesa no se resuelve en ms milisegundos,
 * rechaza con "Timeout".
 */
function conTimeout<T>(promesa: Promise<T>, ms: number): Promise<T> {
    // TODO: usa Promise.race con un setTimeout que rechaza
    return promesa;
}

/**
 * Simula una API paginada. Dada una funcion que obtiene una pagina,
 * obtiene todas las paginas hasta que retorne un array vacio.
 */
async function obtenerTodasLasPaginas<T>(
    obtenerPagina: (pagina: number) => Promise<T[]>
): Promise<T[]> {
    // TODO: itera paginas hasta que venga vacia
    return [];
}

/**
 * Implementa un semaforo: ejecuta hasta N promesas en paralelo.
 */
async function pool<T>(
    tareas: Array<() => Promise<T>>,
    concurrencia: number
): Promise<T[]> {
    // TODO: limita ejecucion paralela a `concurrencia` tareas a la vez
    return [];
}

/**
 * Mapea un array de forma asincrona (como Promise.all + map).
 */
async function mapAsync<T, U>(
    arr: T[],
    fn: (item: T, index: number) => Promise<U>
): Promise<U[]> {
    // TODO: aplica fn a cada elemento en paralelo
    return [];
}

// Pruebas
async function main() {
    const tareas = [
        () => Promise.resolve(1),
        () => Promise.resolve(2),
        () => Promise.resolve(3)
    ];
    console.log(await ejecutarEnSecuencia(tareas)); // [1, 2, 3]

    try {
        await conTimeout(new Promise(() => {}), 100);
    } catch (e) {
        console.log(e); // "Timeout"
    }

    console.log(await mapAsync([1,2,3], async (x) => x * 2)); // [2,4,6]
}
main();
