// Ejercicios Extra - Variables y Operadores
#include <iostream>
#include <string>
using namespace std;

// Ejercicio 1: Retorna n con el bit en la posicion pos activado (set)
unsigned int setBit(unsigned int n, int pos) {
    // TODO: usa n | (1 << pos)
    return 0;
}

// Ejercicio 2: Retorna n con el bit en la posicion pos desactivado (clear)
unsigned int clearBit(unsigned int n, int pos) {
    // TODO: usa n & ~(1 << pos)
    return 0;
}

// Ejercicio 3: Retorna n con el bit en la posicion pos invertido (toggle)
unsigned int toggleBit(unsigned int n, int pos) {
    // TODO: usa n ^ (1 << pos)
    return 0;
}

// Ejercicio 4: Retorna true si n es potencia de 2
bool esPotenciaDe2(unsigned int n) {
    // TODO: n > 0 && (n & (n - 1)) == 0
    return false;
}

// Ejercicio 5: Crea una mascara de bits con los primeros n bits en 1
unsigned int crearMascara(int n) {
    // TODO: retorna (1 << n) - 1
    return 0;
}

int main() {
    cout << "set bit 0 de 4: " << setBit(4, 0) << endl;      // 5
    cout << "clear bit 1 de 7: " << clearBit(7, 1) << endl;   // 5
    cout << "toggle bit 2 de 5: " << toggleBit(5, 2) << endl; // 1
    cout << "8 es pot2: " << esPotenciaDe2(8) << endl;
    cout << "6 es pot2: " << esPotenciaDe2(6) << endl;
    cout << "mascara 4 bits: " << crearMascara(4) << endl;     // 15
    return 0;
}
