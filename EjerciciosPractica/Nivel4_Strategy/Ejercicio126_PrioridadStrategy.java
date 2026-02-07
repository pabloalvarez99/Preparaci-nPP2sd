package Nivel4_Strategy;

import java.util.ArrayList;

/**
 * ============================================
 * EJERCICIO 126: STRATEGY DE PRIORIDAD (COLA)
 * ============================================
 *
 * OBJETIVO: Strategy para ordenar/servir elementos por prioridad.
 *
 * INSTRUCCIONES:
 * 1. Crear interface PrioridadStrategy con:
 *    - int comparar(Elemento a, Elemento b) // -1, 0, 1
 *    - String getNombre()
 *
 * 2. Crear clase Elemento con: id, prioridad (1-5), timestamp (long o int).
 *
 * 3. Crear implementaciones:
 *
 *    PrioridadMayorPrimero:
 *    - comparar: mayor prioridad (5) antes que menor (1)
 *
 *    PrioridadMenorPrimero:
 *    - comparar: prioridad 1 antes que 5
 *
 *    PrioridadFIFO:
 *    - comparar: por timestamp (más antiguo primero)
 *
 *    PrioridadCombinada:
 *    - comparar: primero por prioridad (mayor primero), luego por timestamp
 *
 * 4. Crear clase ColaPrioridad (Contexto):
 *    - ArrayList<Elemento> elementos
 *    - PrioridadStrategy estrategia
 *    - setEstrategia(PrioridadStrategy s)
 *    - agregar(Elemento e)
 *    - atenderSiguiente(): retorna y remueve el "siguiente" según estrategia
 *    - ordenar(): ordena la lista según estrategia
 *
 * 5. En el main:
 *    - Agregar 4 elementos con distintas prioridades
 *    - Probar con MayorPrimero y FIFO
 *
 * SALIDA ESPERADA:
 * === MAYOR PRIORIDAD PRIMERO ===
 * Atendiendo: E3 (prioridad 5)
 * Atendiendo: E1 (prioridad 3)
 *
 * === FIFO ===
 * Atendiendo: E1 (primero en llegar)
 */

public class Ejercicio126_PrioridadStrategy {

    public static void main(String[] args) {
        // TODO: Implementar aquí

    }
}

// TODO: Crear interface PrioridadStrategy y clase Elemento

// TODO: Crear implementaciones de PrioridadStrategy

// TODO: Crear clase ColaPrioridad (Contexto)
