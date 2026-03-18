// Solucion Intermedio - Variables y Operadores
#include <iostream>
#include <string>
using namespace std;

int precedencia() {
    return 2 + 3 * 4;
}

double fahrenheitACelsius(int f) {
    return static_cast<double>(f - 32) * 5.0 / 9.0;
}

int andBitABit(int a, int b) {
    return a & b;
}

int postIncremento(int n) {
    int original = n;
    n++;
    return original;
}

string parOImpar(int n) {
    return n % 2 == 0 ? "par" : "impar";
}

int main() {
    cout << "2+3*4: " << precedencia() << endl;
    cout << "212F a C: " << fahrenheitACelsius(212) << endl;
    cout << "6 & 3: " << andBitABit(6, 3) << endl;
    cout << "post-inc 5: " << postIncremento(5) << endl;
    cout << "7 es: " << parOImpar(7) << endl;
    cout << "4 es: " << parOImpar(4) << endl;
    return 0;
}
