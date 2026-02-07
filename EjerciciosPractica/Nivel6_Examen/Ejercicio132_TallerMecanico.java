package Nivel6_Examen;

/**
 * ============================================
 * EJERCICIO 132: TALLER MECÁNICO (TIPO EXAMEN)
 * ============================================
 *
 * Tiempo estimado: 75 minutos
 * Patrones: Factory + Strategy + Visitor
 *
 * CONTEXTO:
 * Vehículos, reparaciones, repuestos y facturación.
 *
 * ========================================
 * PARTE 1: MODELO DE DATOS
 * ========================================
 *
 * 1.1 Clase abstracta Servicio con:
 *     - id, descripcion, vehiculo (patente), costoBase
 *     - accept(ServicioVisitor v)
 *     - Método abstracto double getCostoTotal()
 *     - Método abstracto String getTipoServicio()
 *
 * 1.2 Subclases:
 *     ReparacionMecanica: horas, tarifaHora, getCostoTotal() = horas * tarifa + repuestos
 *     CambioAceite: getCostoTotal() fijo
 *     Frenos: tipo (pastillas/discos), getCostoTotal() según tipo
 *     Diagnostico: getCostoTotal() tarifa fija
 *
 * ========================================
 * PARTE 2: FACTORY
 * ========================================
 *
 * 2.1 ServicioFactory:
 *     Formato: "tipo|id|descripcion|patente|costoBase|extras"
 *
 * ========================================
 * PARTE 3: STRATEGY (DESCUENTO)
 * ========================================
 *
 * 3.1 Interface DescuentoTallerStrategy:
 *     - double aplicar(Servicio s)
 *     - String getNombre()
 *
 * 3.2 SinDescuento, DescuentoFrecuente (10%), DescuentoPagoContado (5%)
 *
 * ========================================
 * PARTE 4: VISITOR
 * ========================================
 *
 * 4.1 VisitorIngresosTotal: suma getCostoTotal()
 * 4.2 VisitorConteoPorTipo
 * 4.3 VisitorServicioMasCaro
 * 4.4 VisitorPorVehiculo: agrupa por patente
 *
 * ========================================
 * PARTE 5: SISTEMA
 * ========================================
 *
 * SistemaTaller: cargar servicios, setDescuento, ejecutarVisitor.
 * App: ingresos totales, por tipo, servicio más caro.
 *
 * SALIDA ESPERADA:
 * === TALLER MECÁNICO ===
 * Servicios: 25
 * Ingresos totales: $3,200,000
 * Por tipo: Mecánica 10 | Aceite 5 | Frenos 6 | Diagnóstico 4
 * Servicio más caro: Reparación motor - $450,000
 */

public class Ejercicio132_TallerMecanico {

    public static void main(String[] args) {
        // TODO: Implementar sistema completo

    }
}

// TODO: Modelo Servicio + subclases
// TODO: ServicioFactory
// TODO: DescuentoTallerStrategy + implementaciones
// TODO: ServicioVisitor + visitors
// TODO: SistemaTaller y App
