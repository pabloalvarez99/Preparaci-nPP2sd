/*
 * ============================================
 * EJERCICIO 66: CONST Y PUNTEROS (repaso)
 * ============================================
 *
 * OBJETIVO: Escribir declaraciones correctas según lo que se quiere proteger.
 *
 * INSTRUCCIONES:
 * 1. int x = 10; const int* p1 = &x; (no se puede *p1 = 5; sí p1 = &otro;)
 * 2. int* const p2 = &x; (no se puede p2 = &otro; sí *p2 = 5;)
 * 3. const int* const p3 = &x; (no se puede cambiar ni puntero ni valor).
 * 4. En una función que no modifica el array: void imprimir(const int* arr, int tam).
 *
 * SALIDA ESPERADA:
 * Demostrar que p1 no permite *p1=...; p2 no permite p2=...;
 */

#include <iostream>

// TODO: Demostrar const int*, int* const, const int* const

int main() {
    // TODO: Implementar aquí

    return 0;
}
