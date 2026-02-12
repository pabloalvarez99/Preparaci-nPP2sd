package Nivel2_Polimorfismo;

import java.util.ArrayList;

/**
 * ============================================
 * EJERCICIO 192: PAGOS (POLIMORFISMO)
 * ============================================
 *
 * OBJETIVO: Diferentes métodos de pago con estado y comisión.
 *
 * INSTRUCCIONES:
 * 1. Crear clase abstracta Pago con:
 *    - id, monto, estado ("Pendiente","Procesado","Fallido","Reembolsado")
 *    - Método abstracto double getComision()
 *    - Método abstracto String getMetodoPago()
 *    - procesar(): cambia estado a Procesado (simular)
 *    - reembolsar(): cambia estado a Reembolsado
 *
 * 2. Crear subclases:
 *    - PagoEfectivo: getComision() 0
 *    - PagoTarjeta: getComision() 2.5% del monto
 *    - PagoTransferencia: getComision() 0 (o fijo)
 *    - PagoWallet: getComision() 1%
 *    - PagoCripto: getComision() 3%
 *
 * 3. Crear clase Caja con:
 *    - ArrayList<Pago> pagos
 *    - registrar(Pago p)
 *    - getTotalProcesado(): suma montos con estado Procesado
 *    - getTotalComisiones(): suma getComision() de procesados
 *    - getPorMetodo(String metodo): ArrayList
 *    - getFallidos(): estado Fallido
 *
 * 4. En el main:
 *    - Caja con 2 efectivo, 1 tarjeta, 1 wallet
 *
 * SALIDA ESPERADA:
 * === CAJA ===
 * Total procesado: $85,000
 * Total comisiones: $1,250
 * Por método: Efectivo 2 | Tarjeta 1 | Wallet 1
 */

public class Ejercicio192_Pago {

    public static void main(String[] args) {
        // TODO: Implementar aquí

    }
}

// TODO: Crear clase abstracta Pago y subclases

// TODO: Crear clase Caja
