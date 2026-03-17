package Nivel4_Strategy;

/**
 * ============================================
 * EJERCICIO 214: STRATEGY DE COMPRESIÓN (SIMULADA)
 * ============================================
 *
 * OBJETIVO: Strategy para comprimir/descomprimir (simulado con prefijos).
 *
 * INSTRUCCIONES:
 * 1. Crear interface CompresionStrategy con:
 *    - String comprimir(String datos)
 *    - String descomprimir(String datos)
 *    - String getNombre()
 *    - double getRatioCompresion() (ej. 0.5 = 50% tamaño)
 *
 * 2. Crear implementaciones (simuladas):
 *    - SinCompresion: devuelve igual
 *    - RLEStrategy: "AAA" -> "3A", "B" -> "1B" (run-length)
 *    - PrefijoStrategy: agregar "[ZIP]" al inicio (simulado)
 *
 * 3. Crear clase Compresor (Contexto):
 *    - CompresionStrategy estrategia
 *    - setEstrategia(CompresionStrategy s)
 *    - comprimir(String datos) / descomprimir(String datos)
 *
 * 4. En el main:
 *    - "AAAAABBB" con RLE -> "5A3B", descomprimir
 *
 * SALIDA ESPERADA:
 * Original: AAAABBB
 * RLE: 4A3B
 * Descomprimido: AAAABBB
 */

public class Ejercicio214_CompresionStrategy {

    public static void main(String[] args) {
        // TODO: Implementar aquí

    }
}

// TODO: Crear interface CompresionStrategy e implementaciones

// TODO: Crear clase Compresor (Contexto)
