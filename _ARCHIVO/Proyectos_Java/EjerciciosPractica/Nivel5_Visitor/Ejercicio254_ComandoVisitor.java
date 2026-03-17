package Nivel5_Visitor;

import java.util.ArrayList;

/**
 * ============================================
 * EJERCICIO 254: VISITOR DE COMANDOS (AST)
 * ============================================
 *
 * OBJETIVO: Visitor para nodos de un AST simple (asignación, impresión, secuencia).
 *
 * INSTRUCCIONES:
 * 1. Crear interface ComandoVisitor con:
 *    - void visit(Asignacion a)
 *    - void visit(Impresion i)
 *    - void visit(Secuencia s)
 *
 * 2. Crear clase abstracta Comando con:
 *    - accept(ComandoVisitor v)
 *    - Método abstracto String getTipo()
 *
 * 3. Crear subclases:
 *    - Asignacion: variable (String), valor (int)
 *    - Impresion: variable (String)
 *    - Secuencia: ArrayList<Comando> comandos
 *
 * 4. Crear VisitorEjecutar: simula ejecución (mapa var->valor, imprimir)
 * 5. Crear VisitorListarVariables: todas las variables usadas
 *
 * 6. En el main:
 *    - Secuencia: x=5, y=10, imprimir x, imprimir y
 *
 * SALIDA ESPERADA:
 * Ejecutar: x=5, y=10, imprimir x -> 5, imprimir y -> 10
 */

public class Ejercicio254_ComandoVisitor {

    public static void main(String[] args) {
        // TODO: Implementar aquí

    }
}

// TODO: Crear interface ComandoVisitor y Comando + subclases

// TODO: Crear VisitorEjecutar y VisitorListarVariables
