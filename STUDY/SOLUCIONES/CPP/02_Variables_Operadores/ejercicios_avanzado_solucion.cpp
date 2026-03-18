// Solucion Avanzado - Variables y Operadores
#include <iostream>
#include <string>
#include <climits>
using namespace std;

int swapXOR(int a, int b) {
    a ^= b;
    b ^= a;
    a ^= b;
    return a;
}

bool sumaOverflow(int a, int b) {
    if (b > 0 && a > INT_MAX - b) return true;
    if (b < 0 && a < INT_MIN - b) return true;
    return false;
}

int operadoresCompuestos(int n) {
    n += 5;
    n -= 2;
    n *= 3;
    n /= 2;
    return n;
}

int contarBitsUno(unsigned int n) {
    int cuenta = 0;
    while (n) {
        cuenta += n & 1;
        n >>= 1;
    }
    return cuenta;
}

unsigned int potencia2Siguiente(unsigned int n) {
    if (n == 0) return 1;
    if ((n & (n - 1)) == 0) return n;
    unsigned int p = 1;
    while (p < n) p <<= 1;
    return p;
}

int main() {
    cout << "swap(3,7) a=: " << swapXOR(3, 7) << endl;
    cout << "overflow INT_MAX+1: " << sumaOverflow(INT_MAX, 1) << endl;
    cout << "overflow 5+3: " << sumaOverflow(5, 3) << endl;
    cout << "compuestos(10): " << operadoresCompuestos(10) << endl;
    cout << "bits en 1 de 7: " << contarBitsUno(7) << endl;
    cout << "bits en 1 de 255: " << contarBitsUno(255) << endl;
    cout << "pot2 >= 5: " << potencia2Siguiente(5) << endl;
    cout << "pot2 >= 8: " << potencia2Siguiente(8) << endl;
    return 0;
}
