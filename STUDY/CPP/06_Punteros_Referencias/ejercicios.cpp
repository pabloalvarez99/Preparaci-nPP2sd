// Ejercicios Mixtos - Punteros y Referencias (todos los niveles)
#include <iostream>
#include <memory>
using namespace std;

// 1 (Basico): Retorna el valor apuntado por ptr, o -1 si es nulo
int valorSeguro(int *ptr) {
    // TODO: implementar
    return -1;
}

// 2 (Basico): Pone a cero todos los elementos del array via puntero
void ponerACero(int *arr, int n) {
    // TODO: implementar con aritmetica de punteros
}

// 3 (Intermedio): Invierte un array in-place usando punteros
void invertirArray(int *arr, int n) {
    // TODO: usar dos punteros (inicio y fin) para intercambiar
}

// 4 (Intermedio): Retorna un nuevo array que es la concatenacion de a y b
int* concatenar(int *a, int na, int *b, int nb) {
    // TODO: crear array con new, copiar a y b, retornar
    return nullptr;
}

// 5 (Avanzado): Cuenta nodos en una lista enlazada
struct Nodo { int dato; Nodo *sig; };
int contarNodos(Nodo *cabeza) {
    // TODO: recorrer la lista contando nodos
    return 0;
}

// 6 (Avanzado): Transfiere ownership de un unique_ptr
unique_ptr<int> transferir(unique_ptr<int> ptr) {
    // TODO: duplicar el valor y retornar nuevo unique_ptr con el doble
    return nullptr;
}

// 7 (Extra): Funcion que recibe double pointer y asigna memoria
void asignarMemoria(int **ptr, int valor) {
    // TODO: *ptr = new int(valor)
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
