// Soluciones Intermedio - Funciones
#include <iostream>
using namespace std;

long factorial(int n) {
    if (n <= 1) return 1;
    return n * factorial(n - 1);
}

int fibonacci(int n) {
    if (n <= 0) return 0;
    if (n == 1) return 1;
    return fibonacci(n - 1) + fibonacci(n - 2);
}

long potencia(int base, int exp) {
    if (exp == 0) return 1;
    return base * potencia(base, exp - 1);
}

int mcd(int a, int b) {
    if (b == 0) return a;
    return mcd(b, a % b);
}

int contarDigitos(int n) {
    if (n < 0) n = -n;
    if (n < 10) return 1;
    return 1 + contarDigitos(n / 10);
}

int main() {
    cout << "factorial(5): " << factorial(5) << endl;
    cout << "fibonacci(7): " << fibonacci(7) << endl;
    cout << "potencia(2,10): " << potencia(2, 10) << endl;
    cout << "mcd(48,18): " << mcd(48, 18) << endl;
    cout << "contarDigitos(-1234): " << contarDigitos(-1234) << endl;
    return 0;
}
