// Soluciones Intermedio - Arrays y Strings
#include <iostream>
#include <vector>
#include <string>
using namespace std;

void ordenarVector(vector<int> &v) {
    int n = v.size();
    for (int i = 0; i < n - 1; i++)
        for (int j = 0; j < n - i - 1; j++)
            if (v[j] > v[j + 1]) swap(v[j], v[j + 1]);
}

vector<int> eliminarDuplicados(vector<int> v) {
    vector<int> resultado;
    for (int i = 0; i < (int)v.size(); i++)
        if (i == 0 || v[i] != v[i - 1]) resultado.push_back(v[i]);
    return resultado;
}

int busquedaBinaria(int arr[], int n, int objetivo) {
    int izq = 0, der = n - 1;
    while (izq <= der) {
        int mid = izq + (der - izq) / 2;
        if (arr[mid] == objetivo) return mid;
        if (arr[mid] < objetivo) izq = mid + 1;
        else der = mid - 1;
    }
    return -1;
}

string subcadena(string s, int inicio, int fin) {
    string resultado = "";
    for (int i = inicio; i <= fin && i < (int)s.length(); i++)
        resultado += s[i];
    return resultado;
}

vector<string> splitString(string s, char delim) {
    vector<string> partes;
    string actual = "";
    for (char c : s) {
        if (c == delim) {
            partes.push_back(actual);
            actual = "";
        } else {
            actual += c;
        }
    }
    partes.push_back(actual);
    return partes;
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
