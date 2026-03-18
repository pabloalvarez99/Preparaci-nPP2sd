// Solucion Avanzado - Templates y STL
#include <iostream>
#include <vector>
#include <string>
#include <algorithm>
#include <numeric>
#include <queue>
#include <cmath>
using namespace std;

template<typename T>
string formatear(T val) {
    return to_string(val);
}
template<>
string formatear<string>(string val) {
    return "\"" + val + "\"";
}

template<typename K, typename V>
struct Par {
    K clave;
    V valor;
    Par(K k, V v) : clave(k), valor(v) {}
    string toString() {
        return formatear(clave) + ": " + formatear(valor);
    }
};

vector<int> ordenarPorAbsoluto(vector<int> v) {
    sort(v.begin(), v.end(), [](int a, int b){ return abs(a) < abs(b); });
    return v;
}

int extraerMenor(vector<int> &nums) {
    priority_queue<int, vector<int>, greater<int>> pq;
    for (int x : nums) pq.push(x);
    return pq.top();
}

int sumaCuadrados(vector<int> &v) {
    vector<int> cuadrados(v.size());
    transform(v.begin(), v.end(), cuadrados.begin(), [](int x){ return x * x; });
    return accumulate(cuadrados.begin(), cuadrados.end(), 0);
}

int main() {
    cout << "formatear(42): " << formatear(42) << endl;
    cout << "formatear(3.14): " << formatear(3.14) << endl;
    cout << "formatear(hola): " << formatear(string("hola")) << endl;

    Par<string, int> p("edad", 25);
    cout << "par: " << p.toString() << endl;

    vector<int> v = {3, -7, 2, -1, 5};
    auto ord = ordenarPorAbsoluto(v);
    cout << "por absoluto: ";
    for (int x : ord) cout << x << " ";
    cout << endl;

    vector<int> nums = {5, 2, 8, 1, 9};
    cout << "menor: " << extraerMenor(nums) << endl;

    vector<int> datos = {1, 2, 3, 4};
    cout << "suma cuadrados: " << sumaCuadrados(datos) << endl;
    return 0;
}
