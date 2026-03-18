// Solucion Mix - Control de Flujo
#include <iostream>
#include <string>
using namespace std;

string signo(int n) {
    if (n > 0) return "positivo";
    if (n < 0) return "negativo";
    return "cero";
}

int sumaPares(int n) {
    int suma = 0;
    for (int i = 2; i <= n; i += 2) suma += i;
    return suma;
}

long potencia(int base, int exp) {
    long resultado = 1;
    for (int i = 0; i < exp; i++) resultado *= base;
    return resultado;
}

int contarDigitos(int n) {
    if (n == 0) return 1;
    if (n < 0) n = -n;
    int cuenta = 0;
    while (n > 0) {
        n /= 10;
        cuenta++;
    }
    return cuenta;
}

bool esPalindromo(string s) {
    int izq = 0, der = s.length() - 1;
    while (izq < der) {
        if (s[izq] != s[der]) return false;
        izq++;
        der--;
    }
    return true;
}

int mcd(int a, int b) {
    while (b != 0) {
        int r = a % b;
        a = b;
        b = r;
    }
    return a;
}

int invertirNumero(int n) {
    int invertido = 0;
    while (n > 0) {
        invertido = invertido * 10 + n % 10;
        n /= 10;
    }
    return invertido;
}

int main() {
    cout << "signo(-5): " << signo(-5) << endl;
    cout << "signo(0): " << signo(0) << endl;
    cout << "pares hasta 10: " << sumaPares(10) << endl;
    cout << "2^10: " << potencia(2, 10) << endl;
    cout << "digitos 12345: " << contarDigitos(12345) << endl;
    cout << "'ana' palindromo: " << esPalindromo("ana") << endl;
    cout << "'hola' palindromo: " << esPalindromo("hola") << endl;
    cout << "mcd(12,8): " << mcd(12, 8) << endl;
    cout << "invertir 12345: " << invertirNumero(12345) << endl;
    return 0;
}
