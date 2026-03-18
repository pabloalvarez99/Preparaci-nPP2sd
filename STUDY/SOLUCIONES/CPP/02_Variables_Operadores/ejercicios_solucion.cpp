// Solucion Mix - Variables y Operadores
#include <iostream>
#include <string>
using namespace std;

double areaRectangulo(double base, double altura) {
    return base * altura;
}

int valorAbsoluto(int n) {
    return n < 0 ? -n : n;
}

bool enRango(int n, int min, int max) {
    return n >= min && n <= max;
}

int orBitABit(int a, int b) {
    return a | b;
}

double promedio(double a, double b, double c) {
    return (a + b + c) / 3.0;
}

int mayorDeTres(int a, int b, int c) {
    int mayor = a;
    if (b > mayor) mayor = b;
    if (c > mayor) mayor = c;
    return mayor;
}

int shiftIzquierda(int n, int pos) {
    return n << pos;
}

int main() {
    cout << "area 5x3: " << areaRectangulo(5.0, 3.0) << endl;
    cout << "abs(-7): " << valorAbsoluto(-7) << endl;
    cout << "5 en [1,10]: " << enRango(5, 1, 10) << endl;
    cout << "15 en [1,10]: " << enRango(15, 1, 10) << endl;
    cout << "5 | 3: " << orBitABit(5, 3) << endl;
    cout << "promedio 10,20,30: " << promedio(10, 20, 30) << endl;
    cout << "mayor 3,7,5: " << mayorDeTres(3, 7, 5) << endl;
    cout << "1 << 3: " << shiftIzquierda(1, 3) << endl;
    return 0;
}
