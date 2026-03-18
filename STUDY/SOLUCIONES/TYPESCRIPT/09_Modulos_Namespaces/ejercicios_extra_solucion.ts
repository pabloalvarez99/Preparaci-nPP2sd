// ============================================
// EJERCICIOS EXTRA - MODULOS Y NAMESPACES - SOLUCION
// ============================================

/**
 * Implementa un namespace para un mini sistema de cache.
 */
namespace Cache {
    interface CacheEntry<T> {
        value: T;
        expiry: number;
    }

    const store: Map<string, CacheEntry<any>> = new Map();

    export function set<T>(key: string, value: T, ttlMs: number): void {
        store.set(key, { value, expiry: Date.now() + ttlMs });
    }

    export function get<T>(key: string): T | null {
        const entry = store.get(key);
        if (!entry) return null;
        if (Date.now() > entry.expiry) {
            store.delete(key);
            return null;
        }
        return entry.value as T;
    }

    export function has(key: string): boolean {
        const entry = store.get(key);
        if (!entry) return false;
        if (Date.now() > entry.expiry) {
            store.delete(key);
            return false;
        }
        return true;
    }

    export function remove(key: string): boolean {
        return store.delete(key);
    }

    export function clear(): void {
        store.clear();
    }

    export function size(): number {
        let count = 0;
        const now = Date.now();
        for (const [key, entry] of store) {
            if (now <= entry.expiry) {
                count++;
            } else {
                store.delete(key);
            }
        }
        return count;
    }
}

/**
 * Implementa un namespace para un sistema de internacionalizacion (i18n).
 */
namespace I18n {
    type Translations = Record<string, Record<string, string>>;

    const traducciones: Translations = {};
    let idiomaActual: string = "es";

    export function agregarIdioma(idioma: string, textos: Record<string, string>): void {
        traducciones[idioma] = textos;
    }

    export function setIdioma(idioma: string): void {
        idiomaActual = idioma;
    }

    export function t(clave: string): string {
        const idioma = traducciones[idiomaActual];
        if (!idioma) return clave;
        return idioma[clave] ?? clave;
    }

    export function idiomasDisponibles(): string[] {
        return Object.keys(traducciones);
    }
}

/**
 * Implementa un namespace para un simple Event Bus.
 */
namespace EventBus {
    type Listener = (...args: any[]) => void;
    const listeners: Map<string, Listener[]> = new Map();

    export function on(evento: string, callback: Listener): void {
        if (!listeners.has(evento)) {
            listeners.set(evento, []);
        }
        listeners.get(evento)!.push(callback);
    }

    export function once(evento: string, callback: Listener): void {
        const wrapper: Listener = (...args: any[]) => {
            callback(...args);
            off(evento, wrapper);
        };
        on(evento, wrapper);
    }

    export function emit(evento: string, ...args: any[]): void {
        const cbs = listeners.get(evento);
        if (cbs) {
            for (const cb of [...cbs]) {
                cb(...args);
            }
        }
    }

    export function off(evento: string, callback: Listener): void {
        const cbs = listeners.get(evento);
        if (cbs) {
            listeners.set(evento, cbs.filter(cb => cb !== callback));
        }
    }
}

// Pruebas
Cache.set("user", { name: "Ana" }, 5000);
console.log(Cache.get("user")); // { name: "Ana" }

I18n.agregarIdioma("es", { greeting: "Hola", farewell: "Adios" });
I18n.agregarIdioma("en", { greeting: "Hello", farewell: "Goodbye" });
I18n.setIdioma("es");
console.log(I18n.t("greeting")); // "Hola"
