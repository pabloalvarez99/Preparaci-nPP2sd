// Ejercicios Avanzado - Arrays y Strings
#include <iostream>
#include <vector>
#include <string>
using namespace std;

// Ejercicio 1: Rota un array k posiciones a la derecha
void rotarArray(int arr[], int n, int k) {
    // TODO: implementar (modifica el array in-place)
}

// Ejercicio 2: Merge de dos arrays ordenados en uno nuevo ordenado
vector<int> mergeOrdenado(int a[], int na, int b[], int nb) {
    // TODO: implementar merge de dos arrays ordenados
    return {};
}

// Ejercicio 3: Retorna true si dos strings son anagramas
bool esAnagrama(string a, string b) {
    // TODO: implementar (mismas letras, distinto orden)
    return false;
}

// Ejercicio 4: Compresion RLE: "aaabbc" -> "a3b2c1"
string compresionRLE(string s) {
    // TODO: implementar Run-Length Encoding
    return "";
}

// Ejercicio 5: Retorna true si el string es un palindromo
bool esPalindromo(string s) {
    // TODO: implementar (ignorar mayusculas)
    return false;
}

int main() {
    int arr[] = {1, 2, 3, 4, 5};
    rotarArray(arr, 5, 2);
    cout << "rotarArray(k=2): ";
    for (int i = 0; i < 5; i++) cout << arr[i] << " ";
    cout << endl;

    int a[] = {1, 3, 5}, b[] = {2, 4, 6};
    auto m = mergeOrdenado(a, 3, b, 3);
    cout << "mergeOrdenado: ";
    for (int x : m) cout << x << " ";
    cout << endl;

    cout << "esAnagrama(\"amor\",\"roma\"): " << esAnagrama("amor", "roma") << endl;
    cout << "compresionRLE(\"aaabbc\"): " << compresionRLE("aaabbc") << endl;
    cout << "esPalindromo(\"Anita lava la tina\"): " << esPalindromo("anitalavalatina") << endl;
    return 0;
}
