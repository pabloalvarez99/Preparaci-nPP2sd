// Integracion - Mini Juego de Adivinanza
// Combina if/else, while, switch, contadores
#include <iostream>
#include <string>
using namespace std;

// Retorna "Alto", "Bajo" o "Correcto" comparando intento con secreto
string compararIntento(int intento, int secreto) {
    // TODO: if intento > secreto "Alto", < "Bajo", == "Correcto"
    return "";
}

// Retorna la calificacion segun numero de intentos
// 1-3: "Excelente", 4-6: "Bien", 7+: "Sigue practicando"
string calificar(int intentos) {
    // TODO: usa if/else if
    return "";
}

// Retorna true si el numero esta en rango [min, max]
bool enRango(int n, int min, int max) {
    // TODO: verifica con operadores relacionales
    return false;
}

// Cuenta cuantos intentos de un array son mayores que el secreto
int contarAltos(int intentos[], int tam, int secreto) {
    // TODO: recorre con for, cuenta con if
    return 0;
}

// Retorna el texto del menu segun opcion: 1=Jugar, 2=Stats, 3=Salir
string textoMenu(int opcion) {
    // TODO: usa switch
    return "";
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
