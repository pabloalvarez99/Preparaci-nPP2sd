/*
 * ============================================
 * EJERCICIO 53: INTERFAZ Y CLASE CONCRETA
 * ============================================
 *
 * OBJETIVO: Una interfaz (clase abstracta con solo métodos puros) y una implementación.
 *
 * INSTRUCCIONES:
 * 1. class ICalculadora { public: virtual int calcular(int a, int b) const = 0; virtual ~ICalculadora() {} };
 * 2. class Sumadora : public ICalculadora { int calcular(int a, int b) const override { return a + b; } };
 * 3. class Restadora : public ICalculadora { int calcular(int a, int b) const override { return a - b; } };
 * 4. En main: ICalculadora* c = new Sumadora(); cout << c->calcular(10, 3); (13) c = new Restadora(); cout << c->calcular(10, 3); (7)
 *
 * SALIDA ESPERADA:
 * Sumadora: 13
 * Restadora: 7
 */

#include <iostream>

// TODO: ICalculadora, Sumadora, Restadora

int main() {
    // TODO: Usar puntero ICalculadora con ambas implementaciones

    return 0;
}
