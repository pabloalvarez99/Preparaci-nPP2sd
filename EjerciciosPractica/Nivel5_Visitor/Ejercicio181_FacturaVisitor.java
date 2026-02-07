package Nivel5_Visitor;

import java.util.ArrayList;

/**
 * ============================================
 * EJERCICIO 181: VISITOR DE FACTURAS
 * ============================================
 *
 * OBJETIVO: Visitor para facturas por tipo y estado.
 *
 * INSTRUCCIONES:
 * 1. Crear interface FacturaVisitor con:
 *    - void visit(FacturaContado f)
 *    - void visit(FacturaCredito f)
 *    - void visit(FacturaExportacion f)
 *
 * 2. Crear clase abstracta Factura con:
 *    - numero, cliente, montoTotal, pagada (boolean)
 *    - accept(FacturaVisitor v)
 *    - Método abstracto double getMontoConImpuesto()
 *    - Método abstracto String getTipoFactura()
 *
 * 3. Crear subclases:
 *    - FacturaContado: getMontoConImpuesto() = montoTotal * 1.19
 *    - FacturaCredito: cuotas, getMontoConImpuesto() con interés según cuotas
 *    - FacturaExportacion: getMontoConImpuesto() = montoTotal (exenta)
 *
 * 4. Crear VisitorMontoTotalCobrado: suma de pagadas
 * 5. Crear VisitorMontoPendiente: suma de !pagada
 * 6. Crear VisitorConteoPorTipo
 * 7. Crear VisitorFacturaMayorMonto
 *
 * 8. En el main:
 *    - Lista con 2 contado, 1 crédito, 1 exportación
 *
 * SALIDA ESPERADA:
 * === FACTURAS ===
 * Total cobrado: $500,000
 * Pendiente: $320,000
 * Por tipo: Contado 2 | Crédito 1 | Exportación 1
 */

public class Ejercicio181_FacturaVisitor {

    public static void main(String[] args) {
        // TODO: Implementar aquí

    }
}

// TODO: Crear interface FacturaVisitor y clase abstracta Factura + subclases

// TODO: Crear visitors cobrado, pendiente, conteo, mayor monto
