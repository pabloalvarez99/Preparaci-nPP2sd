// ============================================
// SOLUCION EJERCICIOS GENERALES - ASYNC Y PROMISES
// ============================================

/**
 * Crea una Promise que se resuelve despues de ms milisegundos con el mensaje dado.
 */
function delay(ms: number, mensaje: string): Promise<string> {
    return new Promise((resolve) => {
        setTimeout(() => resolve(mensaje), ms);
    });
}

/**
 * Simula obtener un usuario por id. Si id > 0 resuelve con un objeto,
 * si id <= 0 rechaza con "Usuario no encontrado".
 */
function obtenerUsuario(id: number): Promise<{ id: number; nombre: string }> {
    return new Promise((resolve, reject) => {
        setTimeout(() => {
            if (id > 0) {
                resolve({ id, nombre: `Usuario_${id}` });
            } else {
                reject("Usuario no encontrado");
            }
        }, 100);
    });
}

/**
 * Ejecuta dos promesas en paralelo y retorna ambos resultados.
 */
async function ejecutarEnParalelo<A, B>(
    p1: Promise<A>,
    p2: Promise<B>
): Promise<[A, B]> {
    const resultados = await Promise.all([p1, p2]);
    return resultados as [A, B];
}

/**
 * Ejecuta un array de promesas y retorna solo las que se resolvieron exitosamente.
 */
async function soloExitosas<T>(promesas: Promise<T>[]): Promise<T[]> {
    const resultados = await Promise.allSettled(promesas);
    return resultados
        .filter((r): r is PromiseFulfilledResult<T> => r.status === "fulfilled")
        .map((r) => r.value);
}

/**
 * Implementa un retry: intenta ejecutar fn hasta maxIntentos veces.
 * Si falla todos los intentos, lanza el ultimo error.
 */
async function conReintentos<T>(
    fn: () => Promise<T>,
    maxIntentos: number
): Promise<T> {
    let ultimoError: unknown;
    for (let i = 0; i < maxIntentos; i++) {
        try {
            return await fn();
        } catch (error) {
            ultimoError = error;
        }
    }
    throw ultimoError;
}

// Pruebas
async function main() {
    console.log(await delay(100, "hola"));    // "hola"
    console.log(await obtenerUsuario(1));      // { id: 1, nombre: "Usuario_1" }
    console.log(await ejecutarEnParalelo(
        delay(100, "a"),
        delay(200, "b")
    )); // ["a", "b"]

    // Probar soloExitosas
    const resultados = await soloExitosas([
        Promise.resolve(1),
        Promise.reject("error"),
        Promise.resolve(3)
    ]);
    console.log("Solo exitosas:", resultados); // [1, 3]

    // Probar conReintentos
    let intento = 0;
    const resultado = await conReintentos(async () => {
        intento++;
        if (intento < 3) throw new Error("fallo");
        return "exito en intento " + intento;
    }, 5);
    console.log("Con reintentos:", resultado); // "exito en intento 3"
}
main();
