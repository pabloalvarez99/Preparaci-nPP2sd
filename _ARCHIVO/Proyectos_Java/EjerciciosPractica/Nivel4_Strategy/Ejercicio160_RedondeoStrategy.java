package Nivel4_Strategy;

/**
 * ============================================
 * EJERCICIO 160: STRATEGY DE REDONDEO
 * ============================================
 *
 * OBJETIVO: Strategy para redondear números de distintas formas.
 *
 * INSTRUCCIONES:
 * 1. Crear interface RedondeoStrategy con:
 *    - double redondear(double valor)
 *    - String getNombre()
 *
 * 2. Crear implementaciones:
 *    - RedondeoEntero: Math.round
 *    - RedondeoDecimales: redondear a N decimales (N en constructor)
 *    - RedondeoPiso: Math.floor
 *    - RedondeoTecho: Math.ceil
 *    - RedondeoMitadAbajo: 0.5 hacia abajo (Banker's rounding)
 *
 * 3. Crear clase Redondeador (Contexto):
 *    - RedondeoStrategy estrategia
 *    - setEstrategia(RedondeoStrategy s)
 *    - double aplicar(double valor)
 *
 * 4. En el main:
 *    - 2.5 con Entero, Piso, Techo
 *
 * SALIDA ESPERADA:
 * 2.5 -> Entero: 3 | Piso: 2.0 | Techo: 3.0
 * 2.456 2 decimales: 2.46
 */

public class Ejercicio160_RedondeoStrategy {

    public static void main(String[] args) {
        // TODO: Implementar aquí

    }
}

// TODO: Crear interface RedondeoStrategy e implementaciones

// TODO: Crear clase Redondeador (Contexto)
