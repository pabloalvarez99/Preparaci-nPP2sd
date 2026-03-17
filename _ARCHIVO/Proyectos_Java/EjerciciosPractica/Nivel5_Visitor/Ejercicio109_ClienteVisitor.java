package Nivel5_Visitor;

import java.util.ArrayList;

/**
 * ============================================
 * EJERCICIO 109: VISITOR DE CLIENTES
 * ============================================
 *
 * OBJETIVO: Visitor para análisis de clientes por tipo.
 *
 * INSTRUCCIONES:
 * 1. Crear interface ClienteVisitor con:
 *    - void visit(ClienteIndividual c)
 *    - void visit(ClienteEmpresa c)
 *    - void visit(ClienteVIP c)
 *
 * 2. Crear clase abstracta Cliente con:
 *    - id, nombre, email, antiguedadAnios
 *    - accept(ClienteVisitor v)
 *    - Método abstracto double getDescuentoBase()
 *    - Método abstracto String getTipoCliente()
 *
 * 3. Crear subclases:
 *    - ClienteIndividual: getDescuentoBase() 0.05, getTipoCliente() "Individual"
 *    - ClienteEmpresa: cif, empleados, getDescuentoBase() 0.10, getTipoCliente() "Empresa"
 *    - ClienteVIP: nivel (oro/platino), getDescuentoBase() 0.15 o 0.20, getTipoCliente() "VIP"
 *
 * 4. Crear VisitorIngresosPotenciales:
 *    - Asignar "valor" por cliente: Individual 1000, Empresa 5000, VIP 3000
 *    - getTotal(): suma
 *
 * 5. Crear VisitorConteoPorTipo:
 *    - Cuenta Individual, Empresa, VIP
 *
 * 6. Crear VisitorClientesAntiguedad:
 *    - getClientesAntiguedadMayorA(int anios): ArrayList
 *
 * 7. Crear VisitorMayorDescuento:
 *    - El cliente con mayor getDescuentoBase()
 *
 * 8. En el main:
 *    - Lista con 3 individuales, 2 empresas, 1 VIP
 *    - Aplicar visitors
 *
 * SALIDA ESPERADA:
 * === CLIENTES ===
 * Ingresos potenciales: $16,000
 * Por tipo: Individual 3 | Empresa 2 | VIP 1
 * Con antigüedad > 2 años: 4
 * Mayor descuento: ClienteVIP María (20%)
 */

public class Ejercicio109_ClienteVisitor {

    public static void main(String[] args) {
        // TODO: Implementar aquí

    }
}

// TODO: Crear interface ClienteVisitor y clase abstracta Cliente + subclases

// TODO: Crear VisitorIngresosPotenciales, VisitorConteoPorTipo, VisitorClientesAntiguedad, VisitorMayorDescuento
