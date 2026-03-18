// Solucion Avanzado - EventBus, Notificaciones, Vencimientos
#include <iostream>
#include <vector>
#include <map>
#include <functional>
#include <algorithm>
#include <string>
using namespace std;

enum Prioridad { BAJA, MEDIA, ALTA, URGENTE };
enum Estado { PENDIENTE, EN_PROGRESO, COMPLETADA, CANCELADA };

struct Tarea {
    int id; string titulo; Prioridad prioridad;
    Estado estado; string fechaLimite;
};

using Callback = function<void(string, Tarea&)>;

class EventBus {
    map<string, vector<Callback>> listeners;
public:
    void on(string evento, Callback cb) {
        listeners[evento].push_back(cb);
    }
    void emit(string evento, Tarea &t) {
        if (listeners.count(evento))
            for (auto &cb : listeners[evento]) cb(evento, t);
    }
};

class Notificador {
public:
    void onCrear(string evento, Tarea &t) {
        cout << "[NOTIF] Tarea creada: " << t.titulo << endl;
    }
    void onCompletar(string evento, Tarea &t) {
        cout << "[NOTIF] Tarea completada: " << t.titulo << endl;
    }
};

class VerificadorVencimientos {
public:
    vector<Tarea> verificar(vector<Tarea> &tareas, string fechaActual) {
        vector<Tarea> vencidas;
        for (auto &t : tareas)
            if (t.estado == PENDIENTE && t.fechaLimite < fechaActual)
                vencidas.push_back(t);
        return vencidas;
    }
};

class GestorConEventos {
    vector<Tarea> tareas;
    EventBus bus;
    int sigId = 1;
public:
    void onEvento(string evento, Callback cb) { bus.on(evento, cb); }

    Tarea crear(string titulo, Prioridad p, string fecha) {
        Tarea t = {sigId++, titulo, "", p, PENDIENTE, fecha};
        tareas.push_back(t);
        bus.emit("tarea_creada", t);
        return t;
    }

    void completar(int id) {
        for (auto &t : tareas) {
            if (t.id == id) {
                t.estado = COMPLETADA;
                bus.emit("tarea_completada", t);
                return;
            }
        }
    }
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
