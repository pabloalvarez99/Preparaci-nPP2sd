// ============================================
// EJERCICIOS GENERALES - ASYNC Y PROMISES
// ============================================

/**
 * Crea una Promise que se resuelve despues de ms milisegundos con el mensaje dado.
 */
function delay(ms: number, mensaje: string): Promise<string> {
    // TODO: usa new Promise con setTimeout
    return Promise.resolve("");
}

/**
 * Simula obtener un usuario por id. Si id > 0 resuelve con un objeto,
 * si id <= 0 rechaza con "Usuario no encontrado".
 */
function obtenerUsuario(id: number): Promise<{ id: number; nombre: string }> {
    // TODO: simula con Promise
    return Promise.reject("no implementado");
}

/**
 * Ejecuta dos promesas en paralelo y retorna ambos resultados.
 */
async function ejecutarEnParalelo<A, B>(
    p1: Promise<A>,
    p2: Promise<B>
): Promise<[A, B]> {
    // TODO: usa Promise.all
    return [await p1, await p2];
}

/**
 * Ejecuta un array de promesas y retorna solo las que se resolvieron exitosamente.
 */
async function soloExitosas<T>(promesas: Promise<T>[]): Promise<T[]> {
    // TODO: usa Promise.allSettled
    return [];
}

/**
 * Implementa un retry: intenta ejecutar fn hasta maxIntentos veces.
 * Si falla todos los intentos, lanza el ultimo error.
 */
async function conReintentos<T>(
    fn: () => Promise<T>,
    maxIntentos: number
): Promise<T> {
    // TODO: implementa logica de reintentos
    return fn();
}

// Pruebas
async function main() {
    console.log(await delay(100, "hola"));    // "hola"
    console.log(await obtenerUsuario(1));      // { id: 1, nombre: ... }
    console.log(await ejecutarEnParalelo(
        delay(100, "a"),
        delay(200, "b")
    )); // ["a", "b"]
}
main();
