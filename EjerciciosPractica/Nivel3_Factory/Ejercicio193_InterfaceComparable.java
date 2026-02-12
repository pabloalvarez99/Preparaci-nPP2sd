package Nivel3_Factory;

import java.util.ArrayList;

/**
 * ============================================
 * EJERCICIO 193: INTERFACE COMPARABLE (CUSTOM)
 * ============================================
 *
 * OBJETIVO: Interface para ordenar elementos por distintos criterios.
 *
 * INSTRUCCIONES:
 * 1. Crear interface Ordenable con:
 *    - int compararCon(Ordenable otro)
 *    - String getCriterioOrden()
 *
 * 2. Crear clase ProductoOrdenable que implementa Ordenable:
 *    - codigo, nombre, precio, stock
 *    - compararCon: por precio (o por nombre según getCriterioOrden)
 *    - Permitir criterio "precio" o "nombre" (atributo o constructor)
 *
 * 3. Crear clase Ordenador con método estático:
 *    void ordenar(ArrayList<Ordenable> lista)
 *    - Usar compararCon para ordenar (burbuja o selección)
 *
 * 4. Crear clase EstudianteOrdenable que implementa Ordenable:
 *    - nombre, promedio
 *    - compararCon: por promedio descendente
 *
 * 5. En el main:
 *    - Lista de productos, ordenar por precio
 *    - Lista de estudiantes, ordenar por promedio
 *
 * SALIDA ESPERADA:
 * Productos por precio: [A $100, B $250, C $500]
 * Estudiantes por promedio: [Ana 9.0, Juan 7.5, ...]
 */

public class Ejercicio193_InterfaceComparable {

    public static void main(String[] args) {
        // TODO: Implementar aquí

    }
}

// TODO: Crear interface Ordenable e implementaciones

// TODO: Crear clase Ordenador
