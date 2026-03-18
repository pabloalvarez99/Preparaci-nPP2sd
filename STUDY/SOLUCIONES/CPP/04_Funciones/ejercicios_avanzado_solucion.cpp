// Soluciones Avanzado - Funciones
#include <iostream>
#include <string>
using namespace std;

int suma(int a, int b) {
    return a + b;
}

double suma(double a, double b) {
    return a + b;
}

int suma(int a, int b, int c) {
    return a + b + c;
}

string saludo(string nombre = "Mundo", int edad = 0) {
    string s = "Hola, " + nombre + "!";
    if (edad > 0) s += " Tienes " + to_string(edad) + " anios.";
    return s;
}

template <typename T>
T mayor(T a, T b) {
    return (a > b) ? a : b;
}

int aplicar(int (*func)(int), int valor) {
    return func(valor);
}

int doble(int n) { return n * 2; }
int triple(int n) { return n * 3; }

int main() {
    cout << "suma(3,4): " << suma(3, 4) << endl;
    cout << "suma(1.5,2.5): " << suma(1.5, 2.5) << endl;
    cout << "suma(1,2,3): " << suma(1, 2, 3) << endl;
    cout << "saludo(): " << saludo() << endl;
    cout << "saludo(\"Pablo\",25): " << saludo("Pablo", 25) << endl;
    cout << "mayor(7,3): " << mayor(7, 3) << endl;
    cout << "mayor(2.1,5.9): " << mayor(2.1, 5.9) << endl;
    cout << "aplicar(doble,5): " << aplicar(doble, 5) << endl;
    cout << "aplicar(triple,5): " << aplicar(triple, 5) << endl;
    return 0;
}
