// ============================================
// EJERCICIOS INTERMEDIO - MODULOS Y NAMESPACES
// ============================================

/**
 * Crea un namespace anidado: App.Config y App.Logger.
 */
namespace App {
    export namespace Config {
        export let debug: boolean = false;
        export let version: string = "1.0.0";

        export function setDebug(value: boolean): void {
            // TODO
        }
    }

    export namespace Logger {
        export function info(msg: string): string {
            // TODO: retorna "[INFO] msg" (solo si debug es true, sino retorna "")
            return "";
        }

        export function error(msg: string): string {
            // TODO: retorna "[ERROR] msg" siempre
            return "";
        }
    }
}

/**
 * Simula un modulo de manejo de colecciones con funciones genericas.
 */
namespace Colecciones {
    export function unicos<T>(arr: T[]): T[] {
        // TODO: retorna array sin duplicados
        return [];
    }

    export function aplanar<T>(arr: T[][]): T[] {
        // TODO: aplana un array de arrays
        return [];
    }

    export function chunk<T>(arr: T[], size: number): T[][] {
        // TODO: divide el array en sub-arrays de tamanio size
        return [];
    }

    export function zip<A, B>(a: A[], b: B[]): [A, B][] {
        // TODO: combina dos arrays en pares
        return [];
    }
}

/**
 * Simula un modulo de manejo de fechas.
 */
namespace FechaUtils {
    export function formatear(fecha: Date): string {
        // TODO: retorna "DD/MM/YYYY"
        return "";
    }

    export function diasEntre(a: Date, b: Date): number {
        // TODO: retorna dias entre dos fechas
        return 0;
    }

    export function esFinDeSemana(fecha: Date): boolean {
        // TODO: retorna true si es sabado o domingo
        return false;
    }
}

// Pruebas
App.Config.setDebug(true);
console.log(App.Logger.info("inicio")); // "[INFO] inicio"
console.log(Colecciones.unicos([1, 2, 2, 3, 3])); // [1, 2, 3]
console.log(Colecciones.chunk([1,2,3,4,5], 2));     // [[1,2],[3,4],[5]]
console.log(FechaUtils.formatear(new Date(2024, 0, 15))); // "15/01/2024"
