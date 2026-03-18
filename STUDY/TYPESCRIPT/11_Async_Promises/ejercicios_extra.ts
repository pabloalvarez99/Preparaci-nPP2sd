// ============================================
// EJERCICIOS EXTRA - ASYNC Y PROMISES
// ============================================

/**
 * Implementa un EventEmitter asincrono.
 * Los handlers pueden ser async y se esperan todos antes de continuar.
 */
class AsyncEventEmitter {
    private handlers: Map<string, Array<(data: any) => Promise<void>>> = new Map();

    on(evento: string, handler: (data: any) => Promise<void>): void {
        // TODO
    }

    async emit(evento: string, data: any): Promise<void> {
        // TODO: ejecuta todos los handlers y espera que terminen
    }

    off(evento: string, handler: (data: any) => Promise<void>): void {
        // TODO
    }
}

/**
 * Implementa una funcion throttle async.
 * Ejecuta como maximo una vez cada ms milisegundos.
 */
function throttleAsync<T extends (...args: any[]) => Promise<any>>(
    fn: T,
    ms: number
): T {
    // TODO: implementa throttle
    return fn;
}

/**
 * Implementa un sistema de tareas con dependencias.
 * Cada tarea puede depender de otras tareas que deben completarse primero.
 */
interface TareaConDependencia {
    id: string;
    dependencias: string[];
    ejecutar: () => Promise<any>;
}

async function ejecutarConDependencias(
    tareas: TareaConDependencia[]
): Promise<Map<string, any>> {
    // TODO: ejecuta tareas respetando dependencias (paralelo cuando sea posible)
    return new Map();
}

/**
 * Implementa una funcion que hace polling hasta que se cumpla una condicion.
 */
async function pollHasta<T>(
    fn: () => Promise<T>,
    condicion: (resultado: T) => boolean,
    intervaloMs: number,
    timeoutMs: number
): Promise<T> {
    // TODO: llama fn cada intervaloMs hasta que condicion sea true o expire timeout
    return fn();
}

// Pruebas
async function main() {
    const emitter = new AsyncEventEmitter();
    emitter.on("data", async (d) => console.log("Handler 1:", d));
    emitter.on("data", async (d) => console.log("Handler 2:", d));
    await emitter.emit("data", { msg: "test" });

    let counter = 0;
    const resultado = await pollHasta(
        async () => ++counter,
        (n) => n >= 3,
        10,
        5000
    );
    console.log("Poll resultado:", resultado); // 3
}
main();
