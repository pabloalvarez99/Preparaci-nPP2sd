// ============================================
// EJERCICIOS INTERMEDIO - MODULOS Y NAMESPACES - SOLUCION
// ============================================

/**
 * Crea un namespace anidado: App.Config y App.Logger.
 */
namespace App {
    export namespace Config {
        export let debug: boolean = false;
        export let version: string = "1.0.0";

        export function setDebug(value: boolean): void {
            debug = value;
        }
    }

    export namespace Logger {
        export function info(msg: string): string {
            if (Config.debug) {
                return `[INFO] ${msg}`;
            }
            return "";
        }

        export function error(msg: string): string {
            return `[ERROR] ${msg}`;
        }
    }
}

/**
 * Simula un modulo de manejo de colecciones con funciones genericas.
 */
namespace Colecciones {
    export function unicos<T>(arr: T[]): T[] {
        return [...new Set(arr)];
    }

    export function aplanar<T>(arr: T[][]): T[] {
        const resultado: T[] = [];
        for (const subArr of arr) {
            resultado.push(...subArr);
        }
        return resultado;
    }

    export function chunk<T>(arr: T[], size: number): T[][] {
        const resultado: T[][] = [];
        for (let i = 0; i < arr.length; i += size) {
            resultado.push(arr.slice(i, i + size));
        }
        return resultado;
    }

    export function zip<A, B>(a: A[], b: B[]): [A, B][] {
        const len = Math.min(a.length, b.length);
        const resultado: [A, B][] = [];
        for (let i = 0; i < len; i++) {
            resultado.push([a[i], b[i]]);
        }
        return resultado;
    }
}

/**
 * Simula un modulo de manejo de fechas.
 */
namespace FechaUtils {
    export function formatear(fecha: Date): string {
        const dia = String(fecha.getDate()).padStart(2, "0");
        const mes = String(fecha.getMonth() + 1).padStart(2, "0");
        const anio = fecha.getFullYear();
        return `${dia}/${mes}/${anio}`;
    }

    export function diasEntre(a: Date, b: Date): number {
        const diffMs = Math.abs(b.getTime() - a.getTime());
        return Math.floor(diffMs / (1000 * 60 * 60 * 24));
    }

    export function esFinDeSemana(fecha: Date): boolean {
        const dia = fecha.getDay();
        return dia === 0 || dia === 6;
    }
}

// Pruebas
App.Config.setDebug(true);
console.log(App.Logger.info("inicio")); // "[INFO] inicio"
console.log(Colecciones.unicos([1, 2, 2, 3, 3])); // [1, 2, 3]
console.log(Colecciones.chunk([1,2,3,4,5], 2));     // [[1,2],[3,4],[5]]
console.log(FechaUtils.formatear(new Date(2024, 0, 15))); // "15/01/2024"
