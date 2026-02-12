/*
 * ============================================
 * EJERCICIO 54: FACTORY SIMPLE (crear según opción)
 * ============================================
 *
 * OBJETIVO: Una función que devuelve un puntero a la base según un parámetro.
 *
 * INSTRUCCIONES:
 * 1. Clase base Forma con virtual double area() const = 0; y virtual ~Forma() {}
 * 2. Rectangulo y Circulo que implementan area().
 * 3. Forma* crearForma(char tipo, double a, double b) que si tipo=='R' devuelva new Rectangulo(a,b), si tipo=='C' new Circulo(a) (b no usado).
 * 4. En main: Forma* f = crearForma('R', 4, 5); imprimir f->area(); delete f; f = crearForma('C', 3, 0); imprimir f->area(); delete f;
 *
 * SALIDA ESPERADA:
 * Area rectangulo: 20
 * Area circulo: 28.27...
 */

#include <iostream>
#include <cmath>

// TODO: Forma, Rectangulo, Circulo, crearForma(char, double, double)

int main() {
    // TODO: Crear formas con factory, imprimir area, delete

    return 0;
}
