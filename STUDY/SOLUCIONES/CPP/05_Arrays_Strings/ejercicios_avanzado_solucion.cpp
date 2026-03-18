// Soluciones Avanzado - Arrays y Strings
#include <iostream>
#include <vector>
#include <string>
#include <algorithm>
using namespace std;

void rotarArray(int arr[], int n, int k) {
    k = k % n;
    // Invertir todo, luego las dos partes
    auto invertir = [](int a[], int inicio, int fin) {
        while (inicio < fin) { swap(a[inicio++], a[fin--]); }
    };
    invertir(arr, 0, n - 1);
    invertir(arr, 0, k - 1);
    invertir(arr, k, n - 1);
}

vector<int> mergeOrdenado(int a[], int na, int b[], int nb) {
    vector<int> resultado;
    int i = 0, j = 0;
    while (i < na && j < nb) {
        if (a[i] <= b[j]) resultado.push_back(a[i++]);
        else resultado.push_back(b[j++]);
    }
    while (i < na) resultado.push_back(a[i++]);
    while (j < nb) resultado.push_back(b[j++]);
    return resultado;
}

bool esAnagrama(string a, string b) {
    if (a.length() != b.length()) return false;
    sort(a.begin(), a.end());
    sort(b.begin(), b.end());
    return a == b;
}

string compresionRLE(string s) {
    string resultado = "";
    int i = 0;
    while (i < (int)s.length()) {
        char c = s[i];
        int cuenta = 0;
        while (i < (int)s.length() && s[i] == c) { cuenta++; i++; }
        resultado += c + to_string(cuenta);
    }
    return resultado;
}

bool esPalindromo(string s) {
    int izq = 0, der = s.length() - 1;
    while (izq < der) {
        if (tolower(s[izq]) != tolower(s[der])) return false;
        izq++; der--;
    }
    return true;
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
    cout << "esPalindromo(\"anitalavalatina\"): " << esPalindromo("anitalavalatina") << endl;
    return 0;
}
