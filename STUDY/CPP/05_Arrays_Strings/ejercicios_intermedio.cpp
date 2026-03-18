// Ejercicios Intermedio - Arrays y Strings
#include <iostream>
#include <vector>
#include <string>
using namespace std;

// Ejercicio 1: Ordena un vector de enteros (bubble sort)
void ordenarVector(vector<int> &v) {
    // TODO: implementar bubble sort
}

// Ejercicio 2: Elimina duplicados de un vector ordenado, retorna nuevo vector
vector<int> eliminarDuplicados(vector<int> v) {
    // TODO: implementar
    return {};
}

// Ejercicio 3: Busqueda binaria en array ordenado. Retorna indice o -1
int busquedaBinaria(int arr[], int n, int objetivo) {
    // TODO: implementar
    return -1;
}

// Ejercicio 4: Retorna la subcadena entre las posiciones inicio y fin (inclusive)
string subcadena(string s, int inicio, int fin) {
    // TODO: implementar sin usar substr()
    return "";
}

// Ejercicio 5: Divide un string por un delimitador, retorna vector de strings
vector<string> splitString(string s, char delim) {
    // TODO: implementar
    return {};
}

int main() {
    vector<int> v = {5, 2, 8, 1, 9};
    ordenarVector(v);
    cout << "ordenarVector: ";
    for (int x : v) cout << x << " ";
    cout << endl;

    vector<int> d = {1, 1, 2, 3, 3, 5};
    auto r = eliminarDuplicados(d);
    cout << "eliminarDuplicados: ";
    for (int x : r) cout << x << " ";
    cout << endl;

    int arr[] = {1, 3, 5, 7, 9, 11};
    cout << "busquedaBinaria(7): " << busquedaBinaria(arr, 6, 7) << endl;
    cout << "subcadena(\"abcdef\",1,3): " << subcadena("abcdef", 1, 3) << endl;

    auto partes = splitString("uno,dos,tres", ',');
    cout << "splitString: ";
    for (auto &p : partes) cout << "[" << p << "] ";
    cout << endl;
    return 0;
}
