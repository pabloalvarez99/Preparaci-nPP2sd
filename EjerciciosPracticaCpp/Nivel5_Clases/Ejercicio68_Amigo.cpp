/*
 * ============================================
 * EJERCICIO 68: FUNCIÓN AMIGA (friend)
 * ============================================
 *
 * OBJETIVO: Declarar una función friend que accede a miembros privados.
 *
 * INSTRUCCIONES:
 * 1. class Secreto { private: int x; public: Secreto(int n) : x(n) {} friend void mostrar(const Secreto& s); };
 * 2. void mostrar(const Secreto& s) { cout << s.x; } (puede acceder a s.x aunque es private).
 * 3. En main: Secreto s(42); mostrar(s); (imprime 42).
 *
 * SALIDA ESPERADA:
 * mostrar(s): 42
 */

#include <iostream>

// TODO: class Secreto, friend void mostrar(const Secreto&)

int main() {
    // TODO: Secreto s(42); mostrar(s);

    return 0;
}
