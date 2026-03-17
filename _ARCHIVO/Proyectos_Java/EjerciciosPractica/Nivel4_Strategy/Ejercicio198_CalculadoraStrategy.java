package Nivel4_Strategy;

/**
 * ============================================
 * EJERCICIO 198: STRATEGY EN CALCULADORA
 * ============================================
 *
 * OBJETIVO: Strategy para operaciones binarias (suma, resta, etc.).
 *
 * INSTRUCCIONES:
 * 1. Crear interface OperacionStrategy con:
 *    - double calcular(double a, double b)
 *    - String getSimbolo()
 *    - String getNombre()
 *
 * 2. Crear implementaciones:
 *    - SumaStrategy: a + b
 *    - RestaStrategy: a - b
 *    - MultiplicacionStrategy: a * b
 *    - DivisionStrategy: a / b (validar b != 0)
 *    - PotenciaStrategy: Math.pow(a, b)
 *    - ModuloStrategy: a % b
 *
 * 3. Crear clase Calculadora (Contexto):
 *    - OperacionStrategy estrategia
 *    - setOperacion(OperacionStrategy s)
 *    - double calcular(double a, double b)
 *    - getInfo(): nombre y símbolo
 *
 * 4. En el main:
 *    - 10 y 3: suma, resta, multiplicación, división, módulo
 *
 * SALIDA ESPERADA:
 * 10 + 3 = 13.0
 * 10 - 3 = 7.0
 * 10 * 3 = 30.0
 * 10 / 3 = 3.33...
 * 10 % 3 = 1.0
 */

public class Ejercicio198_CalculadoraStrategy {

    public static void main(String[] args) {
        // TODO: Implementar aquí

    }
}

// TODO: Crear interface OperacionStrategy e implementaciones

// TODO: Crear clase Calculadora (Contexto)
