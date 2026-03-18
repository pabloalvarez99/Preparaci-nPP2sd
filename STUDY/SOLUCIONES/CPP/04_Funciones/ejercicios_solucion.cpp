// Soluciones Mixtas - Funciones
#include <iostream>
#include <string>
using namespace std;

bool esPar(int n) {
    return n % 2 == 0;
}

int minimo(int a, int b) {
    return (a < b) ? a : b;
}

int sumaDigitos(int n) {
    if (n < 0) n = -n;
    if (n < 10) return n;
    return (n % 10) + sumaDigitos(n / 10);
}

bool esPrimo(int n) {
    if (n < 2) return false;
    for (int i = 2; i * i <= n; i++)
        if (n % i == 0) return false;
    return true;
}

string aTexto(int n) {
    return to_string(n);
}

string aTexto(double n) {
    return to_string(n);
}

void ordenar(int &a, int &b) {
    if (a < b) {
        int temp = a;
        a = b;
        b = temp;
    }
}

long potenciaRapida(long base, int exp) {
    if (exp == 0) return 1;
    if (exp % 2 == 0) return potenciaRapida(base * base, exp / 2);
    return base * potenciaRapida(base, exp - 1);
}

int main() {
    cout << "esPar(4): " << esPar(4) << endl;
    cout << "minimo(8,3): " << minimo(8, 3) << endl;
    cout << "sumaDigitos(1234): " << sumaDigitos(1234) << endl;
    cout << "esPrimo(17): " << esPrimo(17) << endl;
    cout << "aTexto(42): " << aTexto(42) << endl;
    cout << "aTexto(3.14): " << aTexto(3.14) << endl;
    int a = 3, b = 9;
    ordenar(a, b);
    cout << "ordenar(3,9): a=" << a << " b=" << b << endl;
    cout << "potenciaRapida(2,20): " << potenciaRapida(2, 20) << endl;
    return 0;
}
