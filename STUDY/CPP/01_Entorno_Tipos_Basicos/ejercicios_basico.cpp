// Ejercicios Basico - Entorno y Tipos Basicos
#include <iostream>
#include <string>
using namespace std;

// Ejercicio 1: Retorna el sizeof de un int en bytes
int tamanoInt() {
    // TODO: usa sizeof(int)
    return 0;
}

// Ejercicio 2: Retorna true si el char es una letra mayuscula
bool esMayuscula(char c) {
    // TODO: verifica rango A-Z
    return false;
}

// Ejercicio 3: Retorna la longitud de un string
int longitudString(string texto) {
    // TODO: usa .length() o .size()
    return 0;
}

// Ejercicio 4: Retorna true si el numero es positivo
bool esPositivo(double n) {
    // TODO: compara con 0
    return false;
}

// Ejercicio 5: Retorna el sizeof de un double en bytes
int tamanoDouble() {
    // TODO: usa sizeof(double)
    return 0;
}

int main() {
    cout << "sizeof int: " << tamanoInt() << endl;
    cout << "A es mayuscula: " << esMayuscula('A') << endl;
    cout << "z es mayuscula: " << esMayuscula('z') << endl;
    cout << "longitud 'hola': " << longitudString("hola") << endl;
    cout << "3.14 es positivo: " << esPositivo(3.14) << endl;
    cout << "-5 es positivo: " << esPositivo(-5) << endl;
    cout << "sizeof double: " << tamanoDouble() << endl;
    return 0;
}
