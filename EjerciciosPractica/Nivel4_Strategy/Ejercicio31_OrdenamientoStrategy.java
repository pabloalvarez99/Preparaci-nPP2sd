package Nivel4_Strategy;

/**
 * ============================================
 * EJERCICIO 31: STRATEGY DE ORDENAMIENTO
 * ============================================
 *
 * OBJETIVO: Entender el patrón Strategy con algoritmos intercambiables.
 *
 * CONCEPTO CLAVE:
 * El patrón Strategy permite definir una familia de algoritmos,
 * encapsular cada uno y hacerlos intercambiables.
 *
 * ESTRUCTURA:
 * - Interface Strategy: define el contrato (método común)
 * - Clases Concretas: implementan diferentes algoritmos
 * - Contexto: usa el Strategy sin conocer la implementación
 *
 * INSTRUCCIONES:
 * 1. Crear interface OrdenamientoStrategy con:
 *    - void ordenar(int[] array)
 *    - String getNombre()
 *    - String getComplejidad() // "O(n²)", "O(n log n)", etc.
 *
 * 2. Crear implementaciones:
 *
 *    BurbujaStrategy:
 *    - Implementa bubble sort
 *    - getNombre(): "Burbuja"
 *    - getComplejidad(): "O(n²)"
 *
 *    SeleccionStrategy:
 *    - Implementa selection sort
 *    - getNombre(): "Selección"
 *    - getComplejidad(): "O(n²)"
 *
 *    InsercionStrategy:
 *    - Implementa insertion sort
 *    - getNombre(): "Inserción"
 *    - getComplejidad(): "O(n²)"
 *
 *    QuickSortStrategy:
 *    - Implementa quick sort
 *    - getNombre(): "QuickSort"
 *    - getComplejidad(): "O(n log n)"
 *
 * 3. Crear clase Ordenador (Contexto):
 *    - Atributo: OrdenamientoStrategy estrategia
 *    - setEstrategia(OrdenamientoStrategy e)
 *    - ordenar(int[] array): delega a estrategia.ordenar()
 *    - getInfoEstrategia(): retorna nombre y complejidad
 *
 * 4. En el main:
 *    - Crear array desordenado
 *    - Crear Ordenador
 *    - Probar con cada estrategia
 *    - Medir tiempo de cada una (opcional)
 *
 * SALIDA ESPERADA:
 * === PATRÓN STRATEGY: ORDENAMIENTO ===
 *
 * Array original: [64, 34, 25, 12, 22, 11, 90, 45]
 *
 * Usando estrategia: Burbuja (O(n²))
 * Ordenando...
 * Resultado: [11, 12, 22, 25, 34, 45, 64, 90]
 *
 * Cambiando estrategia...
 *
 * Usando estrategia: QuickSort (O(n log n))
 * Ordenando...
 * Resultado: [11, 12, 22, 25, 34, 45, 64, 90]
 *
 * === COMPARACIÓN DE RENDIMIENTO ===
 * Array de 10000 elementos:
 * - Burbuja: 250ms
 * - Selección: 180ms
 * - Inserción: 120ms
 * - QuickSort: 5ms
 */

public class Ejercicio31_OrdenamientoStrategy {

    public static void main(String[] args) {
        // TODO: Implementar aquí

    }
}

// TODO: Crear interface OrdenamientoStrategy

// TODO: Crear BurbujaStrategy, SeleccionStrategy, InsercionStrategy, QuickSortStrategy

// TODO: Crear clase Ordenador (Contexto)
