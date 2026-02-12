package Nivel1_Fundamentos;

/**
 * ============================================
 * EJERCICIO 189: CÁLCULO DE DESCUENTO
 * ============================================
 *
 * OBJETIVO: Clase que aplica descuentos por tipo y monto.
 *
 * INSTRUCCIONES:
 * 1. Crear la clase Descuento con atributos PRIVADOS:
 *    - montoOriginal (double)
 *    - tipoDescuento (String) "PORCENTAJE" o "FIJO"
 *    - valorDescuento (double) - % o monto según tipo
 *
 * 2. Implementar:
 *    - Constructor(montoOriginal, tipoDescuento, valorDescuento)
 *    - Validar: montoOriginal > 0, valorDescuento >= 0
 *    - getMontoDescontado(): valor en pesos del descuento
 *    - getMontoFinal(): montoOriginal - getMontoDescontado() (no menor a 0)
 *    - getPorcentajeAplicado(): si tipo FIJO, (valorDescuento/montoOriginal)*100
 *    - esDescuentoPorcentaje(): true si tipo PORCENTAJE
 *    - setValorDescuento(double v): actualizar (validar)
 *    - toString(): "Original: X, Descuento: Y, Final: Z"
 *
 * 3. En el main:
 *    - Descuento 10% sobre 5000 -> 4500
 *    - Descuento fijo 500 sobre 2000 -> 1500
 *
 * SALIDA ESPERADA:
 * Original: $5000 - 10% -> Final: $4500
 * Original: $2000 - $500 fijo -> Final: $1500
 */

public class Ejercicio189_Descuento {

    public static void main(String[] args) {
        // TODO: Implementar aquí

    }
}

// TODO: Crear clase Descuento
