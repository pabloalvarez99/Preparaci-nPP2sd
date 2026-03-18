// Solucion Mixtos - Templates y STL
#include <iostream>
#include <vector>
#include <map>
#include <set>
#include <algorithm>
#include <numeric>
using namespace std;

template<typename T>
T minimo(T a, T b) {
    return (a < b) ? a : b;
}

int sumarVector(vector<int> &v) {
    return accumulate(v.begin(), v.end(), 0);
}

template<typename T>
vector<T> invertir(vector<T> v) {
    reverse(v.begin(), v.end());
    return v;
}

map<char, int> frecuencias(string &texto) {
    map<char, int> freq;
    for (char c : texto) freq[c]++;
    return freq;
}

template<typename T, typename Func>
vector<T> aplicar(vector<T> v, Func f) {
    transform(v.begin(), v.end(), v.begin(), f);
    return v;
}

vector<int> mezclarOrdenados(vector<int> &a, vector<int> &b) {
    vector<int> resultado(a.size() + b.size());
    merge(a.begin(), a.end(), b.begin(), b.end(), resultado.begin());
    return resultado;
}

template<typename T>
bool tieneDuplicados(vector<T> v) {
    sort(v.begin(), v.end());
    return adjacent_find(v.begin(), v.end()) != v.end();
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
