// Solucion Avanzado - Control de Flujo
#include <iostream>
#include <string>
using namespace std;

string filaPascal(int n) {
    string resultado = "";
    int val = 1;
    for (int k = 0; k <= n; k++) {
        if (k > 0) resultado += " ";
        resultado += to_string(val);
        val = val * (n - k) / (k + 1);
    }
    return resultado;
}

void ordenarBurbuja(int arr[], int tam) {
    for (int i = 0; i < tam - 1; i++) {
        for (int j = 0; j < tam - 1 - i; j++) {
            if (arr[j] > arr[j + 1]) {
                int temp = arr[j];
                arr[j] = arr[j + 1];
                arr[j + 1] = temp;
            }
        }
    }
}

long fibonacci(int n) {
    if (n <= 0) return 0;
    if (n == 1) return 1;
    long a = 0, b = 1;
    for (int i = 2; i <= n; i++) {
        long temp = a + b;
        a = b;
        b = temp;
    }
    return b;
}

string nombreDia(int dia) {
    switch (dia) {
        case 1: return "Lunes";
        case 2: return "Martes";
        case 3: return "Miercoles";
        case 4: return "Jueves";
        case 5: return "Viernes";
        case 6: return "Sabado";
        case 7: return "Domingo";
        default: return "Invalido";
    }
}

int main() {
    cout << "pascal 0: " << filaPascal(0) << endl;
    cout << "pascal 4: " << filaPascal(4) << endl;
    int arr[] = {5, 2, 8, 1, 9};
    ordenarBurbuja(arr, 5);
    cout << "ordenado: ";
    for (int i = 0; i < 5; i++) cout << arr[i] << " ";
    cout << endl;
    cout << "fib(10): " << fibonacci(10) << endl;
    cout << "dia 3: " << nombreDia(3) << endl;
    cout << "dia 7: " << nombreDia(7) << endl;
    return 0;
}
