// Solucion Basico - Templates y STL
#include <iostream>
#include <vector>
#include <map>
#include <algorithm>
using namespace std;

template<typename T>
T mayor(T a, T b) {
    return (a > b) ? a : b;
}

template<typename T>
void intercambiar(T &a, T &b) {
    T temp = a;
    a = b;
    b = temp;
}

int menorOrdenado(vector<int> v) {
    sort(v.begin(), v.end());
    return v.front();
}

int buscarEnMapa(map<string,int> &m, string clave) {
    auto it = m.find(clave);
    return (it != m.end()) ? it->second : -1;
}

template<typename T>
int contarElementos(vector<T> &v) {
    int count = 0;
    for (auto it = v.begin(); it != v.end(); ++it) count++;
    return count;
}

int main() {
    cout << "mayor(3,5): " << mayor(3, 5) << endl;
    cout << "mayor(3.2,1.5): " << mayor(3.2, 1.5) << endl;

    int a = 10, b = 20;
    intercambiar(a, b);
    cout << "intercambiar(10,20): a=" << a << " b=" << b << endl;

    vector<int> v = {5, 2, 8, 1, 9};
    cout << "menorOrdenado: " << menorOrdenado(v) << endl;

    map<string,int> m = {{"alfa",1}, {"beta",2}};
    cout << "buscar 'beta': " << buscarEnMapa(m, "beta") << endl;
    cout << "buscar 'gamma': " << buscarEnMapa(m, "gamma") << endl;

    cout << "contarElementos: " << contarElementos(v) << endl;
    return 0;
}
