// Soluciones Basico - Arrays y Strings
#include <iostream>
#include <string>
using namespace std;

int sumaArray(int arr[], int n) {
    int suma = 0;
    for (int i = 0; i < n; i++) suma += arr[i];
    return suma;
}

double promedioArray(int arr[], int n) {
    int suma = 0;
    for (int i = 0; i < n; i++) suma += arr[i];
    return (double)suma / n;
}

int encontrarMaximo(int arr[], int n) {
    int max = arr[0];
    for (int i = 1; i < n; i++)
        if (arr[i] > max) max = arr[i];
    return max;
}

string invertirString(string s) {
    string resultado = "";
    for (int i = s.length() - 1; i >= 0; i--)
        resultado += s[i];
    return resultado;
}

int contarVocales(string s) {
    int cuenta = 0;
    for (char c : s) {
        c = tolower(c);
        if (c == 'a' || c == 'e' || c == 'i' || c == 'o' || c == 'u')
            cuenta++;
    }
    return cuenta;
}

int main() {
    int arr[] = {4, 7, 2, 9, 1};
    cout << "sumaArray: " << sumaArray(arr, 5) << endl;
    cout << "promedioArray: " << promedioArray(arr, 5) << endl;
    cout << "encontrarMaximo: " << encontrarMaximo(arr, 5) << endl;
    cout << "invertirString(\"hola\"): " << invertirString("hola") << endl;
    cout << "contarVocales(\"murcielago\"): " << contarVocales("murcielago") << endl;
    return 0;
}
