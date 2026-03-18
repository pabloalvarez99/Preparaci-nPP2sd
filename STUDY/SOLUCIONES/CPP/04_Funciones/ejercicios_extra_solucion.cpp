// Soluciones Extra - Funciones
#include <iostream>
#include <map>
#include <functional>
using namespace std;

map<int, long> cache;
long fibMemo(int n) {
    if (n <= 0) return 0;
    if (n == 1) return 1;
    if (cache.count(n)) return cache[n];
    cache[n] = fibMemo(n - 1) + fibMemo(n - 2);
    return cache[n];
}

template <typename T>
T sumaVar(T valor) {
    return valor;
}

template <typename T, typename... Args>
T sumaVar(T primero, Args... resto) {
    return primero + sumaVar(resto...);
}

void procesar(int a, int b, int (*operacion)(int, int),
              void (*callback)(int)) {
    int resultado = operacion(a, b);
    callback(resultado);
}

int multiplicar(int a, int b) { return a * b; }
void mostrar(int r) { cout << "Resultado: " << r << endl; }

long combinaciones(int n, int k) {
    if (k == 0 || k == n) return 1;
    return combinaciones(n - 1, k - 1) + combinaciones(n - 1, k);
}

int main() {
    cout << "fibMemo(40): " << fibMemo(40) << endl;
    cout << "sumaVar(1,2,3,4,5): " << sumaVar(1, 2, 3, 4, 5) << endl;
    cout << "procesar(6,7,multiplicar,mostrar): ";
    procesar(6, 7, multiplicar, mostrar);
    cout << "combinaciones(10,3): " << combinaciones(10, 3) << endl;
    return 0;
}
