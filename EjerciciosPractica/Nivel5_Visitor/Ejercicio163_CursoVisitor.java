package Nivel5_Visitor;

import java.util.ArrayList;

/**
 * ============================================
 * EJERCICIO 163: VISITOR DE CURSOS (ACADÉMICO)
 * ============================================
 *
 * OBJETIVO: Visitor para cursos por modalidad y duración.
 *
 * INSTRUCCIONES:
 * 1. Crear interface CursoVisitor con:
 *    - void visit(CursoPresencial c)
 *    - void visit(CursoOnline c)
 *    - void visit(CursoHibrido c)
 *
 * 2. Crear clase abstracta Curso con:
 *    - id, nombre, duracionHoras, precio
 *    - accept(CursoVisitor v)
 *    - Método abstracto String getModalidad()
 *
 * 3. Crear subclases (Presencial, Online, Híbrido).
 *
 * 4. Crear VisitorDuracionTotal: suma duracionHoras
 * 5. Crear VisitorIngresosPotenciales: suma precio (o * cupos si se agrega)
 * 6. Crear VisitorConteoPorModalidad
 * 7. Crear VisitorCursoMasLargo
 *
 * 8. En el main:
 *    - Lista con 2 presenciales, 3 online, 1 híbrido
 *
 * SALIDA ESPERADA:
 * === CURSOS ===
 * Duración total: 240 h
 * Ingresos potenciales: $1,500,000
 * Por modalidad: Presencial 2 | Online 3 | Híbrido 1
 */

public class Ejercicio163_CursoVisitor {

    public static void main(String[] args) {
        // TODO: Implementar aquí

    }
}

// TODO: Crear interface CursoVisitor y clase abstracta Curso + subclases

// TODO: Crear VisitorDuracionTotal, VisitorIngresosPotenciales, VisitorConteoPorModalidad, VisitorCursoMasLargo
