// Solucion Avanzado - Entorno y Tipos Basicos
#include <iostream>
#include <string>
#include <climits>
#include <cmath>
using namespace std;

bool causaOverflow(int n) {
    return n == INT_MAX;
}

int diferenciaPrecision() {
    return sizeof(double) - sizeof(float);
}

bool charEsSigned() {
    return CHAR_MIN < 0;
}

int bytesTotales() {
    return sizeof(int) + sizeof(double) + sizeof(char) + sizeof(bool);
}

bool floatExacto(int n) {
    float f = static_cast<float>(n);
    return static_cast<int>(f) == n;
}

int main() {
    cout << "INT_MAX causa overflow: " << causaOverflow(INT_MAX) << endl;
    cout << "100 causa overflow: " << causaOverflow(100) << endl;
    cout << "dif precision bytes: " << diferenciaPrecision() << endl;
    cout << "char es signed: " << charEsSigned() << endl;
    cout << "bytes totales: " << bytesTotales() << endl;
    cout << "float exacto 16777216: " << floatExacto(16777216) << endl;
    cout << "float exacto 16777217: " << floatExacto(16777217) << endl;
    return 0;
}
