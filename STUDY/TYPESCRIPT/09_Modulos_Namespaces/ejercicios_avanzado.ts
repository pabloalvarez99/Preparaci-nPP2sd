// ============================================
// EJERCICIOS AVANZADO - MODULOS Y NAMESPACES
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
        // TODO: registra el plugin por nombre
    }

    export function ejecutar(nombre: string, input: string): string | null {
        // TODO: ejecuta el plugin si existe, retorna null si no
        return null;
    }

    export function listar(): string[] {
        // TODO: retorna nombres de plugins registrados
        return [];
    }

    export function desregistrar(nombre: string): boolean {
        // TODO: elimina plugin, retorna true si existia
        return false;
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
            // TODO: agrega regla y retorna this para encadenar
            return this;
        }

        validar(valor: any): { valido: boolean; errores: string[] } {
            // TODO: ejecuta todas las reglas y recopila errores
            return { valido: true, errores: [] };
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
        // TODO: agrega middleware
    }

    export function procesar(ctx: Context): Context {
        // TODO: ejecuta todos los middlewares en orden
        return ctx;
    }

    export function limpiar(): void {
        // TODO: elimina todos los middlewares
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
