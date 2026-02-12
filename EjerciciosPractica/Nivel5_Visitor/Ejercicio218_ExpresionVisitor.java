package Nivel5_Visitor;

import java.util.ArrayList;

/**
 * ============================================
 * EJERCICIO 218: VISITOR DE EXPRESIONES (ÁRBOL)
 * ============================================
 *
 * OBJETIVO: Visitor para árbol de expresiones (número, suma, resta, multiplicación).
 *
 * INSTRUCCIONES:
 * 1. Crear interface ExpresionVisitor con:
 *    - void visit(Numero n)
 *    - void visit(Suma s)
 *    - void visit(Resta r)
 *    - void visit(Multiplicacion m)
 *
 * 2. Crear clase abstracta Expresion con:
 *    - accept(ExpresionVisitor v)
 *    - Método abstracto double evaluar()
 *
 * 3. Crear subclases:
 *    - Numero: valor (double)
 *    - Suma: izquierda, derecha (Expresion)
 *    - Resta: izquierda, derecha
 *    - Multiplicacion: izquierda, derecha
 *
 * 4. Crear VisitorEvaluar: usa evaluar() y puede imprimir resultado
 * 5. Crear VisitorImprimir: notación infija "( 3 + 5 ) * 2"
 *
 * 6. En el main:
 *    - (3 + 5) * 2 = 16
 *
 * SALIDA ESPERADA:
 * Expresión: ( 3.0 + 5.0 ) * 2.0
 * Resultado: 16.0
 */

public class Ejercicio218_ExpresionVisitor {

    public static void main(String[] args) {
        // TODO: Implementar aquí

    }
}

// TODO: Crear interface ExpresionVisitor y Expresion + subclases

// TODO: Crear VisitorEvaluar y VisitorImprimir
