/*
 * ============================================
 * EJERCICIO 49: DESTRUCTOR
 * ============================================
 *
 * OBJETIVO: Definir un destructor ~NombreClase() para liberar recursos.
 *
 * INSTRUCCIONES:
 * 1. Clase Buffer con private: int* datos; int tam; constructor Buffer(int n) que haga datos = new int[n]; tam = n;
 * 2. Destructor ~Buffer() { delete[] datos; } (y opcional imprimir "Destructor Buffer" para ver cuándo se llama).
 * 3. En main: { Buffer b(10); } al salir del bloque se llama al destructor.
 * 4. No olvides el destructor para evitar fugas de memoria cuando la clase tiene new.
 *
 * SALIDA ESPERADA:
 * (al salir del bloque) Destructor Buffer
 */

#include <iostream>

// TODO: class Buffer con constructor y destructor

int main() {
    // TODO: Crear Buffer en un bloque

    return 0;
}
