package Nivel1_Fundamentos;

/**
 * ============================================
 * EJERCICIO 151: POLINOMIO (GRADO 2)
 * ============================================
 *
 * OBJETIVO: Clase para polinomio ax² + bx + c con operaciones básicas.
 *
 * INSTRUCCIONES:
 * 1. Crear la clase Polinomio con atributos PRIVADOS:
 *    - a, b, c (double) - coeficientes de x², x, término independiente
 *
 * 2. Implementar:
 *    - Constructor(a, b, c)
 *    - Getters
 *    - evaluar(double x): retorna a*x² + b*x + c
 *    - getDiscriminante(): b² - 4*a*c
 *    - tieneRaicesReales(): discriminante >= 0
 *    - getRaiz1(), getRaiz2(): (-b ± sqrt(discriminante)) / (2*a), solo si tieneRaicesReales()
 *    - getVertice(): punto (x,y) del vértice, x = -b/(2a)
 *    - derivada(): retorna nuevo Polinomio (2ax + b, es decir coeficientes 2a, b, 0)
 *    - toString(): "ax² + bx + c"
 *
 * 3. En el main:
 *    - Crear 1x² - 3x + 2, evaluar en 0 y 1
 *    - Mostrar raíces (deben ser 1 y 2)
 *
 * SALIDA ESPERADA:
 * p(x) = 1.0x² - 3.0x + 2.0
 * p(0) = 2.0, p(1) = 0.0
 * Raíces: 1.0 y 2.0
 * Vértice: (1.5, -0.25)
 */

public class Ejercicio151_Polinomio {

    public static void main(String[] args) {
        // TODO: Implementar aquí

    }
}

// TODO: Crear clase Polinomio
