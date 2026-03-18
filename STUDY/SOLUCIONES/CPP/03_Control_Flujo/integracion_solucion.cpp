// Solucion Integracion - Mini Juego de Adivinanza
#include <iostream>
#include <string>
using namespace std;

string compararIntento(int intento, int secreto) {
    if (intento > secreto) return "Alto";
    if (intento < secreto) return "Bajo";
    return "Correcto";
}

string calificar(int intentos) {
    if (intentos <= 3) return "Excelente";
    if (intentos <= 6) return "Bien";
    return "Sigue practicando";
}

bool enRango(int n, int min, int max) {
    return n >= min && n <= max;
}

int contarAltos(int intentos[], int tam, int secreto) {
    int cuenta = 0;
    for (int i = 0; i < tam; i++) {
        if (intentos[i] > secreto) cuenta++;
    }
    return cuenta;
}

string textoMenu(int opcion) {
    switch (opcion) {
        case 1: return "Jugar";
        case 2: return "Stats";
        case 3: return "Salir";
        default: return "Opcion invalida";
    }
}

int main() {
    cout << "=== Juego de Adivinanza ===" << endl;
    int secreto = 42;
    cout << compararIntento(50, secreto) << endl;
    cout << compararIntento(30, secreto) << endl;
    cout << compararIntento(42, secreto) << endl;
    cout << "2 intentos: " << calificar(2) << endl;
    cout << "5 intentos: " << calificar(5) << endl;
    cout << "50 en [1,100]: " << enRango(50, 1, 100) << endl;
    int arr[] = {50, 30, 60, 20, 45};
    cout << "altos: " << contarAltos(arr, 5, secreto) << endl;
    cout << "menu 1: " << textoMenu(1) << endl;
    cout << "menu 3: " << textoMenu(3) << endl;
    return 0;
}
