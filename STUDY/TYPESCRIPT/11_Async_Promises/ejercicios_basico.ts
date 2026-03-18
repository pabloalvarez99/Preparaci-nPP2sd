// ============================================
// EJERCICIOS BASICO - ASYNC Y PROMISES
// ============================================

/**
 * Crea una Promise que se resuelve inmediatamente con el valor dado.
 */
function promesaInmediata<T>(valor: T): Promise<T> {
    // TODO: usa Promise.resolve
    return Promise.resolve(valor);
}

/**
 * Crea una Promise que se rechaza inmediatamente con el error dado.
 */
function promesaRechazada(mensaje: string): Promise<never> {
    // TODO: usa Promise.reject
    return Promise.reject(mensaje);
}

/**
 * Funcion async que retorna el doble de un numero (simula operacion asincrona).
 */
async function dobleAsync(n: number): Promise<number> {
    // TODO: retorna n * 2
    return 0;
}

/**
 * Funcion async que concatena dos strings con un separador.
 */
async function concatenarAsync(a: string, b: string, sep: string): Promise<string> {
    // TODO: retorna a + sep + b
    return "";
}

/**
 * Usa try/catch para manejar una promesa que puede fallar.
 * Si falla, retorna el string "error: " + mensaje del error.
 */
async function manejarError(promesa: Promise<string>): Promise<string> {
    // TODO: try/catch
    return "";
}

// Pruebas
async function main() {
    console.log(await promesaInmediata(42));        // 42
    console.log(await dobleAsync(5));                // 10
    console.log(await concatenarAsync("hola", "mundo", " ")); // "hola mundo"
    console.log(await manejarError(Promise.reject("fallo"))); // "error: fallo"
}
main();
