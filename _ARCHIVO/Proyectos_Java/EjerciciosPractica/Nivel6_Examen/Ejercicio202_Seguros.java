package Nivel6_Examen;

/**
 * ============================================
 * EJERCICIO 202: COMPAÑÍA DE SEGUROS (TIPO EXAMEN)
 * ============================================
 *
 * Tiempo estimado: 75 minutos
 * Patrones: Factory + Strategy + Visitor
 *
 * CONTEXTO:
 * Pólizas, clientes, primas y coberturas.
 *
 * ========================================
 * PARTE 1: MODELO DE DATOS
 * ========================================
 *
 * 1.1 Clase abstracta Poliza con:
 *     - numero, cliente, primaAnual, vigente
 *     - accept(PolizaVisitor v)
 *     - Método abstracto double getCobertura()
 *     - Método abstracto String getTipoPoliza()
 *
 * 1.2 Subclases: Auto, Vida, Hogar, Salud
 *
 * ========================================
 * PARTE 2: FACTORY
 * ========================================
 *
 * 2.1 PolizaFactory: "tipo|numero|cliente|prima|extras"
 *
 * ========================================
 * PARTE 3: STRATEGY (Descuento por pago)
 * ========================================
 *
 * 3.1 Interface PagoPolizaStrategy: double getMontoFinal(double prima)
 *
 * ========================================
 * PARTE 4: VISITOR
 * ========================================
 *
 * 4.1 VisitorPrimaTotal
 * 4.2 VisitorCoberturaTotal
 * 4.3 VisitorConteoPorTipo
 *
 * ========================================
 * PARTE 5: SISTEMA
 * ========================================
 *
 * SistemaSeguros: cargar pólizas, setPago, ejecutarVisitor.
 *
 * SALIDA ESPERADA:
 * === SEGUROS ===
 * Pólizas: 40
 * Prima total: $12,500,000
 * Cobertura total: $850,000,000
 */

public class Ejercicio202_Seguros {

    public static void main(String[] args) {
        // TODO: Implementar sistema completo

    }
}

// TODO: Modelo Poliza + subclases, Factory, PagoPolizaStrategy, Visitor, SistemaSeguros
