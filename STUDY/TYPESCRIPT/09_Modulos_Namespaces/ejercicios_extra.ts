// ============================================
// EJERCICIOS EXTRA - MODULOS Y NAMESPACES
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
        // TODO: guarda con tiempo de expiracion
    }

    export function get<T>(key: string): T | null {
        // TODO: retorna valor si no ha expirado, null si expiro o no existe
        return null;
    }

    export function has(key: string): boolean {
        // TODO: retorna true si existe y no ha expirado
        return false;
    }

    export function remove(key: string): boolean {
        // TODO: elimina entrada, retorna true si existia
        return false;
    }

    export function clear(): void {
        // TODO: limpia todo el cache
    }

    export function size(): number {
        // TODO: retorna cantidad de entradas (sin contar expiradas)
        return 0;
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
        // TODO
    }

    export function setIdioma(idioma: string): void {
        // TODO
    }

    export function t(clave: string): string {
        // TODO: retorna la traduccion o la clave si no existe
        return clave;
    }

    export function idiomasDisponibles(): string[] {
        // TODO
        return [];
    }
}

/**
 * Implementa un namespace para un simple Event Bus.
 */
namespace EventBus {
    type Listener = (...args: any[]) => void;
    const listeners: Map<string, Listener[]> = new Map();

    export function on(evento: string, callback: Listener): void {
        // TODO
    }

    export function once(evento: string, callback: Listener): void {
        // TODO: se ejecuta una sola vez
    }

    export function emit(evento: string, ...args: any[]): void {
        // TODO
    }

    export function off(evento: string, callback: Listener): void {
        // TODO
    }
}

// Pruebas
Cache.set("user", { name: "Ana" }, 5000);
console.log(Cache.get("user")); // { name: "Ana" }

I18n.agregarIdioma("es", { greeting: "Hola", farewell: "Adios" });
I18n.agregarIdioma("en", { greeting: "Hello", farewell: "Goodbye" });
I18n.setIdioma("es");
console.log(I18n.t("greeting")); // "Hola"
