package Nivel4_Strategy;

/**
 * ============================================
 * EJERCICIO 162: STRATEGY DE RESPALDO (SIMULADO)
 * ============================================
 *
 * OBJETIVO: Strategy para "respaldar" datos en distintos destinos (simulado).
 *
 * INSTRUCCIONES:
 * 1. Crear interface RespaldoStrategy con:
 *    - void respaldar(String datos)
 *    - String getDestino()
 *    - boolean requiereConexion()
 *
 * 2. Crear implementaciones (simuladas, imprimir mensaje):
 *    - RespaldoLocal: "Guardando en disco local..."
 *    - RespaldoNube: "Subiendo a nube..."
 *    - RespaldoEmail: "Enviando por email a..."
 *    - RespaldoIncremental: "Respaldo incremental (solo cambios)..."
 *
 * 3. Crear clase RespaldoManager (Contexto):
 *    - RespaldoStrategy estrategia
 *    - setEstrategia(RespaldoStrategy s)
 *    - ejecutarRespaldo(String datos)
 *
 * 4. En el main:
 *    - Respaldo con Local y Nube
 *
 * SALIDA ESPERADA:
 * Destino: Local - Guardando en disco local: [datos]
 * Destino: Nube - Subiendo a nube: [datos]
 */

public class Ejercicio162_RespaldoStrategy {

    public static void main(String[] args) {
        // TODO: Implementar aquí

    }
}

// TODO: Crear interface RespaldoStrategy e implementaciones

// TODO: Crear clase RespaldoManager (Contexto)
