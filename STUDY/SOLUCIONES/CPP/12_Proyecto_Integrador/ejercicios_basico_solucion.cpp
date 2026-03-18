// Solucion Basico - Clase GestorTareas con CRUD
#include <iostream>
#include <vector>
#include <string>
#include <algorithm>
using namespace std;

enum Prioridad { BAJA, MEDIA, ALTA, URGENTE };
enum Estado { PENDIENTE, EN_PROGRESO, COMPLETADA, CANCELADA };
enum Categoria { TRABAJO, PERSONAL, ESTUDIO, SALUD };

struct Tarea {
    int id; string titulo; string descripcion;
    Prioridad prioridad; Estado estado;
    Categoria categoria; string fechaLimite;
};

class GestorTareas {
    vector<Tarea> tareas;
    int siguienteId = 1;
public:
    Tarea crear(string titulo, string desc, Prioridad p, Categoria c, string fecha) {
        Tarea t = {siguienteId++, titulo, desc, p, PENDIENTE, c, fecha};
        tareas.push_back(t);
        return t;
    }

    Tarea* obtener(int id) {
        for (auto &t : tareas)
            if (t.id == id) return &t;
        return nullptr;
    }

    vector<Tarea>& listar() { return tareas; }

    bool eliminar(int id) {
        auto it = remove_if(tareas.begin(), tareas.end(),
            [id](Tarea &t){ return t.id == id; });
        if (it == tareas.end()) return false;
        tareas.erase(it, tareas.end());
        return true;
    }

    int cantidad() { return tareas.size(); }
};

int main() {
    GestorTareas gestor;

    gestor.crear("Estudiar templates", "Cap 10", ALTA, ESTUDIO, "2026-04-01");
    gestor.crear("Comprar comida", "Supermercado", BAJA, PERSONAL, "2026-03-20");
    gestor.crear("Entregar informe", "PP2", URGENTE, TRABAJO, "2026-03-25");

    cout << "Total: " << gestor.cantidad() << endl;

    auto* t = gestor.obtener(2);
    if (t) cout << "Tarea 2: " << t->titulo << endl;

    gestor.eliminar(2);
    cout << "Despues de eliminar: " << gestor.cantidad() << endl;

    for (auto &tarea : gestor.listar())
        cout << "[" << tarea.id << "] " << tarea.titulo << endl;
    return 0;
}
