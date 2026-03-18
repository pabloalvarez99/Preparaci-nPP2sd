// Ejercicios Intermedio - Control de Flujo
#include <iostream>
#include <string>
using namespace std;

// Ejercicio 1: Retorna "Fizz" si n%3==0, "Buzz" si n%5==0,
// "FizzBuzz" si ambos, o el numero como string
string fizzBuzz(int n) {
    // TODO: usa if/else if con las condiciones
    return "";
}

// Ejercicio 2: Retorna la tabla de multiplicar de n como string
// Formato: "n x 1 = r\n" hasta "n x 10 = r\n"
string tablaMultiplicar(int n) {
    // TODO: usa un bucle for del 1 al 10
    return "";
}

// Ejercicio 3: Retorna el factorial de n (n!)
long factorial(int n) {
    // TODO: usa while o for, multiplica acumulando
    return 0;
}

// Ejercicio 4: Retorna true si n es primo
bool esPrimo(int n) {
    // TODO: verifica divisibilidad del 2 a sqrt(n)
    return false;
}

// Ejercicio 5: Retorna el indice de valor en el array, o -1 si no esta
// arr tiene tamano tam
int buscarEnArray(int arr[], int tam, int valor) {
    // TODO: recorre con for, retorna indice si encuentra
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
