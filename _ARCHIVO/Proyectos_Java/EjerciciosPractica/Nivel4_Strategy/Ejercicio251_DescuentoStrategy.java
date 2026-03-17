package Nivel4_Strategy;

/**
 * ============================================
 * EJERCICIO 251: STRATEGY DE DESCUENTO
 * ============================================
 *
 * OBJETIVO: Aplicar distintos descuentos a un monto base.
 *
 * INSTRUCCIONES:
 * 1. Crear interface DescuentoStrategy con:
 *    - double aplicar(double montoBase)
 *    - String getNombre()
 *
 * 2. Crear implementaciones:
 *    - SinDescuentoStrategy: retorna montoBase
 *    - PorcentajeStrategy: monto * (1 - porcentaje/100), ej. 10%
 *    - FijoStrategy: monto - cantidadFija (no menor a 0)
 *    - NPorUnoStrategy: cada N unidades una gratis (simular reduciendo precio)
 *
 * 3. Crear clase CalculadoraPrecio (Contexto):
 *    - DescuentoStrategy estrategia
 *    - setEstrategia(DescuentoStrategy s)
 *    - double calcularPrecioFinal(double montoBase)
 *
 * 4. En el main:
 *    - 100 con 10% -> 90; 100 con fijo 15 -> 85
 *
 * SALIDA ESPERADA:
 * Base 100, 10%: 90.0
 * Base 100, fijo 15: 85.0
 */

public class Ejercicio251_DescuentoStrategy {

    public static void main(String[] args) {
        // TODO: Implementar aquí

    }
}

// TODO: Crear interface DescuentoStrategy e implementaciones

// TODO: Crear clase CalculadoraPrecio (Contexto)
