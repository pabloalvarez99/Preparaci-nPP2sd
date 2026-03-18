// Ejercicios Avanzado - Control de Flujo
#include <iostream>
#include <string>
using namespace std;

// Ejercicio 1: Retorna la fila n del triangulo de Pascal como string
// Ej: fila 0 = "1", fila 3 = "1 3 3 1"
string filaPascal(int n) {
    // TODO: usa la formula combinatoria o genera iterativamente
    return "";
}

// Ejercicio 2: Ordena un array de enteros con burbuja (modifica in-place)
void ordenarBurbuja(int arr[], int tam) {
    // TODO: doble for, compara adyacentes e intercambia
}

// Ejercicio 3: Retorna el n-esimo numero de Fibonacci (iterativo)
// fib(0)=0, fib(1)=1, fib(2)=1, fib(3)=2...
long fibonacci(int n) {
    // TODO: usa while con dos variables para anterior y actual
    return 0;
}

// Ejercicio 4: Retorna el nombre del dia segun numero (1=Lunes...7=Domingo)
// Usa switch/case
string nombreDia(int dia) {
    // TODO: switch con 7 cases
    return "";
}

int main() {
    cout << "pascal 0: " << filaPascal(0) << endl;
    cout << "pascal 4: " << filaPascal(4) << endl;
    int arr[] = {5, 2, 8, 1, 9};
    ordenarBurbuja(arr, 5);
    cout << "ordenado: ";
    for (int i = 0; i < 5; i++) cout << arr[i] << " ";
    cout << endl;
    cout << "fib(10): " << fibonacci(10) << endl;
    cout << "dia 3: " << nombreDia(3) << endl;
    cout << "dia 7: " << nombreDia(7) << endl;
    return 0;
}
