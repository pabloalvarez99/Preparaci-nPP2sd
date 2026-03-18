// Ejercicios Intermedio - Funciones
#include <iostream>
using namespace std;

// Ejercicio 1: Retorna el factorial de n (recursivo)
long factorial(int n) {
    // TODO: implementar recursivamente (0! = 1)
    return 0;
}

// Ejercicio 2: Retorna el n-esimo numero de Fibonacci (recursivo)
int fibonacci(int n) {
    // TODO: fib(0)=0, fib(1)=1, fib(n)=fib(n-1)+fib(n-2)
    return 0;
}

// Ejercicio 3: Retorna base elevado a exponente (recursivo, exp >= 0)
long potencia(int base, int exp) {
    // TODO: implementar sin usar pow()
    return 0;
}

// Ejercicio 4: Retorna el Maximo Comun Divisor (algoritmo de Euclides)
int mcd(int a, int b) {
    // TODO: implementar MCD recursivo
    return 0;
}

// Ejercicio 5: Retorna la cantidad de digitos de n
int contarDigitos(int n) {
    // TODO: implementar (n puede ser negativo, 0 tiene 1 digito)
    return 0;
}

int main() {
    cout << "factorial(5): " << factorial(5) << endl;
    cout << "fibonacci(7): " << fibonacci(7) << endl;
    cout << "potencia(2,10): " << potencia(2, 10) << endl;
    cout << "mcd(48,18): " << mcd(48, 18) << endl;
    cout << "contarDigitos(-1234): " << contarDigitos(-1234) << endl;
    return 0;
}
