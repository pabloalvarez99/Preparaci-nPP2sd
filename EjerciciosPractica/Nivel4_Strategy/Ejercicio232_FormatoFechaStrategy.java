package Nivel4_Strategy;

/**
 * ============================================
 * EJERCICIO 232: STRATEGY DE FORMATO DE FECHA
 * ============================================
 *
 * OBJETIVO: Formatear fecha (dia, mes, anio) en distintos estilos.
 *
 * INSTRUCCIONES:
 * 1. Crear interface FormatoFechaStrategy con:
 *    - String formatear(int dia, int mes, int anio)
 *    - String getNombre()
 *
 * 2. Crear implementaciones:
 *    - CortoStrategy: "dd/mm/aaaa" (ej. 07/02/2025)
 *    - LargoStrategy: "7 de febrero de 2025"
 *    - ISOStrategy: "aaaa-mm-dd"
 *    - USAStrategy: "mm/dd/aaaa"
 *
 * 3. Crear clase FormateadorFecha (Contexto):
 *    - FormatoFechaStrategy estrategia
 *    - setEstrategia(FormatoFechaStrategy s)
 *    - formatear(dia, mes, anio)
 *
 * 4. En el main:
 *    - Misma fecha en corto, ISO y USA
 *
 * SALIDA ESPERADA:
 * Corto: 07/02/2025
 * ISO: 2025-02-07
 * USA: 02/07/2025
 */

public class Ejercicio232_FormatoFechaStrategy {

    public static void main(String[] args) {
        // TODO: Implementar aquí

    }
}

// TODO: Crear interface FormatoFechaStrategy e implementaciones

// TODO: Crear clase FormateadorFecha (Contexto)
