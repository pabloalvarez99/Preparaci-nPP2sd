// Solucion Basico - Variables y Operadores
#include <iostream>
#include <string>
using namespace std;

int sumar(int a, int b) {
    return a + b;
}

double obtenerPI() {
    const double PI = 3.14159;
    return PI;
}

int resto(int a, int b) {
    return a % b;
}

bool esMayor(int a, int b) {
    return a > b;
}

bool ambosTrue(bool a, bool b) {
    return a && b;
}

int main() {
    cout << "3 + 5: " << sumar(3, 5) << endl;
    cout << "PI: " << obtenerPI() << endl;
    cout << "10 % 3: " << resto(10, 3) << endl;
    cout << "5 > 3: " << esMayor(5, 3) << endl;
    cout << "true && false: " << ambosTrue(true, false) << endl;
    cout << "true && true: " << ambosTrue(true, true) << endl;
    return 0;
}
