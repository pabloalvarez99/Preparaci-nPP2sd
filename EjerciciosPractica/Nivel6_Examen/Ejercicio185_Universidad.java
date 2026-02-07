package Nivel6_Examen;

/**
 * ============================================
 * EJERCICIO 185: UNIVERSIDAD (TIPO EXAMEN)
 * ============================================
 *
 * Tiempo estimado: 75 minutos
 * Patrones: Factory + Strategy + Visitor
 *
 * CONTEXTO:
 * Cursos, alumnos, matrículas y aranceles.
 *
 * ========================================
 * PARTE 1: MODELO DE DATOS
 * ========================================
 *
 * 1.1 Clase abstracta Curso con:
 *     - codigo, nombre, creditos, arancel
 *     - accept(CursoVisitor v)
 *     - Método abstracto double getArancelFinal()
 *     - Método abstracto String getTipoCurso()
 *
 * 1.2 Subclases: Pregrado, Postgrado, Diplomado
 *
 * ========================================
 * PARTE 2: FACTORY
 * ========================================
 *
 * 2.1 CursoFactory: "tipo|codigo|nombre|creditos|arancel"
 *
 * ========================================
 * PARTE 3: STRATEGY (Beca)
 * ========================================
 *
 * 3.1 Interface BecaStrategy: double aplicar(double arancel)
 *
 * ========================================
 * PARTE 4: VISITOR
 * ========================================
 *
 * 4.1 VisitorIngresosTotales
 * 4.2 VisitorConteoPorTipo
 * 4.3 VisitorCursoMayorArancel
 *
 * ========================================
 * PARTE 5: SISTEMA
 * ========================================
 *
 * SistemaUniversidad: cargar cursos, setBeca, ejecutarVisitor.
 *
 * SALIDA ESPERADA:
 * === UNIVERSIDAD ===
 * Cursos: 45
 * Ingresos: $125,000,000
 * Por tipo: Pregrado 30 | Postgrado 10 | Diplomado 5
 */

public class Ejercicio185_Universidad {

    public static void main(String[] args) {
        // TODO: Implementar sistema completo

    }
}

// TODO: Modelo Curso + subclases, Factory, BecaStrategy, Visitor, SistemaUniversidad
