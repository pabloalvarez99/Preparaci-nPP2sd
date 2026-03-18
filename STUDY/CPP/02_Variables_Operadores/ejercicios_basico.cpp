// Ejercicios Basico - Variables y Operadores
#include <iostream>
#include <string>
using namespace std;

// Ejercicio 1: Retorna la suma de dos enteros
int sumar(int a, int b) {
    // TODO: retorna a + b
    return 0;
}

// Ejercicio 2: Retorna el valor de PI como constante double
double obtenerPI() {
    // TODO: declara const double PI = 3.14159 y retornalo
    return 0.0;
}

// Ejercicio 3: Retorna el resto de dividir a entre b
int resto(int a, int b) {
    // TODO: usa el operador %
    return 0;
}

// Ejercicio 4: Retorna true si a es mayor que b
bool esMayor(int a, int b) {
    // TODO: usa operador >
    return false;
}

// Ejercicio 5: Retorna true si ambas condiciones son true
bool ambosTrue(bool a, bool b) {
    // TODO: usa operador &&
    return false;
}

int main() {
    cout << "3 + 5: " << sumar(3, 5) << endl;
    cout << "PI: " << obtenerPI() << endl;
    cout << "10 % 3: " << resto(10, 3) << endl;
    cout << "5 > 3: " << esMayor(5, 3) << endl;
    cout << "true && false: " << ambosTrue(true, false) << endl;
    cout << "true && true: " << ambosTrue(true, true) << endl;
    return 0;
}
