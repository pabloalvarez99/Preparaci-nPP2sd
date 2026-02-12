package Nivel6_Examen;

/**
 * ============================================
 * EJERCICIO 203: RESTAURANTE (TIPO EXAMEN)
 * ============================================
 *
 * Tiempo estimado: 75 minutos
 * Patrones: Factory + Strategy + Visitor
 *
 * CONTEXTO:
 * Platos, pedidos, propinas y facturación.
 *
 * ========================================
 * PARTE 1: MODELO DE DATOS
 * ========================================
 *
 * 1.1 Clase abstracta Plato con:
 *     - id, nombre, precioBase, categoria
 *     - accept(PlatoVisitor v)
 *     - Método abstracto double getPrecioFinal()
 *     - Método abstracto String getTipoPlato()
 *
 * 1.2 Subclases: Entrada, Principal, Postre, Bebida
 *
 * ========================================
 * PARTE 2: FACTORY
 * ========================================
 *
 * 2.1 PlatoFactory: "tipo|id|nombre|precio|categoria"
 *
 * ========================================
 * PARTE 3: STRATEGY (Propina)
 * ========================================
 *
 * 3.1 Interface PropinaStrategy: double calcular(double totalCuenta)
 *
 * ========================================
 * PARTE 4: VISITOR
 * ========================================
 *
 * 4.1 VisitorIngresosTotales
 * 4.2 VisitorConteoPorCategoria
 * 4.3 VisitorPlatoMasCaro
 *
 * ========================================
 * PARTE 5: SISTEMA
 * ========================================
 *
 * SistemaRestaurante: cargar platos/pedidos, setPropina, ejecutarVisitor.
 *
 * SALIDA ESPERADA:
 * === RESTAURANTE ===
 * Platos vendidos: 120
 * Ingresos: $1,850,000
 * Por categoría: Entrada 30 | Principal 50 | Postre 25 | Bebida 15
 */

public class Ejercicio203_Restaurante {

    public static void main(String[] args) {
        // TODO: Implementar sistema completo

    }
}

// TODO: Modelo Plato + subclases, Factory, PropinaStrategy, Visitor, SistemaRestaurante
