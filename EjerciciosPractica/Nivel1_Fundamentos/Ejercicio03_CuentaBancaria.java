package Nivel1_Fundamentos;

/**
 * ============================================
 * EJERCICIO 03: CUENTA BANCARIA
 * ============================================
 *
 * OBJETIVO: Practicar validaciones y control de estado.
 *
 * INSTRUCCIONES:
 * 1. Crear la clase CuentaBancaria con atributos PRIVADOS:
 *    - numeroCuenta (String)
 *    - titular (String)
 *    - saldo (double)
 *    - activa (boolean)
 *
 * 2. Implementar:
 *    - Constructor: cuenta inicia con saldo 0 y activa = true
 *    - Getters (NO setter para saldo, se modifica solo con depositar/retirar)
 *
 *    - depositar(double monto):
 *      * Solo si monto > 0 y cuenta activa
 *      * Retorna true si se depositó, false si no
 *
 *    - retirar(double monto):
 *      * Solo si monto > 0, cuenta activa y hay saldo suficiente
 *      * Retorna true si se retiró, false si no
 *
 *    - transferir(CuentaBancaria destino, double monto):
 *      * Retira de esta cuenta y deposita en destino
 *      * Retorna true si fue exitoso
 *
 *    - desactivarCuenta(): pone activa = false
 *    - activarCuenta(): pone activa = true
 *
 *    - toString(): muestra número, titular y saldo
 *
 * 3. En el main:
 *    - Crear cuenta de "Juan" con número "001"
 *    - Depositar $1000
 *    - Retirar $300
 *    - Crear cuenta de "María" con número "002"
 *    - Transferir $200 de Juan a María
 *    - Intentar retirar $1000 de Juan (debe fallar)
 *    - Desactivar cuenta de Juan e intentar depositar (debe fallar)
 *
 * SALIDA ESPERADA:
 * Cuenta 001 - Juan: $0.0
 * Depósito $1000: exitoso
 * Cuenta 001 - Juan: $1000.0
 * Retiro $300: exitoso
 * Cuenta 001 - Juan: $700.0
 * Transferencia $200 a María: exitoso
 * Cuenta 001 - Juan: $500.0
 * Cuenta 002 - María: $200.0
 * Retiro $1000: fallido (saldo insuficiente)
 * Cuenta desactivada
 * Depósito $100: fallido (cuenta inactiva)
 */

public class Ejercicio03_CuentaBancaria {

    public static void main(String[] args) {
        // TODO: Implementar aquí

    }
}

// TODO: Crear clase CuentaBancaria
