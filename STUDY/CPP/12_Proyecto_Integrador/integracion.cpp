// Proyecto Integrador - Sistema Completo de Gestion de Tareas
#include <iostream>
#include <vector>
#include <map>
#include <fstream>
#include <sstream>
#include <functional>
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

// TODO: Implementar EventBus (on, emit)
class EventBus {
    map<string, vector<function<void(Tarea&)>>> subs;
public:
    void on(string evento, function<void(Tarea&)> cb) {}
    void emit(string evento, Tarea &t) {}
};

// TODO: Implementar Repository (CRUD + persistencia CSV)
class TareaRepository {
    vector<Tarea> tareas;
    int sigId = 1;
public:
    Tarea crear(string titulo, string desc, Prioridad p, Categoria c, string fecha) { Tarea t; return t; }
    Tarea* obtener(int id) { return nullptr; }
    bool eliminar(int id) { return false; }
    vector<Tarea>& todos() { return tareas; }
    void guardar(string archivo) {}
    void cargar(string archivo) {}
};

// TODO: Implementar TareaService (logica de negocio + eventos)
class TareaService {
    TareaRepository repo;
    EventBus bus;
public:
    void onEvento(string ev, function<void(Tarea&)> cb) {}
    Tarea crear(string titulo, string desc, Prioridad p, Categoria c, string fecha) { Tarea t; return t; }
    void completar(int id) {}
    void eliminar(int id) {}
    vector<Tarea> filtrar(function<bool(Tarea&)> pred) { return {}; }
    void ordenar(function<bool(Tarea&, Tarea&)> comp) {}
    map<string, int> estadisticas() { return {}; }
    void guardar(string arch) {}
    void cargar(string arch) {}
};

int main() {
    TareaService servicio;

    // Registrar eventos
    servicio.onEvento("creada", [](Tarea &t){ cout << "+ " << t.titulo << endl; });
    servicio.onEvento("completada", [](Tarea &t){ cout << "V " << t.titulo << endl; });

    // Crear tareas
    servicio.crear("Estudiar C++", "Cap 12", ALTA, ESTUDIO, "2026-04-01");
    servicio.crear("Comprar comida", "Super", BAJA, PERSONAL, "2026-03-20");
    servicio.crear("Entregar informe", "PP2", URGENTE, TRABAJO, "2026-03-25");
    servicio.crear("Correr", "5km", MEDIA, SALUD, "2026-03-22");

    // Completar y filtrar
    servicio.completar(1);
    auto pendientes = servicio.filtrar([](Tarea &t){ return t.estado == PENDIENTE; });
    cout << "Pendientes: " << pendientes.size() << endl;

    // Estadisticas
    auto stats = servicio.estadisticas();
    for (auto &[k, v] : stats) cout << k << ": " << v << endl;

    // Persistencia
    servicio.guardar("tareas_final.csv");
    cout << "Sistema guardado correctamente" << endl;
    return 0;
}
