package Nivel5_Visitor;

import java.util.ArrayList;

/**
 * ============================================
 * EJERCICIO 200: VISITOR DE NODOS (ÁRBOL SIMPLE)
 * ============================================
 *
 * OBJETIVO: Visitor para nodos de un árbol (estructura simple).
 *
 * INSTRUCCIONES:
 * 1. Crear interface NodoVisitor con:
 *    - void visit(NodoHoja n)
 *    - void visit(NodoRama n)
 *
 * 2. Crear clase abstracta Nodo con:
 *    - nombre (String)
 *    - accept(NodoVisitor v)
 *    - Método abstracto int getCantidadHijos()
 *
 * 3. Crear subclases:
 *    - NodoHoja: getCantidadHijos() 0, puede tener valor
 *    - NodoRama: ArrayList<Nodo> hijos, getCantidadHijos() = hijos.size()
 *
 * 4. Crear VisitorContarNodos: total de nodos (hojas + ramas)
 * 5. Crear VisitorContarHojas: solo NodoHoja
 * 6. Crear VisitorProfundidadMaxima: profundidad del árbol
 * 7. Crear VisitorListarNombres: concatena nombres en recorrido
 *
 * 8. En el main:
 *    - Árbol: raíz (rama) con 2 hijos (1 hoja, 1 rama con 2 hojas)
 *
 * SALIDA ESPERADA:
 * === ÁRBOL ===
 * Total nodos: 5
 * Hojas: 3
 * Profundidad máxima: 2
 * Nombres: raíz, hijo1, rama2, a, b
 */

public class Ejercicio200_NodoVisitor {

    public static void main(String[] args) {
        // TODO: Implementar aquí

    }
}

// TODO: Crear interface NodoVisitor y clase abstracta Nodo + NodoHoja, NodoRama

// TODO: Crear VisitorContarNodos, VisitorContarHojas, VisitorProfundidadMaxima, VisitorListarNombres
