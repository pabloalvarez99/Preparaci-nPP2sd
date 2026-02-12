/*
 * ============================================
 * EJERCICIO 71: override Y final
 * ============================================
 *
 * OBJETIVO: Usar override para asegurar que se sobreescribe un virtual; final para prohibir más overrides.
 *
 * INSTRUCCIONES:
 * 1. class Base { public: virtual void f() { cout << "Base\n"; } };
 * 2. class Derivada : public Base { public: void f() override { cout << "Derivada\n"; } };
 * 3. class Final : public Derivada { public: void f() override final { cout << "Final\n"; } }; (nadie puede override f en clases que hereden de Final).
 * 4. En main: Base* b = new Final(); b->f(); (imprime Final).
 *
 * SALIDA ESPERADA:
 * Final
 */

#include <iostream>

// TODO: Base, Derivada (override), Final (override final)

int main() {
    // TODO: Base* b = new Final(); b->f();

    return 0;
}
