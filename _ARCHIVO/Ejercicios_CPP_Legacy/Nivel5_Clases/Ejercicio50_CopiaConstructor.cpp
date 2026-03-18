/*
 * ============================================
 * EJERCICIO 50: CONSTRUCTOR DE COPIA (intro)
 * ============================================
 *
 * OBJETIVO: Copiar un objeto correctamente cuando tiene recursos (puntero).
 *
 * INSTRUCCIONES:
 * 1. Clase Vec con int* datos, int tam. Constructor Vec(int n) que reserva n ints.
 * 2. Constructor de copia: Vec(const Vec& otro) { tam = otro.tam; datos = new int[tam]; copiar otro.datos a datos; }
 * 3. En main: Vec a(3); asignar valores a a; Vec b = a; modificar b; imprimir a y b (deben ser independientes).
 * 4. Destructor ~Vec() { delete[] datos; }
 *
 * Sin constructor de copia, la copia por defecto copia el puntero (comparten memoria); con él, cada uno tiene su copia.
 *
 * SALIDA ESPERADA:
 * a y b con datos independientes tras modificar b
 */

#include <iostream>

// TODO: class Vec con constructor, copia, destructor

int main() {
    // TODO: Vec a(3), Vec b = a; modificar b; mostrar a y b

    return 0;
}
