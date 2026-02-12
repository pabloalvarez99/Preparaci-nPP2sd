package Nivel5_Visitor;

import java.util.ArrayList;

/**
 * ============================================
 * EJERCICIO 219: VISITOR DE RED (NODOS Y ENLACES)
 * ============================================
 *
 * OBJETIVO: Visitor para elementos de una red (nodo, enlace, servidor).
 *
 * INSTRUCCIONES:
 * 1. Crear interface RedVisitor con:
 *    - void visit(Nodo n)
 *    - void visit(Enlace e)
 *    - void visit(Servidor s)
 *
 * 2. Crear clase abstracta ElementoRed con:
 *    - id, nombre
 *    - accept(RedVisitor v)
 *    - Método abstracto String getTipo()
 *
 * 3. Crear subclases:
 *    - Nodo: direccionIP
 *    - Enlace: nodoOrigen, nodoDestino, anchoBanda
 *    - Servidor: capacidadGB, servicios (lista string)
 *
 * 4. Crear VisitorContarElementos
 * 5. Crear VisitorAnchoBandaTotal: suma anchoBanda de enlaces
 * 6. Crear VisitorListarServidores
 *
 * 7. En el main:
 *    - Red con 2 nodos, 1 enlace, 1 servidor
 *
 * SALIDA ESPERADA:
 * Elementos: 4
 * Ancho de banda total: 1000 Mbps
 * Servidores: 1
 */

public class Ejercicio219_RedVisitor {

    public static void main(String[] args) {
        // TODO: Implementar aquí

    }
}

// TODO: Crear interface RedVisitor y ElementoRed + subclases

// TODO: Crear visitors Contar, AnchoBanda, ListarServidores
