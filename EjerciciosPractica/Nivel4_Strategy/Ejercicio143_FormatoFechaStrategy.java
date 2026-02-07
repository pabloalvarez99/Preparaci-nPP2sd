package Nivel4_Strategy;

/**
 * ============================================
 * EJERCICIO 143: STRATEGY DE FORMATO FECHA
 * ============================================
 *
 * OBJETIVO: Strategy para formatear fecha en distintos estilos.
 *
 * INSTRUCCIONES:
 * 1. Crear interface FormatoFechaStrategy con:
 *    - String formatear(int dia, int mes, int anio)
 *    - String getNombre()
 *
 * 2. Crear implementaciones:
 *
 *    FormatoCorto: "dd/mm/aaaa"
 *    FormatoLargo: "d de mes de aaaa" (ej. "7 de febrero de 2025")
 *    FormatoISO: "aaaa-mm-dd"
 *    FormatoUSA: "mm/dd/aaaa"
 *    FormatoRelativo: "hace N días" si es reciente, sino formato corto
 *
 * 3. Crear clase FechaFormateada (Contexto):
 *    - dia, mes, anio
 *    - FormatoFechaStrategy estrategia
 *    - setFormato(FormatoFechaStrategy s)
 *    - String formatear()
 *
 * 4. En el main:
 *    - 7/2/2025 en cada formato
 *
 * SALIDA ESPERADA:
 * Corto: 07/02/2025
 * Largo: 7 de febrero de 2025
 * ISO: 2025-02-07
 * USA: 02/07/2025
 */

public class Ejercicio143_FormatoFechaStrategy {

    public static void main(String[] args) {
        // TODO: Implementar aquí

    }
}

// TODO: Crear interface FormatoFechaStrategy e implementaciones

// TODO: Crear clase FechaFormateada (Contexto)
