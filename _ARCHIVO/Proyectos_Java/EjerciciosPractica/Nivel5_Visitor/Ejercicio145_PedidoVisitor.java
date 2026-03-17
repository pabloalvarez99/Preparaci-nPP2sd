package Nivel5_Visitor;

import java.util.ArrayList;

/**
 * ============================================
 * EJERCICIO 145: VISITOR DE PEDIDOS
 * ============================================
 *
 * OBJETIVO: Visitor para pedidos por estado y tipo.
 *
 * INSTRUCCIONES:
 * 1. Crear interface PedidoVisitor con:
 *    - void visit(PedidoExpress p)
 *    - void visit(PedidoEstandar p)
 *    - void visit(PedidoMayorista p)
 *
 * 2. Crear clase abstracta Pedido con:
 *    - id, cliente, montoTotal, estado ("Pendiente","Enviado","Entregado")
 *    - accept(PedidoVisitor v)
 *    - Método abstracto double getCostoEnvio()
 *    - Método abstracto String getTipoPedido()
 *
 * 3. Crear subclases:
 *    - PedidoExpress: getCostoEnvio() 5000
 *    - PedidoEstandar: getCostoEnvio() 2000
 *    - PedidoMayorista: getCostoEnvio() 0 (gratis)
 *
 * 4. Crear VisitorMontoTotal: suma montoTotal
 * 5. Crear VisitorCostoEnviosTotal: suma getCostoEnvio()
 * 6. Crear VisitorConteoPorEstado
 * 7. Crear VisitorPedidoMayorMonto
 *
 * 8. En el main:
 *    - Lista con 2 express, 3 estándar, 1 mayorista
 *
 * SALIDA ESPERADA:
 * === PEDIDOS ===
 * Monto total: $185,000
 * Costo envíos: $16,000
 * Por estado: Pendiente 2 | Enviado 2 | Entregado 2
 * Mayor pedido: Mayorista #101 - $80,000
 */

public class Ejercicio145_PedidoVisitor {

    public static void main(String[] args) {
        // TODO: Implementar aquí

    }
}

// TODO: Crear interface PedidoVisitor y clase abstracta Pedido + subclases

// TODO: Crear VisitorMontoTotal, VisitorCostoEnviosTotal, VisitorConteoPorEstado, VisitorPedidoMayorMonto
