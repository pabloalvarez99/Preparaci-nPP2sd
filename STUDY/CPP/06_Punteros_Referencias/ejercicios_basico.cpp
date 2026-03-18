// Ejercicios Basico - Punteros y Referencias
#include <iostream>
using namespace std;

// Ejercicio 1: Intercambia dos enteros usando punteros
void swapPunteros(int *a, int *b) {
    // TODO: intercambiar los valores apuntados por a y b
}

// Ejercicio 2: Suma los elementos de un array usando puntero
int sumaConPuntero(int *arr, int n) {
    // TODO: recorrer el array con aritmetica de punteros y sumar
    return 0;
}

// Ejercicio 3: Muestra el tamano de distintos tipos de punteros
void mostrarSizeof() {
    // TODO: imprimir sizeof de int*, double*, char*, void*
    cout << "TODO: implementar" << endl;
}

// Ejercicio 4: Duplica el valor usando referencia
void duplicar(int &n) {
    // TODO: multiplicar n por 2
}

// Ejercicio 5: Retorna true si el puntero es valido (no nulo)
bool esValido(int *ptr) {
    // TODO: verificar si ptr no es nullptr
    return false;
}

int main() {
    int a = 5, b = 10;
    swapPunteros(&a, &b);
    cout << "swapPunteros(5,10): a=" << a << " b=" << b << endl;

    int arr[] = {1, 2, 3, 4, 5};
    cout << "sumaConPuntero: " << sumaConPuntero(arr, 5) << endl;

    mostrarSizeof();

    int x = 7;
    duplicar(x);
    cout << "duplicar(7): " << x << endl;

    int *ptr = &a;
    int *nulo = nullptr;
    cout << "esValido(ptr): " << esValido(ptr) << endl;
    cout << "esValido(nullptr): " << esValido(nulo) << endl;
    return 0;
}
