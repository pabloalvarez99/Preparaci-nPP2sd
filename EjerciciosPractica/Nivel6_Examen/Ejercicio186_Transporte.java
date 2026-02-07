package Nivel6_Examen;

/**
 * ============================================
 * EJERCICIO 186: EMPRESA DE TRANSPORTE (TIPO EXAMEN)
 * ============================================
 *
 * Tiempo estimado: 75 minutos
 * Patrones: Factory + Strategy + Visitor
 *
 * CONTEXTO:
 * Vehículos, rutas, fletes y costos.
 *
 * ========================================
 * PARTE 1: MODELO DE DATOS
 * ========================================
 *
 * 1.1 Clase abstracta Flete con:
 *     - id, origen, destino, pesoKg, distanciaKm
 *     - accept(FleteVisitor v)
 *     - Método abstracto double getCostoBase()
 *     - Método abstracto String getTipoFlete()
 *
 * 1.2 Subclases: CargaCompleta, CargaParcial, Urgente, Internacional
 *
 * ========================================
 * PARTE 2: FACTORY
 * ========================================
 *
 * 2.1 FleteFactory: "tipo|id|origen|destino|peso|distancia|extras"
 *
 * ========================================
 * PARTE 3: STRATEGY (Seguro)
 * ========================================
 *
 * 3.1 Interface SeguroStrategy: double getCostoAdicional(Flete f)
 *
 * ========================================
 * PARTE 4: VISITOR
 * ========================================
 *
 * 4.1 VisitorCostoTotal
 * 4.2 VisitorConteoPorTipo
 * 4.3 VisitorFleteMayorDistancia
 *
 * ========================================
 * PARTE 5: SISTEMA
 * ========================================
 *
 * SistemaTransporte: cargar fletes, setSeguro, ejecutarVisitor.
 *
 * SALIDA ESPERADA:
 * === TRANSPORTE ===
 * Fletes: 25
 * Costo total: $8,500,000
 * Por tipo: Carga completa 10 | Parcial 8 | Urgente 5 | Internacional 2
 */

public class Ejercicio186_Transporte {

    public static void main(String[] args) {
        // TODO: Implementar sistema completo

    }
}

// TODO: Modelo Flete + subclases, Factory, SeguroStrategy, Visitor, SistemaTransporte
