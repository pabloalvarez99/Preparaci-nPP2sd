// Solucion Intermedio - Filtros, Ordenamiento, Estadisticas
#include <iostream>
#include <vector>
#include <map>
#include <algorithm>
using namespace std;

enum Prioridad { BAJA, MEDIA, ALTA, URGENTE };
enum Estado { PENDIENTE, EN_PROGRESO, COMPLETADA, CANCELADA };
enum Categoria { TRABAJO, PERSONAL, ESTUDIO, SALUD };

struct Tarea {
    int id; string titulo; Prioridad prioridad;
    Estado estado; Categoria categoria; string fechaLimite;
};

string estadoStr(Estado e) {
    switch (e) {
        case PENDIENTE: return "PENDIENTE"; case EN_PROGRESO: return "EN_PROGRESO";
        case COMPLETADA: return "COMPLETADA"; case CANCELADA: return "CANCELADA";
    }
    return "?";
}

vector<Tarea> filtrarPorEstado(vector<Tarea> &tareas, Estado estado) {
    vector<Tarea> res;
    for (auto &t : tareas)
        if (t.estado == estado) res.push_back(t);
    return res;
}

vector<Tarea> filtrarPorPrioridad(vector<Tarea> &tareas, Prioridad minima) {
    vector<Tarea> res;
    for (auto &t : tareas)
        if (t.prioridad >= minima) res.push_back(t);
    return res;
}

void ordenarPorPrioridad(vector<Tarea> &tareas) {
    sort(tareas.begin(), tareas.end(),
        [](Tarea &a, Tarea &b){ return a.prioridad > b.prioridad; });
}

Tarea* buscarPorTitulo(vector<Tarea> &tareas, string texto) {
    for (auto &t : tareas)
        if (t.titulo.find(texto) != string::npos) return &t;
    return nullptr;
}

map<string, int> estadisticas(vector<Tarea> &tareas) {
    map<string, int> stats;
    for (auto &t : tareas) stats[estadoStr(t.estado)]++;
    return stats;
}

int main() {
    vector<Tarea> tareas = {
        {1, "Estudiar", ALTA, PENDIENTE, ESTUDIO, "2026-04-01"},
        {2, "Comprar", BAJA, COMPLETADA, PERSONAL, "2026-03-20"},
        {3, "Informe", URGENTE, PENDIENTE, TRABAJO, "2026-03-25"},
        {4, "Correr", MEDIA, EN_PROGRESO, SALUD, "2026-03-22"},
        {5, "Leer libro", BAJA, PENDIENTE, PERSONAL, "2026-04-10"}
    };

    auto pend = filtrarPorEstado(tareas, PENDIENTE);
    cout << "Pendientes: " << pend.size() << endl;

    auto altas = filtrarPorPrioridad(tareas, ALTA);
    cout << "Prioridad >= ALTA: " << altas.size() << endl;

    ordenarPorPrioridad(tareas);
    cout << "Mas urgente: " << tareas[0].titulo << endl;

    auto* found = buscarPorTitulo(tareas, "Estud");
    if (found) cout << "Encontrada: " << found->titulo << endl;

    auto stats = estadisticas(tareas);
    for (auto &[k, v] : stats) cout << k << ": " << v << endl;
    return 0;
}
