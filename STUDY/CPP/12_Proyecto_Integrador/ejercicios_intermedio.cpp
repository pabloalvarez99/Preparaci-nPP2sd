// Proyecto Integrador - Intermedio: Filtros, Ordenamiento, Estadisticas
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

// Ejercicio 1: Filtrar tareas por estado
vector<Tarea> filtrarPorEstado(vector<Tarea> &tareas, Estado estado) {
    // TODO: retornar vector con tareas que tengan ese estado
    return {};
}

// Ejercicio 2: Filtrar por prioridad minima (>= prioridad dada)
vector<Tarea> filtrarPorPrioridad(vector<Tarea> &tareas, Prioridad minima) {
    // TODO: retornar tareas con prioridad >= minima
    return {};
}

// Ejercicio 3: Ordenar tareas por prioridad (mayor primero)
void ordenarPorPrioridad(vector<Tarea> &tareas) {
    // TODO: usar sort con comparator
}

// Ejercicio 4: Buscar tarea por titulo (busqueda parcial)
Tarea* buscarPorTitulo(vector<Tarea> &tareas, string texto) {
    // TODO: retornar primera tarea cuyo titulo contenga el texto
    return nullptr;
}

// Ejercicio 5: Estadisticas - contar tareas por estado
map<string, int> estadisticas(vector<Tarea> &tareas) {
    // TODO: retornar mapa con conteo por cada estado
    map<string, int> stats;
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
