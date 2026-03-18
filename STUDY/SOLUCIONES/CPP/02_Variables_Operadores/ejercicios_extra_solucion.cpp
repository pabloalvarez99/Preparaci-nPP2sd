// Solucion Extra - Variables y Operadores
#include <iostream>
#include <string>
using namespace std;

unsigned int setBit(unsigned int n, int pos) {
    return n | (1 << pos);
}

unsigned int clearBit(unsigned int n, int pos) {
    return n & ~(1 << pos);
}

unsigned int toggleBit(unsigned int n, int pos) {
    return n ^ (1 << pos);
}

bool esPotenciaDe2(unsigned int n) {
    return n > 0 && (n & (n - 1)) == 0;
}

unsigned int crearMascara(int n) {
    return (1 << n) - 1;
}

int main() {
    cout << "set bit 0 de 4: " << setBit(4, 0) << endl;
    cout << "clear bit 1 de 7: " << clearBit(7, 1) << endl;
    cout << "toggle bit 2 de 5: " << toggleBit(5, 2) << endl;
    cout << "8 es pot2: " << esPotenciaDe2(8) << endl;
    cout << "6 es pot2: " << esPotenciaDe2(6) << endl;
    cout << "mascara 4 bits: " << crearMascara(4) << endl;
    return 0;
}
