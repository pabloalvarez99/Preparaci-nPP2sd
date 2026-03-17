package Nivel4_Strategy;

import java.util.ArrayList;

/**
 * ============================================
 * EJERCICIO 233: STRATEGY DE ORDENAMIENTO
 * ============================================
 *
 * OBJETIVO: Ordenar listas con distintas estrategias (burbuja, selección, inserción).
 *
 * INSTRUCCIONES:
 * 1. Crear interface SortStrategy con:
 *    - void ordenar(ArrayList<Integer> lista)
 *    - String getNombre()
 *    - Orden ascendente
 *
 * 2. Crear implementaciones (algoritmos simples):
 *    - BurbujaStrategy: intercambios adyacentes
 *    - SeleccionStrategy: buscar mínimo y colocar
 *    - InsercionStrategy: insertar en posición ordenada
 *
 * 3. Crear clase Ordenador (Contexto):
 *    - SortStrategy estrategia
 *    - setEstrategia(SortStrategy s)
 *    - ordenar(ArrayList<Integer> lista): modifica la lista
 *
 * 4. En el main:
 *    - Lista 3,1,4,1,5 con cada estrategia (mismo resultado)
 *
 * SALIDA ESPERADA:
 * Original: [3, 1, 4, 1, 5]
 * Burbuja: [1, 1, 3, 4, 5]
 */

public class Ejercicio233_SortStrategy {

    public static void main(String[] args) {
        // TODO: Implementar aquí

    }
}

// TODO: Crear interface SortStrategy e implementaciones

// TODO: Crear clase Ordenador (Contexto)
