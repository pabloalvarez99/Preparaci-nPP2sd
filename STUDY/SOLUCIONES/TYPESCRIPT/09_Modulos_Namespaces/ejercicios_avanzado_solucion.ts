// ============================================
// EJERCICIOS AVANZADO - MODULOS Y NAMESPACES - SOLUCION
// ============================================

/**
 * Implementa un sistema de plugins usando namespaces y tipos.
 */
namespace PluginSystem {
    export interface Plugin {
        name: string;
        version: string;
        execute(input: string): string;
    }

    const plugins: Map<string, Plugin> = new Map();

    export function registrar(plugin: Plugin): void {
        plugins.set(plugin.name, plugin);
    }

    export function ejecutar(nombre: string, input: string): string | null {
        const plugin = plugins.get(nombre);
        if (!plugin) return null;
        return plugin.execute(input);
    }

    export function listar(): string[] {
        return Array.from(plugins.keys());
    }

    export function desregistrar(nombre: string): boolean {
        return plugins.delete(nombre);
    }
}

/**
 * Implementa un namespace de validacion con reglas encadenables.
 */
namespace ValidacionAvanzada {
    export interface ReglaValidacion {
        nombre: string;
        validar: (valor: any) => boolean;
        mensaje: string;
    }

    export class Validador {
        private reglas: ReglaValidacion[] = [];

        agregarRegla(regla: ReglaValidacion): this {
            this.reglas.push(regla);
            return this;
        }

        validar(valor: any): { valido: boolean; errores: string[] } {
            const errores: string[] = [];
            for (const regla of this.reglas) {
                if (!regla.validar(valor)) {
                    errores.push(regla.mensaje);
                }
            }
            return { valido: errores.length === 0, errores };
        }
    }
}

/**
 * Simula un sistema de middleware (como Express).
 */
namespace Middleware {
    export type Handler = (ctx: Context, next: () => void) => void;

    export interface Context {
        path: string;
        method: string;
        body: string;
        headers: Record<string, string>;
    }

    const middlewares: Handler[] = [];

    export function usar(handler: Handler): void {
        middlewares.push(handler);
    }

    export function procesar(ctx: Context): Context {
        let index = 0;
        function next(): void {
            if (index < middlewares.length) {
                const handler = middlewares[index++];
                handler(ctx, next);
            }
        }
        next();
        return ctx;
    }

    export function limpiar(): void {
        middlewares.length = 0;
    }
}

// Pruebas
PluginSystem.registrar({
    name: "upper",
    version: "1.0",
    execute: (input) => input.toUpperCase()
});
console.log(PluginSystem.ejecutar("upper", "hola")); // "HOLA"
console.log(PluginSystem.listar());                   // ["upper"]
