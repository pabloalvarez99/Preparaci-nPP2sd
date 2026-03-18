// Solucion Intermedio - Entorno y Tipos Basicos
#include <iostream>
#include <string>
#include <climits>
#include <cfloat>
#include <cmath>
using namespace std;

int maxInt() {
    return INT_MAX;
}

bool casiIgual(double a, double b) {
    return fabs(a - b) < 0.0001;
}

int charAAscii(char c) {
    return static_cast<int>(c);
}

double divisionReal(int n) {
    return static_cast<double>(n) / 3.0;
}

string nombreCompleto(string nombre, string apellido) {
    return nombre + " " + apellido;
}

int main() {
    cout << "INT_MAX: " << maxInt() << endl;
    cout << "0.1+0.2 casi 0.3: " << casiIgual(0.1 + 0.2, 0.3) << endl;
    cout << "ASCII de A: " << charAAscii('A') << endl;
    cout << "10 / 3 real: " << divisionReal(10) << endl;
    cout << "nombre: " << nombreCompleto("Pablo", "Alvarez") << endl;
    return 0;
}
