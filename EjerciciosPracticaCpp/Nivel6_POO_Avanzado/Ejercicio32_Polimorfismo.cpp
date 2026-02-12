/*
 * ============================================
 * EJERCICIO 32: POLIMORFISMO (virtual)
 * ============================================
 *
 * OBJETIVO: Usar punteros a la clase base para llamar métodos de la clase derivada.
 *
 * INSTRUCCIONES:
 * 1. Clase Animal con método virtual void hablar() const { cout << "Sonido generico\n"; }
 * 2. Clase Perro : public Animal con void hablar() const override { cout << "Guau!\n"; }
 * 3. Clase Gato : public Animal con void hablar() const override { cout << "Miau!\n"; }
 * 4. En main: Animal* a = new Perro(); a->hablar(); (debe imprimir Guau!) 
 *    Animal* b = new Gato(); b->hablar(); (Miau!) 
 *    No olvides delete a; delete b;
 *
 * Sin virtual, a->hablar() llamaría a Animal::hablar(). Con virtual, se llama Perro::hablar().
 *
 * SALIDA ESPERADA:
 * Guau!
 * Miau!
 */

#include <iostream>

// TODO: Animal (virtual hablar), Perro, Gato; punteros en main

int main() {
    // TODO: Animal* a = new Perro(); a->hablar(); ...

    return 0;
}
