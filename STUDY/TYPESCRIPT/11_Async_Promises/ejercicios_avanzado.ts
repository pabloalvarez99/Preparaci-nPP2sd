// ============================================
// EJERCICIOS AVANZADO - ASYNC Y PROMISES
// ============================================

/**
 * Implementa una clase AsyncQueue que procesa tareas una a una.
 */
class AsyncQueue {
    private cola: Array<() => Promise<any>> = [];
    private procesando: boolean = false;

    enqueue<T>(tarea: () => Promise<T>): Promise<T> {
        // TODO: agrega tarea a la cola y retorna una promesa con su resultado
        return tarea();
    }

    private async procesar(): Promise<void> {
        // TODO: procesa tareas de la cola una por una
    }

    get pendientes(): number {
        // TODO: retorna cantidad de tareas pendientes
        return 0;
    }
}

/**
 * Implementa una funcion debounce async.
 * Solo ejecuta la funcion si no se llama de nuevo en los siguientes ms milisegundos.
 */
function debounceAsync<T extends (...args: any[]) => Promise<any>>(
    fn: T,
    ms: number
): (...args: Parameters<T>) => Promise<ReturnType<T> extends Promise<infer R> ? R : never> {
    // TODO: implementa debounce
    return fn as any;
}

/**
 * Implementa un cache asincrono con TTL (time to live).
 */
class AsyncCache<T> {
    private cache: Map<string, { valor: T; expira: number }> = new Map();

    async obtener(
        clave: string,
        fetcher: () => Promise<T>,
        ttlMs: number
    ): Promise<T> {
        // TODO: retorna del cache si no expiro, sino ejecuta fetcher y guarda
        return fetcher();
    }

    invalidar(clave: string): void {
        // TODO: elimina entrada del cache
    }

    limpiarExpirados(): void {
        // TODO: elimina todas las entradas expiradas
    }
}

/**
 * Implementa un circuit breaker.
 * Si falla N veces seguidas, deja de intentar por un periodo de enfriamiento.
 */
class CircuitBreaker {
    private fallos: number = 0;
    private abierto: boolean = false;
    private ultimoFallo: number = 0;

    constructor(
        private maxFallos: number,
        private enfriamientoMs: number
    ) {}

    async ejecutar<T>(fn: () => Promise<T>): Promise<T> {
        // TODO: implementa logica del circuit breaker
        return fn();
    }

    get estado(): "cerrado" | "abierto" | "semi-abierto" {
        // TODO: retorna estado actual
        return "cerrado";
    }
}

// Pruebas
async function main() {
    const queue = new AsyncQueue();
    queue.enqueue(async () => { console.log("tarea 1"); return 1; });
    queue.enqueue(async () => { console.log("tarea 2"); return 2; });

    const cache = new AsyncCache<string>();
    const valor = await cache.obtener("key", async () => "hello", 5000);
    console.log(valor); // "hello"

    const breaker = new CircuitBreaker(3, 5000);
    console.log(breaker.estado); // "cerrado"
}
main();
