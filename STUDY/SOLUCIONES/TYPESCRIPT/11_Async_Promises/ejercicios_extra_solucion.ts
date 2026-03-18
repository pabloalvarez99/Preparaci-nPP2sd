// ============================================
// SOLUCION EJERCICIOS EXTRA - ASYNC Y PROMISES
// ============================================

/**
 * Implementa un EventEmitter asincrono.
 * Los handlers pueden ser async y se esperan todos antes de continuar.
 */
class AsyncEventEmitter {
    private handlers: Map<string, Array<(data: any) => Promise<void>>> = new Map();

    on(evento: string, handler: (data: any) => Promise<void>): void {
        if (!this.handlers.has(evento)) {
            this.handlers.set(evento, []);
        }
        this.handlers.get(evento)!.push(handler);
    }

    async emit(evento: string, data: any): Promise<void> {
        const listeners = this.handlers.get(evento);
        if (listeners) {
            await Promise.all(listeners.map((handler) => handler(data)));
        }
    }

    off(evento: string, handler: (data: any) => Promise<void>): void {
        const listeners = this.handlers.get(evento);
        if (listeners) {
            const index = listeners.indexOf(handler);
            if (index !== -1) {
                listeners.splice(index, 1);
            }
        }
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
    let ultimaEjecucion = 0;
    let pendiente: Promise<any> | null = null;

    return ((...args: any[]) => {
        const ahora = Date.now();
        const tiempoRestante = ms - (ahora - ultimaEjecucion);

        if (tiempoRestante <= 0) {
            ultimaEjecucion = ahora;
            return fn(...args);
        }

        if (!pendiente) {
            pendiente = new Promise((resolve) => {
                setTimeout(async () => {
                    ultimaEjecucion = Date.now();
                    pendiente = null;
                    resolve(await fn(...args));
                }, tiempoRestante);
            });
        }
        return pendiente;
    }) as T;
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
    const resultados = new Map<string, any>();
    const tareasMap = new Map<string, TareaConDependencia>();
    const promesasEnCurso = new Map<string, Promise<any>>();

    for (const tarea of tareas) {
        tareasMap.set(tarea.id, tarea);
    }

    async function ejecutarTarea(id: string): Promise<any> {
        if (resultados.has(id)) {
            return resultados.get(id);
        }
        if (promesasEnCurso.has(id)) {
            return promesasEnCurso.get(id);
        }

        const tarea = tareasMap.get(id);
        if (!tarea) throw new Error(`Tarea no encontrada: ${id}`);

        const promesa = (async () => {
            // Esperar dependencias en paralelo
            await Promise.all(tarea.dependencias.map((dep) => ejecutarTarea(dep)));
            const resultado = await tarea.ejecutar();
            resultados.set(id, resultado);
            return resultado;
        })();

        promesasEnCurso.set(id, promesa);
        return promesa;
    }

    await Promise.all(tareas.map((t) => ejecutarTarea(t.id)));
    return resultados;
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
    const inicio = Date.now();

    while (true) {
        const resultado = await fn();
        if (condicion(resultado)) {
            return resultado;
        }
        if (Date.now() - inicio >= timeoutMs) {
            throw new Error("Timeout: la condicion no se cumplio a tiempo");
        }
        await new Promise((resolve) => setTimeout(resolve, intervaloMs));
    }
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

    // Probar ejecutarConDependencias
    const resultadosDeps = await ejecutarConDependencias([
        { id: "a", dependencias: [], ejecutar: async () => "resultado_a" },
        { id: "b", dependencias: ["a"], ejecutar: async () => "resultado_b" },
        { id: "c", dependencias: ["a"], ejecutar: async () => "resultado_c" },
        { id: "d", dependencias: ["b", "c"], ejecutar: async () => "resultado_d" },
    ]);
    console.log("Dependencias:", Object.fromEntries(resultadosDeps));
}
main();
