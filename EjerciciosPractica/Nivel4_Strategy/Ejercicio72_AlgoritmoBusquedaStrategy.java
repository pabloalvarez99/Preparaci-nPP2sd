package Nivel4_Strategy;

/**
 * ============================================
 * EJERCICIO 72: STRATEGY DE BÚSQUEDA
 * ============================================
 *
 * OBJETIVO: Strategy para distintos algoritmos de búsqueda en array.
 *
 * INSTRUCCIONES:
 * 1. Crear interface BusquedaStrategy con:
 *    - int buscar(int[] array, int valor)
 *    - String getNombre()
 *    - String getComplejidad()
 *    - Retorna índice si existe, -1 si no
 *
 * 2. Crear implementaciones:
 *
 *    BusquedaLinealStrategy:
 *    - Recorre de inicio a fin
 *    - getNombre(): "Lineal"
 *    - getComplejidad(): "O(n)"
 *
 *    BusquedaBinariaStrategy:
 *    - Requiere array ordenado (ordenar con Arrays.sort si hace falta)
 *    - getNombre(): "Binaria"
 *    - getComplejidad(): "O(log n)"
 *
 *    BusquedaDesdeFinalStrategy:
 *    - Recorre de fin a inicio (última ocurrencia)
 *    - getNombre(): "Desde final"
 *    - getComplejidad(): "O(n)"
 *
 * 3. Crear clase Buscador (Contexto):
 *    - BusquedaStrategy estrategia
 *    - setEstrategia(BusquedaStrategy e)
 *    - buscar(int[] array, int valor): delega
 *    - buscarYMostrar(int[] array, int valor): busca e imprime resultado
 *
 * 4. En el main:
 *    - Crear array de enteros (con repeticiones para probar "desde final")
 *    - Probar cada estrategia con el mismo valor
 *    - Mostrar nombre y complejidad de cada una
 *    - Opcional: array ordenado para binaria
 *
 * SALIDA ESPERADA:
 * === BÚSQUEDA ===
 * Array: [3, 7, 2, 9, 7, 4, 7]
 * Buscando 7...
 *
 * Estrategia: Lineal (O(n))
 * Encontrado en índice: 1
 *
 * Estrategia: Desde final (O(n))
 * Encontrado en índice: 5
 *
 * Array ordenado: [2, 3, 4, 7, 7, 7, 9]
 * Estrategia: Binaria (O(log n))
 * Encontrado en índice: 3
 */

public class Ejercicio72_AlgoritmoBusquedaStrategy {

    public static void main(String[] args) {
        // TODO: Implementar aquí

    }
}

// TODO: Crear interface BusquedaStrategy e implementaciones

// TODO: Crear clase Buscador (Contexto)
