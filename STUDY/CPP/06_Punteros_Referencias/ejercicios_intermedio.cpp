// Ejercicios Intermedio - Punteros y Referencias
#include <iostream>
using namespace std;

// Ejercicio 1: Crea un array dinamico de n enteros, lo llena con 0..n-1
// Retorna el puntero al array (el llamador debe hacer delete[])
int* crearArray(int n) {
    // TODO: usar new, llenar con 0,1,2..n-1, retornar
    return nullptr;
}

// Ejercicio 2: Copia n elementos de src a dst usando punteros
void copiarArray(int *dst, int *src, int n) {
    // TODO: copiar elemento a elemento usando aritmetica de punteros
}

// Ejercicio 3: Aplica una funcion a cada elemento del array
void aplicarACadaUno(int *arr, int n, int (*func)(int)) {
    // TODO: para cada elemento, arr[i] = func(arr[i])
}

int doble(int n) { return n * 2; }

// Ejercicio 4: Retorna un puntero al elemento maximo del array
int* punteroAlMaximo(int *arr, int n) {
    // TODO: retornar la direccion del elemento mayor
    return nullptr;
}

// Ejercicio 5: Imprime un array usando referencia constante
// (recibe referencia a puntero para no copiar)
void imprimirSeguro(const int *arr, int n) {
    // TODO: imprimir los elementos sin modificarlos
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
