// Ejercicios Basico - Funciones
#include <iostream>
using namespace std;

// Ejercicio 1: Retorna el cuadrado de n
int cuadrado(int n) {
    // TODO: implementar
    return 0;
}

// Ejercicio 2: Retorna el valor absoluto de n
int absoluto(int n) {
    // TODO: implementar (sin usar abs())
    return 0;
}

// Ejercicio 3: Retorna el mayor de tres enteros
int maxDeTres(int a, int b, int c) {
    // TODO: implementar
    return 0;
}

// Ejercicio 4: Intercambia dos enteros usando referencias
void intercambiar(int &a, int &b) {
    // TODO: implementar swap por referencia
}

// Ejercicio 5: Retorna true si el caracter es una vocal (a,e,i,o,u)
bool esVocal(char c) {
    // TODO: implementar (considerar mayusculas y minusculas)
    return false;
}

int main() {
    cout << "cuadrado(5): " << cuadrado(5) << endl;
    cout << "absoluto(-7): " << absoluto(-7) << endl;
    cout << "maxDeTres(3,9,5): " << maxDeTres(3, 9, 5) << endl;

    int x = 10, y = 20;
    intercambiar(x, y);
    cout << "intercambiar(10,20): x=" << x << " y=" << y << endl;

    cout << "esVocal('a'): " << esVocal('a') << endl;
    cout << "esVocal('z'): " << esVocal('z') << endl;
    return 0;
}
