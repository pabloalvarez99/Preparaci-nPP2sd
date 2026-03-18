// Ejercicios Mixtos - Arrays y Strings (todos los niveles)
#include <iostream>
#include <vector>
#include <string>
using namespace std;

// 1 (Basico): Retorna el elemento minimo del array
int minimoArray(int arr[], int n) {
    // TODO: implementar
    return 0;
}

// 2 (Basico): Cuenta cuantas veces aparece un caracter en el string
int contarCaracter(string s, char c) {
    // TODO: implementar
    return 0;
}

// 3 (Intermedio): Retorna true si el vector esta ordenado ascendentemente
bool estaOrdenado(vector<int> &v) {
    // TODO: implementar
    return false;
}

// 4 (Intermedio): Reemplaza todas las ocurrencias de old por nuevo en s
string reemplazar(string s, char viejo, char nuevo) {
    // TODO: implementar
    return "";
}

// 5 (Avanzado): Rota un string k posiciones a la izquierda
string rotarString(string s, int k) {
    // TODO: "abcde" rotado 2 -> "cdeab"
    return "";
}

// 6 (Avanzado): Retorna la segunda mayor ocurrencia en un array
int segundoMayor(int arr[], int n) {
    // TODO: implementar
    return 0;
}

// 7 (Extra): Verifica si un string tiene todos los caracteres unicos
bool caracteresUnicos(string s) {
    // TODO: implementar
    return false;
}

int main() {
    int arr[] = {4, 7, 2, 9, 1};
    cout << "minimoArray: " << minimoArray(arr, 5) << endl;
    cout << "contarCaracter(\"banana\",'a'): " << contarCaracter("banana", 'a') << endl;
    vector<int> v = {1, 2, 3, 4, 5};
    cout << "estaOrdenado: " << estaOrdenado(v) << endl;
    cout << "reemplazar(\"hola\",'o','0'): " << reemplazar("hola", 'o', '0') << endl;
    cout << "rotarString(\"abcde\",2): " << rotarString("abcde", 2) << endl;
    cout << "segundoMayor: " << segundoMayor(arr, 5) << endl;
    cout << "caracteresUnicos(\"abcde\"): " << caracteresUnicos("abcde") << endl;
    return 0;
}
