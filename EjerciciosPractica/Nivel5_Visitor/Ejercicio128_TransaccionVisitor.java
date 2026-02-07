package Nivel5_Visitor;

import java.util.ArrayList;

/**
 * ============================================
 * EJERCICIO 128: VISITOR DE TRANSACCIONES
 * ============================================
 *
 * OBJETIVO: Visitor para analizar transacciones bancarias por tipo.
 *
 * INSTRUCCIONES:
 * 1. Crear interface TransaccionVisitor con:
 *    - void visit(Deposito d)
 *    - void visit(Retiro r)
 *    - void visit(Transferencia t)
 *    - void visit(PagoServicio p)
 *
 * 2. Crear clase abstracta Transaccion con:
 *    - id, monto, fecha, cuentaOrigen
 *    - accept(TransaccionVisitor v)
 *    - Método abstracto double getMontoEfectivo() // positivo=entrada, negativo=salida
 *    - Método abstracto String getTipoTransaccion()
 *
 * 3. Crear subclases:
 *    - Deposito: getMontoEfectivo() = +monto
 *    - Retiro: getMontoEfectivo() = -monto
 *    - Transferencia: cuentaDestino, getMontoEfectivo() = -monto (para origen)
 *    - PagoServicio: servicio (luz/agua/etc), getMontoEfectivo() = -monto
 *
 * 4. Crear VisitorSaldoNeto: suma getMontoEfectivo()
 * 5. Crear VisitorConteoPorTipo
 * 6. Crear VisitorTransaccionMayor: la de mayor |monto|
 * 7. Crear VisitorTotalRetiros y VisitorTotalDepositos
 *
 * 8. En el main:
 *    - Lista con 3 depósitos, 2 retiros, 1 transferencia, 2 pagos
 *
 * SALIDA ESPERADA:
 * === TRANSACCIONES ===
 * Saldo neto: +$150,000
 * Total depósitos: $500,000 | Total retiros: $350,000
 * Por tipo: Depósito 3 | Retiro 2 | Transferencia 1 | Pago 2
 * Transacción mayor: Depósito $200,000
 */

public class Ejercicio128_TransaccionVisitor {

    public static void main(String[] args) {
        // TODO: Implementar aquí

    }
}

// TODO: Crear interface TransaccionVisitor y clase abstracta Transaccion + subclases

// TODO: Crear VisitorSaldoNeto, VisitorConteoPorTipo, VisitorTransaccionMayor, VisitorTotalRetiros/Depositos
