// ============================================
// SOLUCION EJERCICIOS INTERMEDIO - ASYNC Y PROMISES
// ============================================

/**
 * Ejecuta un array de funciones async en secuencia (una tras otra).
 * Retorna un array con todos los resultados.
 */
async function ejecutarEnSecuencia<T>(
    tareas: Array<() => Promise<T>>
): Promise<T[]> {
    const resultados: T[] = [];
    for (const tarea of tareas) {
        const resultado = await tarea();
        resultados.push(resultado);
    }
    return resultados;
}

/**
 * Implementa un timeout: si la promesa no se resuelve en ms milisegundos,
 * rechaza con "Timeout".
 */
function conTimeout<T>(promesa: Promise<T>, ms: number): Promise<T> {
    const timeout = new Promise<never>((_, reject) => {
        setTimeout(() => reject("Timeout"), ms);
    });
    return Promise.race([promesa, timeout]);
}

/**
 * Simula una API paginada. Dada una funcion que obtiene una pagina,
 * obtiene todas las paginas hasta que retorne un array vacio.
 */
async function obtenerTodasLasPaginas<T>(
    obtenerPagina: (pagina: number) => Promise<T[]>
): Promise<T[]> {
    const todosLosResultados: T[] = [];
    let pagina = 1;
    while (true) {
        const datos = await obtenerPagina(pagina);
        if (datos.length === 0) break;
        todosLosResultados.push(...datos);
        pagina++;
    }
    return todosLosResultados;
}

/**
 * Implementa un semaforo: ejecuta hasta N promesas en paralelo.
 */
async function pool<T>(
    tareas: Array<() => Promise<T>>,
    concurrencia: number
): Promise<T[]> {
    const resultados: T[] = new Array(tareas.length);
    let indiceActual = 0;

    async function ejecutarSiguiente(): Promise<void> {
        while (indiceActual < tareas.length) {
            const miIndice = indiceActual++;
            resultados[miIndice] = await tareas[miIndice]();
        }
    }

    const workers: Promise<void>[] = [];
    for (let i = 0; i < Math.min(concurrencia, tareas.length); i++) {
        workers.push(ejecutarSiguiente());
    }
    await Promise.all(workers);

    return resultados;
}

/**
 * Mapea un array de forma asincrona (como Promise.all + map).
 */
async function mapAsync<T, U>(
    arr: T[],
    fn: (item: T, index: number) => Promise<U>
): Promise<U[]> {
    return Promise.all(arr.map((item, index) => fn(item, index)));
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

    console.log(await mapAsync([1, 2, 3], async (x) => x * 2)); // [2, 4, 6]

    // Probar obtenerTodasLasPaginas
    const datos = await obtenerTodasLasPaginas(async (pagina) => {
        if (pagina <= 3) return [pagina * 10 + 1, pagina * 10 + 2];
        return [];
    });
    console.log("Todas las paginas:", datos); // [11, 12, 21, 22, 31, 32]

    // Probar pool
    const tareasPool = [
        () => Promise.resolve("a"),
        () => Promise.resolve("b"),
        () => Promise.resolve("c"),
        () => Promise.resolve("d"),
    ];
    console.log("Pool:", await pool(tareasPool, 2)); // ["a", "b", "c", "d"]
}
main();
