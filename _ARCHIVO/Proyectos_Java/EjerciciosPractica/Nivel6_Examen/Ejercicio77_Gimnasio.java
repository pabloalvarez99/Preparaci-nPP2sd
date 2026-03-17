package Nivel6_Examen;

/**
 * ============================================
 * EJERCICIO 77: SISTEMA GIMNASIO (TIPO EXAMEN)
 * ============================================
 *
 * Tiempo estimado: 75 minutos
 * Patrones: Factory + Strategy + Visitor
 *
 * CONTEXTO:
 * Gestión de socios, planes y actividades de un gimnasio.
 *
 * ========================================
 * PARTE 1: MODELO DE DATOS
 * ========================================
 *
 * 1.1 Clase abstracta Socio con:
 *     - id, nombre, fechaIngreso, activo
 *     - accept(SocioVisitor v)
 *     - Método abstracto double getMensualidad()
 *     - Método abstracto String getTipoPlan()
 *
 * 1.2 Subclases:
 *     SocioBasico: mensualidad fija 5000, tipo "Básico"
 *     SocioPremium: mensualidad 8000, tipo "Premium"
 *     SocioFamiliar: mensualidad 12000, tipo "Familiar"
 *     SocioAnual: pago anual con 15% descuento, tipo "Anual"
 *     SocioEstudiante: 50% descuento sobre base 5000, tipo "Estudiante"
 *
 * ========================================
 * PARTE 2: FACTORY
 * ========================================
 *
 * 2.1 SocioFactory:
 *     Formato línea: "tipo|nombre|fechaIngreso|activo|extra"
 *     tipo: BASICO, PREMIUM, FAMILIAR, ANUAL, ESTUDIANTE
 *     crearDesdeLinea(String), crearDesdeLineas(String[])
 *
 * ========================================
 * PARTE 3: STRATEGY (PAGO)
 * ========================================
 *
 * 3.1 Interface FormaPagoStrategy:
 *     - double calcularMonto(double mensualidad)
 *     - String getNombre()
 *
 * 3.2 Efectivo: 1.0
 *     Tarjeta: 1.0
 *     Transferencia: 0.98 (2% descuento)
 *     CuotaAutomática: 0.95 (5% descuento por débito automático)
 *
 * ========================================
 * PARTE 4: VISITOR
 * ========================================
 *
 * 4.1 SocioVisitor: visit(SocioBasico), visit(SocioPremium), etc.
 *
 * 4.2 VisitorIngresosMensuales: suma getMensualidad() de activos
 *
 * 4.3 VisitorConteoPorPlan: cuenta por getTipoPlan()
 *
 * 4.4 VisitorSociosAntiguedad: lista socios con más de N meses (usar fechaIngreso)
 *
 * 4.5 VisitorSocioMayorPago: el de mayor mensualidad
 *
 * ========================================
 * PARTE 5: SISTEMA
 * ========================================
 *
 * SistemaGimnasio:
 * - ArrayList<Socio> socios
 * - cargarDesdeLineas(String[])
 * - setFormaPago(FormaPagoStrategy s) para simular cobro
 * - ejecutarVisitor(SocioVisitor v)
 * - getIngresosProyectados(): usar VisitorIngresosMensuales
 *
 * App: cargar datos, ejecutar visitors, mostrar ingresos y conteos.
 *
 * SALIDA ESPERADA:
 * === GIMNASIO - REPORTE ===
 * Socios activos: 45
 * Ingresos mensuales proyectados: $285,000.00
 * Por plan: Básico 20 | Premium 12 | Familiar 5 | Anual 6 | Estudiante 2
 * Socio mayor pago: Juan Pérez - Familiar - $12,000
 * Socios con antigüedad > 12 meses: 28
 */

public class Ejercicio77_Gimnasio {

    public static void main(String[] args) {
        // TODO: Implementar sistema completo

    }
}

// TODO: Modelo Socio + subclases
// TODO: SocioFactory
// TODO: FormaPagoStrategy + implementaciones
// TODO: SocioVisitor + visitors concretos
// TODO: SistemaGimnasio y App
