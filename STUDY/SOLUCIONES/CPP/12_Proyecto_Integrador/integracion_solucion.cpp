// Solucion Integracion - Sistema Completo de Gestion de Tareas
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

string estadoStr(Estado e) {
    switch (e) {
        case PENDIENTE: return "PENDIENTE"; case EN_PROGRESO: return "EN_PROGRESO";
        case COMPLETADA: return "COMPLETADA"; case CANCELADA: return "CANCELADA";
    }
    return "?";
}

class EventBus {
    map<string, vector<function<void(Tarea&)>>> subs;
public:
    void on(string evento, function<void(Tarea&)> cb) { subs[evento].push_back(cb); }
    void emit(string evento, Tarea &t) {
        if (subs.count(evento))
            for (auto &cb : subs[evento]) cb(t);
    }
};

class TareaRepository {
    vector<Tarea> tareas;
    int sigId = 1;
public:
    Tarea crear(string titulo, string desc, Prioridad p, Categoria c, string fecha) {
        Tarea t = {sigId++, titulo, desc, p, PENDIENTE, c, fecha};
        tareas.push_back(t);
        return t;
    }

    Tarea* obtener(int id) {
        for (auto &t : tareas) if (t.id == id) return &t;
        return nullptr;
    }

    bool eliminar(int id) {
        auto it = remove_if(tareas.begin(), tareas.end(),
            [id](Tarea &t){ return t.id == id; });
        if (it == tareas.end()) return false;
        tareas.erase(it, tareas.end());
        return true;
    }

    vector<Tarea>& todos() { return tareas; }

    void guardar(string archivo) {
        ofstream out(archivo);
        for (auto &t : tareas)
            out << t.id << "," << t.titulo << "," << t.descripcion << ","
                << (int)t.prioridad << "," << (int)t.estado << ","
                << (int)t.categoria << "," << t.fechaLimite << endl;
    }

    void cargar(string archivo) {
        tareas.clear();
        ifstream in(archivo);
        string linea;
        while (getline(in, linea)) {
            stringstream ss(linea);
            string c;
            Tarea t;
            getline(ss, c, ','); t.id = stoi(c);
            getline(ss, t.titulo, ',');
            getline(ss, t.descripcion, ',');
            getline(ss, c, ','); t.prioridad = (Prioridad)stoi(c);
            getline(ss, c, ','); t.estado = (Estado)stoi(c);
            getline(ss, c, ','); t.categoria = (Categoria)stoi(c);
            getline(ss, t.fechaLimite);
            tareas.push_back(t);
            if (t.id >= sigId) sigId = t.id + 1;
        }
    }
};

class TareaService {
    TareaRepository repo;
    EventBus bus;
public:
    void onEvento(string ev, function<void(Tarea&)> cb) { bus.on(ev, cb); }

    Tarea crear(string titulo, string desc, Prioridad p, Categoria c, string fecha) {
        auto t = repo.crear(titulo, desc, p, c, fecha);
        bus.emit("creada", t);
        return t;
    }

    void completar(int id) {
        auto* t = repo.obtener(id);
        if (t) { t->estado = COMPLETADA; bus.emit("completada", *t); }
    }

    void eliminar(int id) { repo.eliminar(id); }

    vector<Tarea> filtrar(function<bool(Tarea&)> pred) {
        vector<Tarea> res;
        for (auto &t : repo.todos()) if (pred(t)) res.push_back(t);
        return res;
    }

    void ordenar(function<bool(Tarea&, Tarea&)> comp) {
        sort(repo.todos().begin(), repo.todos().end(), comp);
    }

    map<string, int> estadisticas() {
        map<string, int> stats;
        for (auto &t : repo.todos()) stats[estadoStr(t.estado)]++;
        return stats;
    }

    void guardar(string arch) { repo.guardar(arch); }
    void cargar(string arch) { repo.cargar(arch); }
};

int main() {
    TareaService servicio;

    servicio.onEvento("creada", [](Tarea &t){ cout << "+ " << t.titulo << endl; });
    servicio.onEvento("completada", [](Tarea &t){ cout << "V " << t.titulo << endl; });

    servicio.crear("Estudiar C++", "Cap 12", ALTA, ESTUDIO, "2026-04-01");
    servicio.crear("Comprar comida", "Super", BAJA, PERSONAL, "2026-03-20");
    servicio.crear("Entregar informe", "PP2", URGENTE, TRABAJO, "2026-03-25");
    servicio.crear("Correr", "5km", MEDIA, SALUD, "2026-03-22");

    servicio.completar(1);
    auto pendientes = servicio.filtrar([](Tarea &t){ return t.estado == PENDIENTE; });
    cout << "Pendientes: " << pendientes.size() << endl;

    auto stats = servicio.estadisticas();
    for (auto &[k, v] : stats) cout << k << ": " << v << endl;

    servicio.guardar("tareas_final.csv");
    cout << "Sistema guardado correctamente" << endl;
    return 0;
}
