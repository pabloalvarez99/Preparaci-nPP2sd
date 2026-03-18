// Ejercicios Intermedio - Templates y STL
#include <iostream>
#include <vector>
#include <map>
#include <set>
#include <algorithm>
using namespace std;

// Ejercicio 1: Template de clase Pila con push, pop, top, vacia
template<typename T>
class Pila {
    vector<T> datos;
public:
    void push(T val) { /* TODO: agregar al final */ }
    T pop() { /* TODO: quitar y retornar ultimo, o T() si vacia */ return T(); }
    T top() { /* TODO: retornar ultimo sin quitar */ return T(); }
    bool vacia() { /* TODO: retornar si esta vacia */ return true; }
};

// Ejercicio 2: Template busqueda binaria en vector ordenado
template<typename T>
int busquedaBinaria(vector<T> &v, T objetivo) {
    // TODO: retornar indice del objetivo, o -1 si no existe
    return -1;
}

// Ejercicio 3: Filtrar pares de un vector (retornar solo impares)
vector<int> filtrarImpares(vector<int> v) {
    // TODO: usar remove_if + erase para quitar pares, retornar resultado
    return v;
}

// Ejercicio 4: Agrupar palabras por su longitud en un map<int, vector<string>>
map<int, vector<string>> agruparPorLongitud(vector<string> &palabras) {
    // TODO: crear mapa donde clave=longitud, valor=vector de palabras
    map<int, vector<string>> resultado;
    return resultado;
}

// Ejercicio 5: Union de dos sets
set<int> unionSets(set<int> &a, set<int> &b) {
    // TODO: retornar un set con todos los elementos de a y b
    set<int> resultado;
    return resultado;
}

int main() {
    Pila<int> p;
    p.push(10); p.push(20); p.push(30);
    cout << "top: " << p.top() << endl;
    cout << "pop: " << p.pop() << endl;
    cout << "vacia: " << p.vacia() << endl;

    vector<int> v = {1, 3, 5, 7, 9, 11};
    cout << "buscar 7: " << busquedaBinaria(v, 7) << endl;
    cout << "buscar 4: " << busquedaBinaria(v, 4) << endl;

    vector<int> nums = {1, 2, 3, 4, 5, 6};
    auto imp = filtrarImpares(nums);
    cout << "impares: ";
    for (int x : imp) cout << x << " ";
    cout << endl;

    vector<string> pals = {"sol", "luna", "mar", "cielo", "rio"};
    auto grupos = agruparPorLongitud(pals);
    for (auto &[len, ws] : grupos) {
        cout << len << ": ";
        for (auto &w : ws) cout << w << " ";
        cout << endl;
    }

    set<int> sa = {1, 2, 3}, sb = {3, 4, 5};
    auto u = unionSets(sa, sb);
    cout << "union: ";
    for (int x : u) cout << x << " ";
    cout << endl;
    return 0;
}
