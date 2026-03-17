package Nivel3_Factory;

import java.util.ArrayList;

/**
 * ============================================
 * EJERCICIO 231: FACTORY DE TRANSACCIONES
 * ============================================
 *
 * OBJETIVO: Crear transacciones bancarias desde string "tipo|monto|cuenta|extra".
 *
 * INSTRUCCIONES:
 * 1. Crear clase abstracta Transaccion con:
 *    - id (auto), monto, cuentaOrigen, fecha (String)
 *    - Método abstracto String getTipo()
 *    - Método abstracto double getMontoEfectivo() (positivo ingreso, negativo egreso)
 *
 * 2. Crear subclases:
 *    - Deposito: monto positivo
 *    - Retiro: monto negativo
 *    - Transferencia: cuentaDestino, monto negativo para origen
 *
 * 3. Crear TransaccionFactory:
 *    - fromString(String linea): "DEPOSITO|1000|CUENTA1|2024-01-15"
 *    - "RETIRO|500|CUENTA1|2024-01-15"
 *    - "TRANSFERENCIA|200|CUENTA1|CUENTA2|2024-01-15"
 *
 * 4. Crear Historial con ArrayList<Transaccion>:
 *    - agregar(Transaccion t), cargarDesdeLineas(ArrayList<String>)
 *    - getBalance(): suma getMontoEfectivo de todas
 *    - getPorTipo(String tipo)
 *
 * 5. En el main:
 *    - Depósito 1000, retiro 300, transferencia 200; balance
 *
 * SALIDA ESPERADA:
 * Balance: 500.0 (1000 - 300 - 200)
 */

public class Ejercicio231_TransaccionFactory {

    public static void main(String[] args) {
        // TODO: Implementar aquí

    }
}

// TODO: Crear Transaccion + subclases, TransaccionFactory, Historial
