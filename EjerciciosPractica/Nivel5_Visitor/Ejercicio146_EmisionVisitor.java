package Nivel5_Visitor;

import java.util.ArrayList;

/**
 * ============================================
 * EJERCICIO 146: VISITOR DE EMISIONES (TV/RADIO)
 * ============================================
 *
 * OBJETIVO: Visitor para programas por tipo y duración.
 *
 * INSTRUCCIONES:
 * 1. Crear interface EmisionVisitor con:
 *    - void visit(Noticiero n)
 *    - void visit(Serie s)
 *    - void visit(Deportes d)
 *    - void visit(Comercial c)
 *
 * 2. Crear clase abstracta Emision con:
 *    - nombre, duracionMinutos, horario
 *    - accept(EmisionVisitor v)
 *    - Método abstracto String getTipoEmision()
 *
 * 3. Crear subclases:
 *    - Noticiero: getTipoEmision() "Noticiero"
 *    - Serie: temporada, capitulo, getTipoEmision() "Serie"
 *    - Deportes: deporte, getTipoEmision() "Deportes"
 *    - Comercial: producto, getTipoEmision() "Comercial"
 *
 * 4. Crear VisitorDuracionTotal: suma duracionMinutos
 * 5. Crear VisitorConteoPorTipo
 * 6. Crear VisitorEmisionMasLarga
 * 7. Crear VisitorSoloProgramas (excluir Comercial)
 *
 * 8. En el main:
 *    - Lista con 1 noticiero, 2 series, 1 deportes, 3 comerciales
 *
 * SALIDA ESPERADA:
 * === PROGRAMACIÓN ===
 * Duración total: 180 min
 * Solo programas (sin comerciales): 150 min
 * Por tipo: Noticiero 1 | Serie 2 | Deportes 1 | Comercial 3
 * Más larga: Serie "Breaking Bad" (60 min)
 */

public class Ejercicio146_EmisionVisitor {

    public static void main(String[] args) {
        // TODO: Implementar aquí

    }
}

// TODO: Crear interface EmisionVisitor y clase abstracta Emision + subclases

// TODO: Crear visitors de duración, conteo, más larga, solo programas
