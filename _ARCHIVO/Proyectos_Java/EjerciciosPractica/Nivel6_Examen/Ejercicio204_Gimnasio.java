package Nivel6_Examen;

/**
 * ============================================
 * EJERCICIO 204: GIMNASIO (TIPO EXAMEN)
 * ============================================
 *
 * Tiempo estimado: 75 minutos
 * Patrones: Factory + Strategy + Visitor
 *
 * CONTEXTO:
 * Socios, planes, pagos y asistencia.
 *
 * ========================================
 * PARTE 1: MODELO DE DATOS
 * ========================================
 *
 * 1.1 Clase abstracta Socio con:
 *     - id, nombre, plan, activo, mensualidad
 *     - accept(SocioVisitor v)
 *     - Método abstracto double getMensualidad()
 *     - Método abstracto String getTipoPlan()
 *
 * 1.2 Subclases: Basico, Premium, Familiar, Anual
 *
 * ========================================
 * PARTE 2: FACTORY
 * ========================================
 *
 * 2.1 SocioFactory: "tipo|id|nombre|plan|activo|mensualidad"
 *
 * ========================================
 * PARTE 3: STRATEGY (Descuento)
 * ========================================
 *
 * 3.1 Interface DescuentoGymStrategy: double aplicar(Socio s)
 *
 * ========================================
 * PARTE 4: VISITOR
 * ========================================
 *
 * 4.1 VisitorIngresosMensuales
 * 4.2 VisitorConteoPorPlan
 * 4.3 VisitorSociosActivos
 *
 * ========================================
 * PARTE 5: SISTEMA
 * ========================================
 *
 * SistemaGimnasio: cargar socios, setDescuento, ejecutarVisitor.
 *
 * SALIDA ESPERADA:
 * === GIMNASIO ===
 * Socios: 150
 * Ingresos mensuales: $4,500,000
 * Activos: 120
 * Por plan: Básico 80 | Premium 40 | Familiar 20 | Anual 10
 */

public class Ejercicio204_Gimnasio {

    public static void main(String[] args) {
        // TODO: Implementar sistema completo

    }
}

// TODO: Modelo Socio + subclases, Factory, DescuentoGymStrategy, Visitor, SistemaGimnasio
