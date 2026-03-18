// Ejercicios Mix - Variables y Operadores
#include <iostream>
#include <string>
using namespace std;

// Ejercicio 1 (basico): Retorna el area de un rectangulo
double areaRectangulo(double base, double altura) {
    // TODO: retorna base * altura
    return 0.0;
}

// Ejercicio 2 (basico): Retorna el valor absoluto de un entero
int valorAbsoluto(int n) {
    // TODO: si n < 0 retorna -n, sino n
    return 0;
}

// Ejercicio 3 (intermedio): Retorna true si n esta en el rango [min, max] inclusive
bool enRango(int n, int min, int max) {
    // TODO: usa operadores relacionales y logicos
    return false;
}

// Ejercicio 4 (intermedio): Retorna el OR bit a bit de a y b
int orBitABit(int a, int b) {
    // TODO: usa operador |
    return 0;
}

// Ejercicio 5 (avanzado): Retorna el promedio de 3 doubles sin perder precision
double promedio(double a, double b, double c) {
    // TODO: suma y divide entre 3.0
    return 0.0;
}

// Ejercicio 6 (avanzado): Retorna el mayor de tres enteros
int mayorDeTres(int a, int b, int c) {
    // TODO: usa operadores ternarios anidados o comparaciones
    return 0;
}

// Ejercicio 7 (extra): Retorna n desplazado a la izquierda pos posiciones
int shiftIzquierda(int n, int pos) {
    // TODO: usa operador <<
    return 0;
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
