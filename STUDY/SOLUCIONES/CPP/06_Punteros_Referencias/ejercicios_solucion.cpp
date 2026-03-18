// Soluciones Mixtas - Punteros y Referencias
#include <iostream>
#include <memory>
using namespace std;

int valorSeguro(int *ptr) {
    return (ptr != nullptr) ? *ptr : -1;
}

void ponerACero(int *arr, int n) {
    for (int i = 0; i < n; i++)
        *(arr + i) = 0;
}

void invertirArray(int *arr, int n) {
    int *inicio = arr;
    int *fin = arr + n - 1;
    while (inicio < fin) {
        int temp = *inicio;
        *inicio = *fin;
        *fin = temp;
        inicio++;
        fin--;
    }
}

int* concatenar(int *a, int na, int *b, int nb) {
    int *resultado = new int[na + nb];
    for (int i = 0; i < na; i++) resultado[i] = a[i];
    for (int i = 0; i < nb; i++) resultado[na + i] = b[i];
    return resultado;
}

struct Nodo { int dato; Nodo *sig; };
int contarNodos(Nodo *cabeza) {
    int cuenta = 0;
    while (cabeza) { cuenta++; cabeza = cabeza->sig; }
    return cuenta;
}

unique_ptr<int> transferir(unique_ptr<int> ptr) {
    if (!ptr) return nullptr;
    return make_unique<int>(*ptr * 2);
}

void asignarMemoria(int **ptr, int valor) {
    *ptr = new int(valor);
}

int main() {
    int x = 42;
    cout << "valorSeguro(&x): " << valorSeguro(&x) << endl;
    cout << "valorSeguro(null): " << valorSeguro(nullptr) << endl;

    int arr[] = {1, 2, 3, 4, 5};
    ponerACero(arr, 5);
    cout << "ponerACero: ";
    for (int i = 0; i < 5; i++) cout << arr[i] << " ";
    cout << endl;

    int arr2[] = {1, 2, 3, 4, 5};
    invertirArray(arr2, 5);
    cout << "invertirArray: ";
    for (int i = 0; i < 5; i++) cout << arr2[i] << " ";
    cout << endl;

    int a[] = {1, 2}, b[] = {3, 4, 5};
    int *c = concatenar(a, 2, b, 3);
    cout << "concatenar: ";
    if (c) { for (int i = 0; i < 5; i++) cout << c[i] << " "; }
    cout << endl;
    delete[] c;

    auto up = make_unique<int>(10);
    auto up2 = transferir(move(up));
    if (up2) cout << "transferir(10): " << *up2 << endl;

    int *ptr = nullptr;
    asignarMemoria(&ptr, 77);
    if (ptr) { cout << "asignarMemoria: " << *ptr << endl; delete ptr; }
    return 0;
}
