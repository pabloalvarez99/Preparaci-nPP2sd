// ============================================
// SOLUCION EJERCICIOS AVANZADO - ASYNC Y PROMISES
// ============================================

/**
 * Implementa una clase AsyncQueue que procesa tareas una a una.
 */
class AsyncQueue {
    private cola: Array<{ tarea: () => Promise<any>; resolve: (v: any) => void; reject: (e: any) => void }> = [];
    private procesando: boolean = false;

    enqueue<T>(tarea: () => Promise<T>): Promise<T> {
        return new Promise<T>((resolve, reject) => {
            this.cola.push({ tarea, resolve, reject });
            if (!this.procesando) {
                this.procesar();
            }
        });
    }

    private async procesar(): Promise<void> {
        this.procesando = true;
        while (this.cola.length > 0) {
            const item = this.cola.shift()!;
            try {
                const resultado = await item.tarea();
                item.resolve(resultado);
            } catch (error) {
                item.reject(error);
            }
        }
        this.procesando = false;
    }

    get pendientes(): number {
        return this.cola.length;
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
    let timeoutId: ReturnType<typeof setTimeout> | null = null;
    let pendingResolve: ((value: any) => void) | null = null;
    let pendingReject: ((reason: any) => void) | null = null;

    return (...args: Parameters<T>) => {
        return new Promise((resolve, reject) => {
            if (timeoutId !== null) {
                clearTimeout(timeoutId);
                // Resuelve la promesa anterior con undefined ya que fue cancelada
                if (pendingResolve) {
                    pendingResolve(undefined);
                }
            }
            pendingResolve = resolve;
            pendingReject = reject;
            timeoutId = setTimeout(async () => {
                timeoutId = null;
                try {
                    const resultado = await fn(...args);
                    resolve(resultado);
                } catch (error) {
                    reject(error);
                }
                pendingResolve = null;
                pendingReject = null;
            }, ms);
        });
    };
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
        const entrada = this.cache.get(clave);
        if (entrada && Date.now() < entrada.expira) {
            return entrada.valor;
        }
        const valor = await fetcher();
        this.cache.set(clave, { valor, expira: Date.now() + ttlMs });
        return valor;
    }

    invalidar(clave: string): void {
        this.cache.delete(clave);
    }

    limpiarExpirados(): void {
        const ahora = Date.now();
        for (const [clave, entrada] of this.cache) {
            if (ahora >= entrada.expira) {
                this.cache.delete(clave);
            }
        }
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
        if (this.abierto) {
            const tiempoTranscurrido = Date.now() - this.ultimoFallo;
            if (tiempoTranscurrido < this.enfriamientoMs) {
                throw new Error("Circuito abierto: demasiados fallos consecutivos");
            }
            // Semi-abierto: intentar una vez
            try {
                const resultado = await fn();
                this.fallos = 0;
                this.abierto = false;
                return resultado;
            } catch (error) {
                this.ultimoFallo = Date.now();
                throw error;
            }
        }

        try {
            const resultado = await fn();
            this.fallos = 0;
            return resultado;
        } catch (error) {
            this.fallos++;
            this.ultimoFallo = Date.now();
            if (this.fallos >= this.maxFallos) {
                this.abierto = true;
            }
            throw error;
        }
    }

    get estado(): "cerrado" | "abierto" | "semi-abierto" {
        if (!this.abierto) return "cerrado";
        const tiempoTranscurrido = Date.now() - this.ultimoFallo;
        if (tiempoTranscurrido >= this.enfriamientoMs) return "semi-abierto";
        return "abierto";
    }
}

// Pruebas
async function main() {
    const queue = new AsyncQueue();
    const r1 = queue.enqueue(async () => { console.log("tarea 1"); return 1; });
    const r2 = queue.enqueue(async () => { console.log("tarea 2"); return 2; });
    console.log("Resultados queue:", await r1, await r2);

    const cache = new AsyncCache<string>();
    let fetchCount = 0;
    const valor1 = await cache.obtener("key", async () => { fetchCount++; return "hello"; }, 5000);
    const valor2 = await cache.obtener("key", async () => { fetchCount++; return "hello2"; }, 5000);
    console.log("Cache:", valor1, valor2, "fetches:", fetchCount); // "hello" "hello" fetches: 1

    const breaker = new CircuitBreaker(3, 5000);
    console.log("Estado inicial:", breaker.estado); // "cerrado"

    // Provocar fallos
    for (let i = 0; i < 3; i++) {
        try {
            await breaker.ejecutar(async () => { throw new Error("fallo"); });
        } catch {}
    }
    console.log("Estado despues de 3 fallos:", breaker.estado); // "abierto"
}
main();
