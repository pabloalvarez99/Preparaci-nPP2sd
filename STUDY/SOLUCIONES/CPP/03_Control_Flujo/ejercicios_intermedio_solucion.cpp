// Solucion Intermedio - Control de Flujo
#include <iostream>
#include <string>
using namespace std;

string fizzBuzz(int n) {
    if (n % 15 == 0) return "FizzBuzz";
    if (n % 3 == 0) return "Fizz";
    if (n % 5 == 0) return "Buzz";
    return to_string(n);
}

string tablaMultiplicar(int n) {
    string resultado = "";
    for (int i = 1; i <= 10; i++) {
        resultado += to_string(n) + " x " + to_string(i) +
                     " = " + to_string(n * i) + "\n";
    }
    return resultado;
}

long factorial(int n) {
    long resultado = 1;
    for (int i = 2; i <= n; i++) resultado *= i;
    return resultado;
}

bool esPrimo(int n) {
    if (n < 2) return false;
    for (int i = 2; i * i <= n; i++) {
        if (n % i == 0) return false;
    }
    return true;
}

int buscarEnArray(int arr[], int tam, int valor) {
    for (int i = 0; i < tam; i++) {
        if (arr[i] == valor) return i;
    }
    return -1;
}

int main() {
    cout << "fizz(3): " << fizzBuzz(3) << endl;
    cout << "fizz(5): " << fizzBuzz(5) << endl;
    cout << "fizz(15): " << fizzBuzz(15) << endl;
    cout << "fizz(7): " << fizzBuzz(7) << endl;
    cout << "tabla 3:\n" << tablaMultiplicar(3);
    cout << "5! = " << factorial(5) << endl;
    cout << "7 primo: " << esPrimo(7) << endl;
    cout << "4 primo: " << esPrimo(4) << endl;
    int arr[] = {10, 20, 30, 40, 50};
    cout << "buscar 30: " << buscarEnArray(arr, 5, 30) << endl;
    cout << "buscar 99: " << buscarEnArray(arr, 5, 99) << endl;
    return 0;
}
