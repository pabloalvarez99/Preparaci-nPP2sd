// Solucion Integracion - Gestor de Estudiantes Generico
#include <iostream>
#include <vector>
#include <map>
#include <algorithm>
#include <numeric>
using namespace std;

struct Estudiante {
    string nombre;
    double promedio;
    string carrera;
};

template<typename T>
class Gestor {
    vector<T> elementos;
public:
    void agregar(T elem) { elementos.push_back(elem); }

    template<typename Pred>
    T* buscar(Pred criterio) {
        for (auto &e : elementos)
            if (criterio(e)) return &e;
        return nullptr;
    }

    template<typename Comp>
    void ordenar(Comp comp) {
        sort(elementos.begin(), elementos.end(), comp);
    }

    template<typename Pred>
    vector<T> filtrar(Pred pred) {
        vector<T> resultado;
        for (auto &e : elementos)
            if (pred(e)) resultado.push_back(e);
        return resultado;
    }

    template<typename Func, typename R>
    vector<R> mapear(Func f) {
        vector<R> resultado;
        for (auto &e : elementos) resultado.push_back(f(e));
        return resultado;
    }

    int cantidad() { return elementos.size(); }
    vector<T>& todos() { return elementos; }
};

int main() {
    Gestor<Estudiante> g;
    g.agregar({"Ana", 9.2, "Informatica"});
    g.agregar({"Luis", 7.5, "Matematica"});
    g.agregar({"Maria", 8.8, "Informatica"});
    g.agregar({"Carlos", 6.3, "Fisica"});

    cout << "Total: " << g.cantidad() << endl;

    auto* est = g.buscar([](Estudiante &e){ return e.nombre == "Maria"; });
    if (est) cout << "Encontrado: " << est->nombre << " " << est->promedio << endl;

    g.ordenar([](Estudiante &a, Estudiante &b){ return a.promedio > b.promedio; });
    cout << "Mejor promedio: " << g.todos()[0].nombre << endl;

    auto info = g.filtrar([](Estudiante &e){ return e.carrera == "Informatica"; });
    cout << "Informatica: " << info.size() << " estudiantes" << endl;

    double suma = 0;
    for (auto &e : g.todos()) suma += e.promedio;
    cout << "Promedio general: " << suma / g.cantidad() << endl;
    return 0;
}
