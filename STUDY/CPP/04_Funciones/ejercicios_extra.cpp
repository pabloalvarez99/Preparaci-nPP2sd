// Ejercicios Extra - Funciones
#include <iostream>
#include <map>
#include <functional>
using namespace std;

// Ejercicio 1: Fibonacci con memoizacion (usa un map como cache)
map<int, long> cache;
long fibMemo(int n) {
    // TODO: si n esta en cache, retornarlo; sino calcular, guardar y retornar
    return 0;
}

// Ejercicio 2: Suma variadica usando templates (suma N argumentos)
// Caso base
template <typename T>
T sumaVar(T valor) {
    // TODO: retornar el valor (caso base)
    return 0;
}
// Caso recursivo
template <typename T, typename... Args>
T sumaVar(T primero, Args... resto) {
    // TODO: sumar primero + sumaVar(resto...)
    return 0;
}

// Ejercicio 3: Patron callback - ejecuta una operacion y llama al callback
void procesar(int a, int b, int (*operacion)(int, int),
              void (*callback)(int)) {
    // TODO: calcular resultado = operacion(a,b), luego llamar callback(resultado)
}

int multiplicar(int a, int b) { return a * b; }
void mostrar(int r) { cout << "Resultado: " << r << endl; }

// Ejercicio 4: Combinaciones C(n,k) recursivo
long combinaciones(int n, int k) {
    // TODO: C(n,0)=C(n,n)=1, C(n,k)=C(n-1,k-1)+C(n-1,k)
    return 0;
}

int main() {
    cout << "fibMemo(40): " << fibMemo(40) << endl;
    cout << "sumaVar(1,2,3,4,5): " << sumaVar(1, 2, 3, 4, 5) << endl;
    cout << "procesar(6,7,multiplicar,mostrar): ";
    procesar(6, 7, multiplicar, mostrar);
    cout << "combinaciones(10,3): " << combinaciones(10, 3) << endl;
    return 0;
}
