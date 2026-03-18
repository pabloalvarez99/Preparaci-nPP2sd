// Solucion Basico - Entorno y Tipos Basicos
#include <iostream>
#include <string>
using namespace std;

int tamanoInt() {
    return sizeof(int);
}

bool esMayuscula(char c) {
    return c >= 'A' && c <= 'Z';
}

int longitudString(string texto) {
    return texto.length();
}

bool esPositivo(double n) {
    return n > 0;
}

int tamanoDouble() {
    return sizeof(double);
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
