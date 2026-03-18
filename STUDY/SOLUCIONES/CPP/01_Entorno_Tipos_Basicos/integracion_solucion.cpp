// Solucion Integracion - Mini Calculadora de Tipos
#include <iostream>
#include <string>
using namespace std;

int sumar(int a, int b) {
    return a + b;
}

double dividir(double a, double b) {
    if (b == 0.0) return 0.0;
    return a / b;
}

bool resultadoPositivo(double resultado) {
    return resultado > 0;
}

string formatear(double resultado) {
    return "Resultado: " + to_string(resultado);
}

char simboloOperacion(int codigo) {
    switch (codigo) {
        case 1: return '+';
        case 2: return '-';
        case 3: return '*';
        case 4: return '/';
        default: return '?';
    }
}

int main() {
    cout << "=== Mini Calculadora ===" << endl;
    cout << "5 + 3 = " << sumar(5, 3) << endl;
    cout << "10.0 / 3.0 = " << dividir(10.0, 3.0) << endl;
    cout << "10.0 / 0.0 = " << dividir(10.0, 0.0) << endl;
    cout << "es positivo 5.5: " << resultadoPositivo(5.5) << endl;
    cout << formatear(42.5) << endl;
    cout << "operacion 1: " << simboloOperacion(1) << endl;
    cout << "operacion 4: " << simboloOperacion(4) << endl;
    return 0;
}
