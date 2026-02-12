/*
 * ============================================
 * EJERCICIO 35: LISTA POLIMÓRFICA (vector de punteros base)
 * ============================================
 *
 * OBJETIVO: Guardar en un std::vector<Animal*> distintos tipos (Perro, Gato) y llamar a cada uno.
 *
 * INSTRUCCIONES:
 * 1. Clase Animal con virtual void hablar() const = 0; (abstracta) y virtual ~Animal() {}
 * 2. Perro y Gato que implementan hablar().
 * 3. En main: std::vector<Animal*> animales; animales.push_back(new Perro()); animales.push_back(new Gato()); animales.push_back(new Perro());
 * 4. For (Animal* a : animales) a->hablar();
 * 5. Liberar memoria: for (Animal* a : animales) delete a;
 *
 * SALIDA ESPERADA:
 * Guau!
 * Miau!
 * Guau!
 */

#include <iostream>
#include <vector>

// TODO: Animal (abstracta), Perro, Gato; vector<Animal*>

int main() {
    // TODO: Llenar vector, recorrer, hablar(), delete

    return 0;
}
