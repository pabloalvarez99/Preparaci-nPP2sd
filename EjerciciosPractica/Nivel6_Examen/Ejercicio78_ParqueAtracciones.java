package Nivel6_Examen;

/**
 * ============================================
 * EJERCICIO 78: PARQUE DE ATRACCIONES (TIPO EXAMEN)
 * ============================================
 *
 * Tiempo estimado: 75 minutos
 * Patrones: Factory + Strategy + Visitor
 *
 * CONTEXTO:
 * Gestión de atracciones, visitantes y ventas del parque.
 *
 * ========================================
 * PARTE 1: MODELO DE DATOS
 * ========================================
 *
 * 1.1 Clase abstracta Atraccion con:
 *     - id, nombre, capacidadPorHora, costoMantenimientoDiario
 *     - accept(AtraccionVisitor v)
 *     - Método abstracto double getPrecioEntrada()
 *     - Método abstracto String getCategoria()
 *
 * 1.2 Subclases:
 *     MontaniaRusa: alturaMinima, getPrecioEntrada() 150, categoria "Extrema"
 *     Carrusel: getPrecioEntrada() 50, categoria "Familia"
 *     CasaTerror: nivelMiedo 1-5, getPrecioEntrada() 80, categoria "Terror"
 *     ShowAcuatico: getPrecioEntrada() 120, categoria "Espectáculo"
 *     JuegosMecanicos: tipo (infantil/adulto), getPrecioEntrada() 60, categoria "Mecánico"
 *
 * ========================================
 * PARTE 2: FACTORY
 * ========================================
 *
 * 2.1 AtraccionFactory:
 *     Formato: "tipo|nombre|capacidadPorHora|costoMantenimiento|extras"
 *     tipo: MONTANIA, CARRUSEL, TERROR, ACUATICO, MECANICO
 *     crearDesdeLinea(String), crearDesdeLineas(String[])
 *
 * ========================================
 * PARTE 3: STRATEGY (PROMOCIÓN)
 * ========================================
 *
 * 3.1 Interface PromocionStrategy:
 *     - double aplicarPrecio(double precioOriginal, int cantidadVisitantes)
 *     - String getNombre()
 *
 * 3.2 SinPromocion: precioOriginal * cantidadVisitantes
 *     PromocionGrupo: 10% descuento si cantidad >= 5
 *     PromocionNinos: 50% en atracciones categoría "Familia" (recibir categoria)
 *     PromocionDiaCompleto: 30% descuento si se pasa flag "diaCompleto"
 *
 * ========================================
 * PARTE 4: VISITOR
 * ========================================
 *
 * 4.1 AtraccionVisitor: visit(MontaniaRusa), visit(Carrusel), etc.
 *
 * 4.2 VisitorCostoMantenimientoTotal: suma costoMantenimientoDiario
 *
 * 4.3 VisitorIngresosPotenciales: suma capacidadPorHora * getPrecioEntrada() * 8 (horas)
 *
 * 4.4 VisitorAtraccionMasCara: la de mayor getPrecioEntrada()
 *
 * 4.5 VisitorConteoPorCategoria: cuenta por getCategoria()
 *
 * ========================================
 * PARTE 5: SISTEMA
 * ========================================
 *
 * SistemaParque:
 * - ArrayList<Atraccion> atracciones
 * - cargarDesdeLineas(String[])
 * - setPromocion(PromocionStrategy s)
 * - ejecutarVisitor(AtraccionVisitor v)
 * - getResumen(): mantenimiento total, ingresos potenciales, atracción más cara
 *
 * App: cargar atracciones de ejemplo, ejecutar visitors, mostrar resumen.
 *
 * SALIDA ESPERADA:
 * === PARQUE - REPORTE ===
 * Atracciones: 8
 * Costo mantenimiento diario total: $45,000
 * Ingresos potenciales (8h): $125,600
 * Atracción más cara: Montaña rusa "Dragón" - $150.0
 * Por categoría: Extrema 2 | Familia 2 | Terror 1 | Espectáculo 1 | Mecánico 2
 */

public class Ejercicio78_ParqueAtracciones {

    public static void main(String[] args) {
        // TODO: Implementar sistema completo

    }
}

// TODO: Modelo Atraccion + subclases
// TODO: AtraccionFactory
// TODO: PromocionStrategy + implementaciones
// TODO: AtraccionVisitor + visitors concretos
// TODO: SistemaParque y App
