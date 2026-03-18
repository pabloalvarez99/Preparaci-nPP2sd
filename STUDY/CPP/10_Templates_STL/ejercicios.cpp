// Ejercicios Mixtos - Templates y STL
#include <iostream>
#include <vector>
#include <map>
#include <algorithm>
#include <numeric>
using namespace std;

// Ejercicio 1 (basico): Template minimo de dos valores
template<typename T>
T minimo(T a, T b) {
    // TODO: retornar el menor
    return a;
}

// Ejercicio 2 (basico): Sumar elementos de un vector<int>
int sumarVector(vector<int> &v) {
    // TODO: usar accumulate
    return 0;
}

// Ejercicio 3 (intermedio): Invertir un vector generico
template<typename T>
vector<T> invertir(vector<T> v) {
    // TODO: usar reverse() y retornar
    return v;
}

// Ejercicio 4 (intermedio): Frecuencia de caracteres en un string
map<char, int> frecuencias(string &texto) {
    // TODO: contar cada caracter en un map
    map<char, int> freq;
    return freq;
}

// Ejercicio 5 (avanzado): Template que aplica una funcion a cada elemento
template<typename T, typename Func>
vector<T> aplicar(vector<T> v, Func f) {
    // TODO: usar transform con f sobre v
    return v;
}

// Ejercicio 6 (avanzado): Merge de dos vectores ordenados
vector<int> mezclarOrdenados(vector<int> &a, vector<int> &b) {
    // TODO: usar merge() de <algorithm>
    vector<int> resultado;
    return resultado;
}

// Ejercicio 7 (extra): Template que detecta si un vector contiene duplicados
template<typename T>
bool tieneDuplicados(vector<T> v) {
    // TODO: usar set o sort+adjacent_find para detectar
    return false;
}

int main() {
    cout << "minimo(3,7): " << minimo(3, 7) << endl;

    vector<int> v = {1, 2, 3, 4, 5};
    cout << "sumar: " << sumarVector(v) << endl;

    auto inv = invertir(v);
    cout << "invertir: ";
    for (int x : inv) cout << x << " ";
    cout << endl;

    string txt = "hola mundo";
    auto freq = frecuencias(txt);
    cout << "freq 'o': " << freq['o'] << endl;

    auto dobles = aplicar(v, [](int x){ return x * 2; });
    cout << "dobles: ";
    for (int x : dobles) cout << x << " ";
    cout << endl;

    vector<int> a = {1, 3, 5}, b = {2, 4, 6};
    auto m = mezclarOrdenados(a, b);
    cout << "mezclar: ";
    for (int x : m) cout << x << " ";
    cout << endl;

    vector<int> dup = {1, 2, 3, 2};
    cout << "duplicados: " << tieneDuplicados(dup) << endl;
    return 0;
}
