// Integracion - Gestor de Estudiantes Generico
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

// TODO: Implementar clase template GestorEstudiantes
template<typename T>
class Gestor {
    vector<T> elementos;
public:
    // TODO: agregar elemento
    void agregar(T elem) {}

    // TODO: buscar por criterio (recibe lambda), retorna puntero o nullptr
    template<typename Pred>
    T* buscar(Pred criterio) { return nullptr; }

    // TODO: ordenar por criterio (recibe lambda comparador)
    template<typename Comp>
    void ordenar(Comp comp) {}

    // TODO: filtrar por criterio, retorna vector con elementos que cumplen
    template<typename Pred>
    vector<T> filtrar(Pred pred) { return {}; }

    // TODO: aplicar funcion a cada elemento, retorna vector de resultados
    template<typename Func, typename R>
    vector<R> mapear(Func f) { return {}; }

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

    // Buscar por nombre
    auto* est = g.buscar([](Estudiante &e){ return e.nombre == "Maria"; });
    if (est) cout << "Encontrado: " << est->nombre << " " << est->promedio << endl;

    // Ordenar por promedio descendente
    g.ordenar([](Estudiante &a, Estudiante &b){ return a.promedio > b.promedio; });
    cout << "Mejor promedio: " << g.todos()[0].nombre << endl;

    // Filtrar por carrera
    auto info = g.filtrar([](Estudiante &e){ return e.carrera == "Informatica"; });
    cout << "Informatica: " << info.size() << " estudiantes" << endl;

    // Promedio general
    double suma = 0;
    for (auto &e : g.todos()) suma += e.promedio;
    cout << "Promedio general: " << suma / g.cantidad() << endl;
    return 0;
}
