// Solucion Intermedio - Templates y STL
#include <iostream>
#include <vector>
#include <map>
#include <set>
#include <algorithm>
using namespace std;

template<typename T>
class Pila {
    vector<T> datos;
public:
    void push(T val) { datos.push_back(val); }
    T pop() {
        if (datos.empty()) return T();
        T val = datos.back();
        datos.pop_back();
        return val;
    }
    T top() { return datos.empty() ? T() : datos.back(); }
    bool vacia() { return datos.empty(); }
};

template<typename T>
int busquedaBinaria(vector<T> &v, T objetivo) {
    int lo = 0, hi = v.size() - 1;
    while (lo <= hi) {
        int mid = lo + (hi - lo) / 2;
        if (v[mid] == objetivo) return mid;
        else if (v[mid] < objetivo) lo = mid + 1;
        else hi = mid - 1;
    }
    return -1;
}

vector<int> filtrarImpares(vector<int> v) {
    v.erase(remove_if(v.begin(), v.end(), [](int x){ return x % 2 == 0; }), v.end());
    return v;
}

map<int, vector<string>> agruparPorLongitud(vector<string> &palabras) {
    map<int, vector<string>> resultado;
    for (auto &p : palabras) resultado[p.size()].push_back(p);
    return resultado;
}

set<int> unionSets(set<int> &a, set<int> &b) {
    set<int> resultado(a.begin(), a.end());
    resultado.insert(b.begin(), b.end());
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
