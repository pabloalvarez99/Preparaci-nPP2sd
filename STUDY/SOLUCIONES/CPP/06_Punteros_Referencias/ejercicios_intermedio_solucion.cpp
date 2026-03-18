// Soluciones Intermedio - Punteros y Referencias
#include <iostream>
using namespace std;

int* crearArray(int n) {
    int *arr = new int[n];
    for (int i = 0; i < n; i++) arr[i] = i;
    return arr;
}

void copiarArray(int *dst, int *src, int n) {
    for (int i = 0; i < n; i++)
        *(dst + i) = *(src + i);
}

void aplicarACadaUno(int *arr, int n, int (*func)(int)) {
    for (int i = 0; i < n; i++)
        arr[i] = func(arr[i]);
}

int doble(int n) { return n * 2; }

int* punteroAlMaximo(int *arr, int n) {
    int *max = arr;
    for (int i = 1; i < n; i++)
        if (*(arr + i) > *max) max = arr + i;
    return max;
}

void imprimirSeguro(const int *arr, int n) {
    for (int i = 0; i < n; i++)
        cout << *(arr + i) << " ";
}

int main() {
    int *arr = crearArray(5);
    cout << "crearArray(5): ";
    for (int i = 0; i < 5; i++) cout << arr[i] << " ";
    cout << endl;

    int copia[5];
    copiarArray(copia, arr, 5);
    cout << "copiarArray: ";
    for (int i = 0; i < 5; i++) cout << copia[i] << " ";
    cout << endl;

    aplicarACadaUno(arr, 5, doble);
    cout << "aplicarACadaUno(doble): ";
    for (int i = 0; i < 5; i++) cout << arr[i] << " ";
    cout << endl;

    int datos[] = {3, 7, 1, 9, 4};
    int *pMax = punteroAlMaximo(datos, 5);
    cout << "punteroAlMaximo: " << *pMax << endl;

    cout << "imprimirSeguro: ";
    imprimirSeguro(datos, 5);
    cout << endl;

    delete[] arr;
    return 0;
}
