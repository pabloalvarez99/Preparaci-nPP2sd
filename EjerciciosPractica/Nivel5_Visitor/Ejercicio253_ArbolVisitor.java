package Nivel5_Visitor;

import java.util.ArrayList;

/**
 * ============================================
 * EJERCICIO 253: VISITOR DE ÁRBOL BINARIO
 * ============================================
 *
 * OBJETIVO: Visitor para nodos de árbol binario (valor, izquierdo, derecho).
 *
 * INSTRUCCIONES:
 * 1. Crear interface ArbolVisitor con:
 *    - void visit(NodoArbol n)
 *
 * 2. Crear clase NodoArbol con:
 *    - valor (int), izquierdo (NodoArbol), derecho (NodoArbol)
 *    - accept(ArbolVisitor v): v.visit(this), luego recursivo a hijos
 *
 * 3. Crear VisitorSuma: suma todos los valores
 * 4. Crear VisitorAltura: altura del árbol (máximo camino a hoja)
 * 5. Crear VisitorHojas: cuenta nodos sin hijos
 * 6. Crear VisitorInOrden: imprime in-orden (izq, raíz, der)
 *
 * 7. En el main:
 *    - Árbol: raíz 5 (izq 3, der 7); izq de 3 = 1
 *
 * SALIDA ESPERADA:
 * Suma: 16
 * Altura: 2
 * Hojas: 2
 * InOrden: 1 3 5 7
 */

public class Ejercicio253_ArbolVisitor {

    public static void main(String[] args) {
        // TODO: Implementar aquí

    }
}

// TODO: Crear interface ArbolVisitor y NodoArbol

// TODO: Crear visitors Suma, Altura, Hojas, InOrden
