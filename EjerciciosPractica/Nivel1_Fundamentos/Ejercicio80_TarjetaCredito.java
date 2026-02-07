package Nivel1_Fundamentos;

/**
 * ============================================
 * EJERCICIO 80: TARJETA DE CRÉDITO
 * ============================================
 *
 * OBJETIVO: Modelar estado y reglas de negocio (límites, compras).
 *
 * INSTRUCCIONES:
 * 1. Crear la clase TarjetaCredito con atributos PRIVADOS:
 *    - numero (String, 16 dígitos enmascarado: ****1234)
 *    - titular (String)
 *    - limiteCredito (double)
 *    - saldoActual (double) - lo que se debe
 *    - activa (boolean)
 *
 * 2. Implementar:
 *    - Constructor(numero, titular, limiteCredito): saldoActual=0, activa=true
 *    - Validar: número 16 dígitos, límite > 0
 *    - getSaldoDisponible(): limiteCredito - saldoActual
 *    - comprar(double monto): si monto <= saldoDisponible y activa, suma a saldoActual, retorna true
 *    - pagar(double monto): resta de saldoActual (no bajar de 0), retorna true
 *    - bloquear() / desbloquear(): cambia activa
 *    - getNumeroEnmascarado(): "************1234" (últimos 4 dígitos)
 *    - puedeComprar(double monto): true si hay disponible y activa
 *    - toString(): titular, número enmascarado, saldo actual, límite
 *
 * 3. En el main:
 *    - Crear tarjeta con límite 5000
 *    - Realizar compras: 500, 1200, 800
 *    - Mostrar saldo actual y disponible
 *    - Pagar 1000
 *    - Intentar compra que exceda disponible
 *
 * SALIDA ESPERADA:
 * Tarjeta: Juan Pérez - ****1234
 * Límite: $5000.00 | Saldo actual: $2500.00 | Disponible: $2500.00
 * Compra de $3000: Rechazada (saldo insuficiente)
 * Después de pagar $1000: Saldo $1500.00, Disponible $3500.00
 */

public class Ejercicio80_TarjetaCredito {

    public static void main(String[] args) {
        // TODO: Implementar aquí

    }
}

// TODO: Crear clase TarjetaCredito
