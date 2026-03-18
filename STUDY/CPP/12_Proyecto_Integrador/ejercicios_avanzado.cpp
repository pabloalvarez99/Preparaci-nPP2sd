// Proyecto Integrador - Avanzado: EventBus, Notificaciones, Vencimientos
#include <iostream>
#include <vector>
#include <map>
#include <functional>
#include <string>
using namespace std;

enum Prioridad { BAJA, MEDIA, ALTA, URGENTE };
enum Estado { PENDIENTE, EN_PROGRESO, COMPLETADA, CANCELADA };

struct Tarea {
    int id; string titulo; Prioridad prioridad;
    Estado estado; string fechaLimite;
};

// Ejercicio 1: Sistema de eventos simple
using Callback = function<void(string, Tarea&)>;

class EventBus {
    map<string, vector<Callback>> listeners;
public:
    // TODO: suscribir callback a un evento
    void on(string evento, Callback cb) {}
    // TODO: emitir evento, llamar todos los callbacks registrados
    void emit(string evento, Tarea &t) {}
};

// Ejercicio 2: Observer de notificaciones
class Notificador {
public:
    // TODO: imprimir notificacion cuando se crea/completa/elimina tarea
    void onCrear(string evento, Tarea &t) {}
    void onCompletar(string evento, Tarea &t) {}
};

// Ejercicio 3: Verificador de vencimientos
class VerificadorVencimientos {
public:
    // TODO: recibe fecha actual y vector de tareas
    // retorna las tareas pendientes cuya fecha ya paso
    vector<Tarea> verificar(vector<Tarea> &tareas, string fechaActual) {
        return {};
    }
};

// Ejercicio 4: Gestor con eventos integrado
class GestorConEventos {
    vector<Tarea> tareas;
    EventBus bus;
    int sigId = 1;
public:
    // TODO: registrar listener
    void onEvento(string evento, Callback cb) {}
    // TODO: crear tarea y emitir "tarea_creada"
    Tarea crear(string titulo, Prioridad p, string fecha) { Tarea t; return t; }
    // TODO: completar tarea y emitir "tarea_completada"
    void completar(int id) {}
};

int main() {
    GestorConEventos gestor;

    gestor.onEvento("tarea_creada", [](string ev, Tarea &t) {
        cout << "NOTIF: Nueva tarea '" << t.titulo << "'" << endl;
    });
    gestor.onEvento("tarea_completada", [](string ev, Tarea &t) {
        cout << "NOTIF: Completada '" << t.titulo << "'" << endl;
    });

    gestor.crear("Estudiar", ALTA, "2026-04-01");
    gestor.crear("Informe", URGENTE, "2026-03-15");
    gestor.completar(1);

    vector<Tarea> ts = {
        {1, "Vencida", ALTA, PENDIENTE, "2026-03-10"},
        {2, "Vigente", MEDIA, PENDIENTE, "2026-12-01"}
    };
    VerificadorVencimientos vv;
    auto vencidas = vv.verificar(ts, "2026-03-17");
    cout << "Vencidas: " << vencidas.size() << endl;
    return 0;
}
