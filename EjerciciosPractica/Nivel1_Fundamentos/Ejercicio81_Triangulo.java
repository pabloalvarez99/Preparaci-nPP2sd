package Nivel1_Fundamentos;

/**
 * ============================================
 * EJERCICIO 81: TRIÁNGULO (LADOS Y CÁLCULOS)
 * ============================================
 *
 * OBJETIVO: Clase con validación geométrica y métodos de cálculo.
 *
 * INSTRUCCIONES:
 * 1. Crear la clase Triangulo con atributos PRIVADOS:
 *    - ladoA, ladoB, ladoC (double)
 *
 * 2. Implementar:
 *    - Constructor(ladoA, ladoB, ladoC): validar que formen triángulo
 *      (cada lado < suma de los otros dos, y todos > 0)
 *    - esValido(): retorna true si cumple desigualdad triangular
 *    - getPerimetro(): ladoA + ladoB + ladoC
 *    - getArea(): fórmula de Herón: s = perimetro/2, area = sqrt(s*(s-a)*(s-b)*(s-c))
 *    - esEquilatero(): los tres lados iguales
 *    - esIsosceles(): exactamente dos lados iguales
 *    - esEscaleno(): los tres lados distintos
 *    - getTipo(): "Equilátero", "Isósceles" o "Escaleno"
 *    - toString(): lados y tipo
 *
 * 3. En el main:
 *    - Crear triángulos: (3, 4, 5), (5, 5, 5), (4, 4, 6)
 *    - Mostrar perímetro, área y tipo de cada uno
 *    - Intentar crear triángulo inválido (1, 2, 10) y manejar
 *
 * SALIDA ESPERADA:
 * Triángulo (3.0, 4.0, 5.0) - Escaleno
 * Perímetro: 12.0 | Área: 6.0
 *
 * Triángulo (5.0, 5.0, 5.0) - Equilátero
 * Perímetro: 15.0 | Área: 10.83
 *
 * Triángulo (1, 2, 10): No válido (no cumple desigualdad triangular)
 */

public class Ejercicio81_Triangulo {

    public static void main(String[] args) {
        // TODO: Implementar aquí

    }
}

// TODO: Crear clase Triangulo
