// Solucion Integracion - Calculadora Cientifica
#include <iostream>
#include <cmath>
using namespace std;

double calcular(double a, double b, char op) {
    switch (op) {
        case '+': return a + b;
        case '-': return a - b;
        case '*': return a * b;
        case '/': return (b != 0) ? a / b : 0;
        default: return 0;
    }
}

long factorial(int n) {
    if (n <= 1) return 1;
    return n * factorial(n - 1);
}

double potencia(double base, int exp) {
    if (exp == 0) return 1;
    if (exp < 0) return 1.0 / potencia(base, -exp);
    return base * potencia(base, exp - 1);
}

void guardarResultado(double resultado, double &memoria) {
    memoria = resultado;
}

int menu() {
    cout << "\n=== Calculadora Cientifica ===" << endl;
    cout << "1. Operacion basica (+,-,*,/)" << endl;
    cout << "2. Potencia" << endl;
    cout << "3. Factorial" << endl;
    cout << "4. Ver memoria" << endl;
    cout << "0. Salir" << endl;
    cout << "Opcion: ";
    int op;
    cin >> op;
    return op;
}

int main() {
    double memoria = 0;
    int opcion;
    do {
        opcion = menu();
        double res;
        if (opcion == 1) {
            double a, b; char op;
            cout << "Ingrese: a operador b: ";
            cin >> a >> op >> b;
            res = calcular(a, b, op);
            cout << "= " << res << endl;
            guardarResultado(res, memoria);
        } else if (opcion == 2) {
            double base; int exp;
            cout << "Base: "; cin >> base;
            cout << "Exponente: "; cin >> exp;
            res = potencia(base, exp);
            cout << "= " << res << endl;
            guardarResultado(res, memoria);
        } else if (opcion == 3) {
            int n;
            cout << "Numero: "; cin >> n;
            cout << "= " << factorial(n) << endl;
            guardarResultado(factorial(n), memoria);
        } else if (opcion == 4) {
            cout << "Memoria: " << memoria << endl;
        }
    } while (opcion != 0);
    cout << "Adios!" << endl;
    return 0;
}
