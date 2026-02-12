package Nivel1_Fundamentos;

/**
 * ============================================
 * EJERCICIO 207: TARJETA DE CRÉDITO
 * ============================================
 *
 * OBJETIVO: Modelar una tarjeta con número enmascarado y límite.
 *
 * INSTRUCCIONES:
 * 1. Crear la clase TarjetaCredito con atributos PRIVADOS:
 *    - numero (String, 16 dígitos)
 *    - titular (String)
 *    - limite (double)
 *    - saldoUsado (double), activa (boolean)
 *
 * 2. Implementar:
 *    - Constructor(numero, titular, limite): validar 16 dígitos
 *    - getNumeroEnmascarado(): "**** **** **** 1234" (últimos 4)
 *    - getTitular(), getLimite(), getSaldoDisponible(): limite - saldoUsado
 *    - cargar(double monto): si monto + saldoUsado <= limite y activa
 *    - pagar(double monto): reducir saldoUsado (no menor que 0)
 *    - activar() / desactivar()
 *    - toString(): titular, enmascarado, disponible
 *
 * 3. En el main:
 *    - Crear tarjeta límite 10000, cargar 3000, pagar 500
 *
 * SALIDA ESPERADA:
 * Titular: Juan Pérez | **** **** **** 4532 | Disponible: $6,500.00
 */

public class Ejercicio207_TarjetaCredito {

    public static void main(String[] args) {
        // TODO: Implementar aquí

    }
}

// TODO: Crear clase TarjetaCredito
