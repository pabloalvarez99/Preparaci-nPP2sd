/*
 * ============================================
 * EJERCICIO 29: SOBRECARGA DE FUNCIONES Y OPERADORES (intro)
 * ============================================
 *
 * OBJETIVO: Sobrecargar funciones y el operador << para imprimir.
 *
 * INSTRUCCIONES:
 * 1. Crear dos funciones int suma(int a, int b) y double suma(double a, double b).
 * 2. En main: imprimir suma(1, 2) y suma(1.5, 2.5).
 * 3. Para una clase Punto (x, y), sobrecargar std::ostream& operator<<(std::ostream& os, const Punto& p) 
 *    para poder hacer std::cout << p; (que imprima "(x, y)").
 *
 * SALIDA ESPERADA:
 * suma int: 3  suma double: 4
 * Punto: (2, 3)
 */

#include <iostream>

// TODO: sobrecarga de suma; clase Punto y operator<<

int main() {
    // TODO: Probar suma y cout << Punto(2,3)

    return 0;
}
