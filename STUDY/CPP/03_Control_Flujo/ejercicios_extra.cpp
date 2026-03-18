// Ejercicios Extra - Control de Flujo
#include <iostream>
#include <string>
using namespace std;

// Ejercicio 1: Retorna un diamante de asteriscos como string
// Para n=3: "  *\n ***\n*****\n ***\n  *\n"
string diamante(int n) {
    // TODO: dos bucles: uno crece, otro decrece. Usa espacios y *
    return "";
}

// Ejercicio 2: Retorna true si n es un numero perfecto
// (la suma de sus divisores propios es igual a n, ej: 6 = 1+2+3)
bool esPerfecto(int n) {
    // TODO: busca divisores del 1 a n/2, suma y compara
    return false;
}

// Ejercicio 3: Retorna true si los rangos [a1,a2] y [b1,b2] se solapan
bool rangosColisionan(int a1, int a2, int b1, int b2) {
    // TODO: a1 <= b2 && b1 <= a2
    return false;
}

// Ejercicio 4: Cuenta cuantos numeros primos hay entre 2 y n (inclusive)
int contarPrimos(int n) {
    // TODO: itera y comprueba cada numero
    return 0;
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
