/*
 * ============================================
 * EJERCICIO 70: CONSTRUCTORES EN HERENCIA
 * ============================================
 *
 * OBJETIVO: Llamar al constructor de la base desde el de la derivada.
 *
 * INSTRUCCIONES:
 * 1. class Base { protected: int id; public: Base(int i) : id(i) {} };
 * 2. class Derivada : public Base { std::string nombre; public: Derivada(int i, const std::string& n) : Base(i), nombre(n) {} };
 * 3. En main: Derivada d(1, "Objeto"); (Base se construye primero con id=1, luego nombre).
 * 4. Imprimir id y nombre desde Derivada (getters o miembros protected/public según diseño).
 *
 * SALIDA ESPERADA:
 * id: 1 nombre: Objeto
 */

#include <iostream>
#include <string>

// TODO: Base(int), Derivada(int, string) : Base(i), nombre(n)

int main() {
    // TODO: Crear Derivada y mostrar

    return 0;
}
