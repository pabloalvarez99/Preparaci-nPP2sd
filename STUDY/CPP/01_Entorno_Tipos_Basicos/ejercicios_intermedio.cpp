// Ejercicios Intermedio - Entorno y Tipos Basicos
#include <iostream>
#include <string>
#include <climits>
#include <cfloat>
using namespace std;

// Ejercicio 1: Retorna el valor maximo de un int
int maxInt() {
    // TODO: usa INT_MAX de <climits>
    return 0;
}

// Ejercicio 2: Retorna true si dos doubles son "casi iguales" (dif < 0.0001)
bool casiIgual(double a, double b) {
    // TODO: compara la diferencia absoluta con epsilon
    return false;
}

// Ejercicio 3: Retorna el codigo ASCII de un char
int charAAscii(char c) {
    // TODO: convierte char a int
    return 0;
}

// Ejercicio 4: Convierte un int a double y retorna dividido entre 3
double divisionReal(int n) {
    // TODO: haz cast a double antes de dividir
    return 0.0;
}

// Ejercicio 5: Concatena nombre y apellido con espacio
string nombreCompleto(string nombre, string apellido) {
    // TODO: concatena con +
    return "";
}

int main() {
    cout << "INT_MAX: " << maxInt() << endl;
    cout << "0.1+0.2 casi 0.3: " << casiIgual(0.1 + 0.2, 0.3) << endl;
    cout << "ASCII de A: " << charAAscii('A') << endl;
    cout << "10 / 3 real: " << divisionReal(10) << endl;
    cout << "nombre: " << nombreCompleto("Pablo", "Alvarez") << endl;
    return 0;
}
