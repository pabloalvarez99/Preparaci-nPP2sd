/*
 * ============================================
 * EJERCICIO 34: DESTRUCTOR VIRTUAL
 * ============================================
 *
 * OBJETIVO: Evitar fugas de memoria: si se hace delete sobre un puntero base, debe llamarse el destructor de la derivada.
 *
 * INSTRUCCIONES:
 * 1. Clase base Base con destructor virtual ~Base() { cout << "Destructor Base\n"; }
 * 2. Clase Derivada : public Base con ~Derivada() override { cout << "Destructor Derivada\n"; }
 * 3. En main: Base* p = new Derivada(); delete p; 
 *    Debe imprimir primero "Destructor Derivada" y luego "Destructor Base".
 * 4. Si quitas virtual del destructor de Base, solo se ejecuta "Destructor Base" (comportamiento incorrecto).
 *
 * SALIDA ESPERADA:
 * Destructor Derivada
 * Destructor Base
 */

#include <iostream>

// TODO: Base con destructor virtual, Derivada con destructor

int main() {
    // TODO: Base* p = new Derivada(); delete p;

    return 0;
}
