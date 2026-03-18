// Soluciones Mixtas - Arrays y Strings
#include <iostream>
#include <vector>
#include <string>
using namespace std;

int minimoArray(int arr[], int n) {
    int min = arr[0];
    for (int i = 1; i < n; i++)
        if (arr[i] < min) min = arr[i];
    return min;
}

int contarCaracter(string s, char c) {
    int cuenta = 0;
    for (char ch : s) if (ch == c) cuenta++;
    return cuenta;
}

bool estaOrdenado(vector<int> &v) {
    for (int i = 1; i < (int)v.size(); i++)
        if (v[i] < v[i - 1]) return false;
    return true;
}

string reemplazar(string s, char viejo, char nuevo) {
    for (char &c : s) if (c == viejo) c = nuevo;
    return s;
}

string rotarString(string s, int k) {
    k = k % s.length();
    return s.substr(k) + s.substr(0, k);
}

int segundoMayor(int arr[], int n) {
    int primero = -2147483648, segundo = -2147483648;
    for (int i = 0; i < n; i++) {
        if (arr[i] > primero) { segundo = primero; primero = arr[i]; }
        else if (arr[i] > segundo && arr[i] != primero) segundo = arr[i];
    }
    return segundo;
}

bool caracteresUnicos(string s) {
    for (int i = 0; i < (int)s.length(); i++)
        for (int j = i + 1; j < (int)s.length(); j++)
            if (s[i] == s[j]) return false;
    return true;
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
