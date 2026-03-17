/*
 * ============================================
 * EJERCICIO 31: HERENCIA SIMPLE
 * ============================================
 *
 * OBJETIVO: Crear una clase derivada que hereda atributos y métodos de una base.
 *
 * INSTRUCCIONES:
 * 1. Clase base Animal con protected: std::string nombre; y método void hablar() { cout << nombre << " hace un sonido\n"; }
 * 2. Clase derivada Perro : public Animal con constructor Perro(std::string n) : Animal() { nombre = n; } (o pasar nombre a Animal si tienes constructor en Animal).
 * 3. En main: Perro p("Rex"); p.hablar();
 * 4. Añadir en Perro un método void hablar() que imprima nombre << " dice: Guau!" (override).
 *
 * RECUERDA: La derivada puede acceder a miembros protected de la base.
 *
 * SALIDA ESPERADA:
 * Rex dice: Guau!
 */

#include <iostream>
#include <string>

// TODO: class Animal, class Perro : public Animal

int main() {
    // TODO: Crear Perro y llamar hablar()

    return 0;
}
