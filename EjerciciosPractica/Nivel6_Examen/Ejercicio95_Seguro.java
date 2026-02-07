package Nivel6_Examen;

/**
 * ============================================
 * EJERCICIO 95: SISTEMA DE SEGUROS (TIPO EXAMEN)
 * ============================================
 *
 * Tiempo estimado: 75 minutos
 * Patrones: Factory + Strategy + Visitor
 *
 * CONTEXTO:
 * Compañía de seguros: pólizas, clientes y cobros.
 *
 * ========================================
 * PARTE 1: MODELO DE DATOS
 * ========================================
 *
 * 1.1 Clase abstracta Poliza con:
 *     - numero, cliente, vigenciaDesde, vigenciaHasta, primaAnual
 *     - accept(PolizaVisitor v)
 *     - Método abstracto double getCoberturaMaxima()
 *     - Método abstracto String getTipoPoliza()
 *
 * 1.2 Subclases:
 *     Auto: patente, valorVehiculo, getCoberturaMaxima() = valorVehiculo
 *     Vida: beneficiario, montoAsegurado
 *     Hogar: direccion, valorContenido
 *     Salud: plan (basico/premium), dependientes
 *
 * ========================================
 * PARTE 2: FACTORY
 * ========================================
 *
 * 2.1 PolizaFactory:
 *     Formato: "tipo|numero|cliente|prima|extras..."
 *     tipo: AUTO, VIDA, HOGAR, SALUD
 *
 * ========================================
 * PARTE 3: STRATEGY (PAGO)
 * ========================================
 *
 * 3.1 Interface FormaPagoPolizaStrategy:
 *     - double calcularMonto(double primaAnual)
 *     - String getDescripcion()
 *
 * 3.2 Anual: 1.0, Semestral: 0.52, Trimestral: 0.27, Mensual: 0.09
 *
 * ========================================
 * PARTE 4: VISITOR
 * ========================================
 *
 * 4.1 VisitorPrimaTotal: suma primaAnual de vigentes
 * 4.2 VisitorCoberturaTotal: suma getCoberturaMaxima()
 * 4.3 VisitorConteoPorTipo: Auto, Vida, Hogar, Salud
 * 4.4 VisitorPolizaMayorCobertura: la de mayor getCoberturaMaxima()
 *
 * ========================================
 * PARTE 5: SISTEMA
 * ========================================
 *
 * SistemaSeguros: cargar pólizas, setFormaPago, ejecutarVisitor.
 * App: reporte con primas, coberturas y conteos.
 *
 * SALIDA ESPERADA:
 * === SEGUROS - REPORTE ===
 * Pólizas: 8
 * Prima total anual: $2,450,000
 * Cobertura total: $180,000,000
 * Por tipo: Auto 3 | Vida 2 | Hogar 2 | Salud 1
 * Póliza mayor cobertura: Vida - $50,000,000
 */

public class Ejercicio95_Seguro {

    public static void main(String[] args) {
        // TODO: Implementar sistema completo

    }
}

// TODO: Modelo Poliza + subclases
// TODO: PolizaFactory
// TODO: FormaPagoPolizaStrategy + implementaciones
// TODO: PolizaVisitor + visitors
// TODO: SistemaSeguros y App
