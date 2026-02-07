package Nivel4_Strategy;

/**
 * ============================================
 * EJERCICIO 124: STRATEGY DE COMPRESIÓN (SIMULADA)
 * ============================================
 *
 * OBJETIVO: Strategy para distintos "algoritmos" de compresión simulados.
 *
 * INSTRUCCIONES:
 * 1. Crear interface CompresionStrategy con:
 *    - String comprimir(String datos)
 *    - String descomprimir(String datos)
 *    - String getNombre()
 *    - double getRatioCompresion() // ej. 0.5 = 50% del original
 *
 * 2. Crear implementaciones (simuladas):
 *
 *    SinCompresion:
 *    - comprimir: retorna igual
 *    - getRatioCompresion(): 1.0
 *
 *    CompresionRLE (Run-Length simulado):
 *    - comprimir: "aaa" -> "3a", "b" -> "1b"
 *    - getNombre(): "RLE"
 *    - getRatioCompresion(): 0.7
 *
 *    CompresionDiccionario (simulado):
 *    - comprimir: reemplazar palabras frecuentes por códigos (mapa fijo)
 *    - getNombre(): "Diccionario"
 *    - getRatioCompresion(): 0.6
 *
 *    CompresionHuffman (simulado):
 *    - comprimir: retorna "[Huffman]" + longitud reducida
 *    - getNombre(): "Huffman"
 *    - getRatioCompresion(): 0.5
 *
 * 3. Crear clase Compresor (Contexto):
 *    - CompresionStrategy estrategia
 *    - setEstrategia(CompresionStrategy s)
 *    - String comprimir(String datos)
 *    - getInfo(): nombre y ratio
 *
 * 4. En el main:
 *    - Comprimir "hola hola hola" con cada estrategia
 *
 * SALIDA ESPERADA:
 * === COMPRESIÓN ===
 * Original: "hola hola hola" (15 bytes)
 * RLE: "1h1o1l1a1 1h1o1l1a1 1h1o1l1a" - Ratio 0.7
 * Diccionario: "hola" repetido -> código #1 - Ratio 0.6
 */

public class Ejercicio124_CompresionStrategy {

    public static void main(String[] args) {
        // TODO: Implementar aquí

    }
}

// TODO: Crear interface CompresionStrategy e implementaciones

// TODO: Crear clase Compresor (Contexto)
