package Nivel6_Examen;

/**
 * ============================================
 * EJERCICIO 168: CONCESIONARIA (TIPO EXAMEN)
 * ============================================
 *
 * Tiempo estimado: 75 minutos
 * Patrones: Factory + Strategy + Visitor
 *
 * CONTEXTO:
 * Vehículos, ventas, financiamiento y comisiones.
 *
 * ========================================
 * PARTE 1: MODELO DE DATOS
 * ========================================
 *
 * 1.1 Clase abstracta Vehiculo con:
 *     - id, marca, modelo, precio, vendido (boolean)
 *     - accept(VehiculoVisitor v)
 *     - Método abstracto double getPrecioConImpuesto()
 *     - Método abstracto String getTipoVehiculo()
 *
 * 1.2 Subclases: Auto, SUV, Camioneta, Moto
 *
 * ========================================
 * PARTE 2: FACTORY
 * ========================================
 *
 * 2.1 VehiculoFactory: "tipo|id|marca|modelo|precio|extras"
 *
 * ========================================
 * PARTE 3: STRATEGY (FINANCIAMIENTO)
 * ========================================
 *
 * 3.1 Interface FinanciamientoStrategy: double getCuotaMensual(double monto, int cuotas)
 *
 * ========================================
 * PARTE 4: VISITOR
 * ========================================
 *
 * 4.1 VisitorValorStock (no vendidos)
 * 4.2 VisitorConteoPorTipo
 * 4.3 VisitorVehiculoMasCaro
 * 4.4 VisitorVendidos
 *
 * ========================================
 * PARTE 5: SISTEMA
 * ========================================
 *
 * SistemaConcesionaria: cargar vehículos, setFinanciamiento, ejecutarVisitor.
 *
 * SALIDA ESPERADA:
 * === CONCESIONARIA ===
 * Vehículos: 25
 * Valor stock: $450,000,000
 * Vendidos: 8
 * Más caro: SUV ($35,000,000)
 */

public class Ejercicio168_Concesionaria {

    public static void main(String[] args) {
        // TODO: Implementar sistema completo

    }
}

// TODO: Modelo Vehiculo + subclases, Factory, FinanciamientoStrategy, Visitor, SistemaConcesionaria
