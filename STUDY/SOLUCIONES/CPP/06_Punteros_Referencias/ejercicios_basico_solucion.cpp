// Soluciones Basico - Punteros y Referencias
#include <iostream>
using namespace std;

void swapPunteros(int *a, int *b) {
    int temp = *a;
    *a = *b;
    *b = temp;
}

int sumaConPuntero(int *arr, int n) {
    int suma = 0;
    for (int i = 0; i < n; i++)
        suma += *(arr + i);
    return suma;
}

void mostrarSizeof() {
    cout << "sizeof(int*): " << sizeof(int*) << endl;
    cout << "sizeof(double*): " << sizeof(double*) << endl;
    cout << "sizeof(char*): " << sizeof(char*) << endl;
    cout << "sizeof(void*): " << sizeof(void*) << endl;
}

void duplicar(int &n) {
    n *= 2;
}

bool esValido(int *ptr) {
    return ptr != nullptr;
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
