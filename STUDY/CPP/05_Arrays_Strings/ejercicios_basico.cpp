// Ejercicios Basico - Arrays y Strings
#include <iostream>
#include <string>
using namespace std;

// Ejercicio 1: Retorna la suma de todos los elementos del array
int sumaArray(int arr[], int n) {
    // TODO: implementar
    return 0;
}

// Ejercicio 2: Retorna el promedio de los elementos (como double)
double promedioArray(int arr[], int n) {
    // TODO: implementar
    return 0.0;
}

// Ejercicio 3: Retorna el valor maximo del array
int encontrarMaximo(int arr[], int n) {
    // TODO: implementar
    return 0;
}

// Ejercicio 4: Retorna el string invertido
string invertirString(string s) {
    // TODO: implementar (sin usar reverse())
    return "";
}

// Ejercicio 5: Retorna la cantidad de vocales en el string
int contarVocales(string s) {
    // TODO: implementar
    return 0;
}

int main() {
    int arr[] = {4, 7, 2, 9, 1};
    cout << "sumaArray: " << sumaArray(arr, 5) << endl;
    cout << "promedioArray: " << promedioArray(arr, 5) << endl;
    cout << "encontrarMaximo: " << encontrarMaximo(arr, 5) << endl;
    cout << "invertirString(\"hola\"): " << invertirString("hola") << endl;
    cout << "contarVocales(\"murcielago\"): " << contarVocales("murcielago") << endl;
    return 0;
}
