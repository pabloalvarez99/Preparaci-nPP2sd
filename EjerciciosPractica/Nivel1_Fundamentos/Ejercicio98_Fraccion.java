package Nivel1_Fundamentos;

/**
 * ============================================
 * EJERCICIO 98: CLASE FRACCIÓN
 * ============================================
 *
 * OBJETIVO: Modelar fracciones con operaciones y simplificación.
 *
 * INSTRUCCIONES:
 * 1. Crear la clase Fraccion con atributos PRIVADOS:
 *    - numerador (int)
 *    - denominador (int) - no puede ser 0
 *
 * 2. Implementar:
 *    - Constructor(numerador, denominador): validar denominador != 0
 *    - Getters
 *    - getValorReal(): (double) numerador / denominador
 *    - simplificar(): reduce la fracción (mcd) y modifica atributos
 *    - sumar(Fraccion otra): retorna nueva Fraccion (this + otra)
 *    - restar(Fraccion otra): retorna nueva Fraccion
 *    - multiplicar(Fraccion otra): retorna nueva Fraccion
 *    - esEquivalenteA(Fraccion otra): a*d == b*c
 *    - esPropia(): |numerador| < |denominador|
 *    - toString(): "numerador/denominador" o "entero" si denominador 1
 *
 * 3. Método estático mcd(int a, int b): máximo común divisor (Euclides).
 *
 * 4. En el main:
 *    - Crear 1/2 y 1/3, sumar y mostrar resultado (5/6)
 *    - Crear 4/8, simplificar a 1/2
 *    - Verificar si 2/4 es equivalente a 1/2
 *
 * SALIDA ESPERADA:
 * 1/2 + 1/3 = 5/6
 * 4/8 simplificado = 1/2
 * 2/4 es equivalente a 1/2: true
 */

public class Ejercicio98_Fraccion {

    public static void main(String[] args) {
        // TODO: Implementar aquí

    }
}

// TODO: Crear clase Fraccion y método estático mcd
