// Proyecto Integrador - Basico: Clase GestorTareas con CRUD
#include <iostream>
#include <vector>
#include <string>
using namespace std;

enum Prioridad { BAJA, MEDIA, ALTA, URGENTE };
enum Estado { PENDIENTE, EN_PROGRESO, COMPLETADA, CANCELADA };
enum Categoria { TRABAJO, PERSONAL, ESTUDIO, SALUD };

struct Tarea {
    int id;
    string titulo;
    string descripcion;
    Prioridad prioridad;
    Estado estado;
    Categoria categoria;
    string fechaLimite;
};

class GestorTareas {
    vector<Tarea> tareas;
    int siguienteId = 1;
public:
    // TODO: Crear tarea y agregarla al vector, retornar la tarea creada
    Tarea crear(string titulo, string desc, Prioridad p, Categoria c, string fecha) {
        Tarea t;
        return t;
    }

    // TODO: Obtener tarea por id (retornar puntero, nullptr si no existe)
    Tarea* obtener(int id) {
        return nullptr;
    }

    // TODO: Listar todas las tareas (retornar referencia al vector)
    vector<Tarea>& listar() {
        return tareas;
    }

    // TODO: Eliminar tarea por id, retornar true si se elimino
    bool eliminar(int id) {
        return false;
    }

    // TODO: Retornar cantidad total de tareas
    int cantidad() {
        return 0;
    }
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
