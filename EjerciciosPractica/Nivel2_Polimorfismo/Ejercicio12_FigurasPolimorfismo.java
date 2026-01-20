package Nivel2_Polimorfismo;

import java.util.ArrayList;

/**
 * ============================================
 * EJERCICIO 12: FIGURAS CON PARÁMETROS POLIMÓRFICOS
 * ============================================
 *
 * OBJETIVO: Crear métodos que reciben tipos base y trabajan polimórficamente.
 *
 * INSTRUCCIONES:
 * 1. Reutilizar clases Figura, Circulo, Cuadrado, Triangulo del ejercicio 8
 *
 * 2. Crear clase CalculadoraGeometrica con métodos ESTÁTICOS:
 *
 *    - imprimirAreas(ArrayList<Figura> figuras):
 *      * Imprime el área de cada figura
 *
 *    - sumarAreas(ArrayList<Figura> figuras): double
 *      * Retorna la suma de todas las áreas
 *
 *    - encontrarMayor(ArrayList<Figura> figuras): Figura
 *      * Retorna la figura con mayor área
 *
 *    - encontrarMenor(ArrayList<Figura> figuras): Figura
 *      * Retorna la figura con menor área
 *
 *    - filtrarPorAreaMinima(ArrayList<Figura> figuras, double areaMin): ArrayList<Figura>
 *      * Retorna nueva lista con figuras que tienen área >= areaMin
 *
 *    - promedioAreas(ArrayList<Figura> figuras): double
 *
 * 3. En el main:
 *    - Crear lista con: 2 círculos, 2 cuadrados, 2 triángulos
 *    - Usar todos los métodos de CalculadoraGeometrica
 *    - Mostrar resultados
 *
 * SALIDA ESPERADA:
 * === Todas las áreas ===
 * Círculo rojo: 78.54
 * Círculo azul: 28.27
 * Cuadrado verde: 25.0
 * Cuadrado amarillo: 49.0
 * Triángulo naranja: 12.0
 * Triángulo morado: 24.0
 *
 * Suma total de áreas: 216.81
 * Promedio de áreas: 36.14
 *
 * Figura mayor: Círculo rojo (78.54)
 * Figura menor: Triángulo naranja (12.0)
 *
 * Figuras con área >= 25:
 * - Círculo rojo: 78.54
 * - Círculo azul: 28.27
 * - Cuadrado verde: 25.0
 * - Cuadrado amarillo: 49.0
 */

public class Ejercicio12_FigurasPolimorfismo {

    public static void main(String[] args) {
        // TODO: Implementar aquí

    }
}

// TODO: Crear clases Figura, Circulo, Cuadrado, Triangulo

// TODO: Crear clase CalculadoraGeometrica con métodos estáticos
