// Solucion Extra - Control de Flujo
#include <iostream>
#include <string>
using namespace std;

string diamante(int n) {
    string resultado = "";
    for (int i = 1; i <= n; i++) {
        for (int j = 0; j < n - i; j++) resultado += " ";
        for (int j = 0; j < 2 * i - 1; j++) resultado += "*";
        resultado += "\n";
    }
    for (int i = n - 1; i >= 1; i--) {
        for (int j = 0; j < n - i; j++) resultado += " ";
        for (int j = 0; j < 2 * i - 1; j++) resultado += "*";
        resultado += "\n";
    }
    return resultado;
}

bool esPerfecto(int n) {
    if (n < 2) return false;
    int suma = 1;
    for (int i = 2; i <= n / 2; i++) {
        if (n % i == 0) suma += i;
    }
    return suma == n;
}

bool rangosColisionan(int a1, int a2, int b1, int b2) {
    return a1 <= b2 && b1 <= a2;
}

int contarPrimos(int n) {
    int cuenta = 0;
    for (int num = 2; num <= n; num++) {
        bool primo = true;
        for (int i = 2; i * i <= num; i++) {
            if (num % i == 0) { primo = false; break; }
        }
        if (primo) cuenta++;
    }
    return cuenta;
}

int main() {
    cout << "diamante 3:\n" << diamante(3);
    cout << "6 perfecto: " << esPerfecto(6) << endl;
    cout << "28 perfecto: " << esPerfecto(28) << endl;
    cout << "12 perfecto: " << esPerfecto(12) << endl;
    cout << "[1,5] y [3,7]: " << rangosColisionan(1, 5, 3, 7) << endl;
    cout << "[1,3] y [5,7]: " << rangosColisionan(1, 3, 5, 7) << endl;
    cout << "primos hasta 20: " << contarPrimos(20) << endl;
    return 0;
}
