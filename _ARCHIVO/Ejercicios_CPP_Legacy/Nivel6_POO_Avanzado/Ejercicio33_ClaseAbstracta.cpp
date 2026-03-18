/*
 * ============================================
 * EJERCICIO 33: CLASE ABSTRACTA (función virtual pura)
 * ============================================
 *
 * OBJETIVO: Definir una interfaz con método virtual puro; no se pueden crear objetos de la base.
 *
 * INSTRUCCIONES:
 * 1. class Figura { public: virtual double area() const = 0; virtual ~Figura() {} };
 * 2. class Rectangulo : public Figura { double b, h; public: Rectangulo(double b, double h); double area() const override; };
 * 3. class Circulo : public Figura { double r; public: Circulo(double r); double area() const override; };
 * 4. En main: Figura* f1 = new Rectangulo(4, 5); Figura* f2 = new Circulo(3); imprimir f1->area() y f2->area(); delete f1; delete f2;
 *
 * SALIDA ESPERADA:
 * Area rectangulo: 20
 * Area circulo: 28.2743 (aprox)
 */

#include <iostream>
#include <cmath>

// TODO: Figura (abstracta), Rectangulo, Circulo

int main() {
    // TODO: Punteros Figura a Rectangulo y Circulo

    return 0;
}
