/*
 * ============================================
 * EJERCICIO 51: MIEMBRO ESTÁTICO (contador de objetos)
 * ============================================
 *
 * OBJETIVO: Usar static para un contador compartido por todas las instancias.
 *
 * INSTRUCCIONES:
 * 1. Clase Objeto con static int contador; (declarar en clase, definir fuera: int Objeto::contador = 0;).
 * 2. En el constructor: contador++; en el destructor: contador--;
 * 3. static int getContador() { return contador; }
 * 4. En main: crear Objeto a, b; imprimir getContador() (2); salir de bloque con { Objeto c; getContador() es 3 } luego 2.
 *
 * SALIDA ESPERADA:
 * Tras crear a, b: contador = 2
 * Dentro bloque: contador = 3
 * Fuera: contador = 2
 */

#include <iostream>

// TODO: class Objeto con static contador

int main() {
    // TODO: Probar contador

    return 0;
}
