// Solucion Base - Structs, Enums y CRUD basico
#include <iostream>
#include <vector>
#include <string>
using namespace std;

enum Prioridad { BAJA, MEDIA, ALTA, URGENTE };
enum Estado { PENDIENTE, EN_PROGRESO, COMPLETADA, CANCELADA };
enum Categoria { TRABAJO, PERSONAL, ESTUDIO, SALUD };

struct Tarea {
    int id; string titulo; string descripcion;
    Prioridad prioridad; Estado estado;
    Categoria categoria; string fechaLimite;
};

string prioridadStr(Prioridad p) {
    switch (p) {
        case BAJA: return "BAJA"; case MEDIA: return "MEDIA";
        case ALTA: return "ALTA"; case URGENTE: return "URGENTE";
    }
    return "?";
}

string estadoStr(Estado e) {
    switch (e) {
        case PENDIENTE: return "PENDIENTE"; case EN_PROGRESO: return "EN_PROGRESO";
        case COMPLETADA: return "COMPLETADA"; case CANCELADA: return "CANCELADA";
    }
    return "?";
}

Tarea crearTarea(int id, string titulo, string desc, Prioridad p, Categoria c, string fecha) {
    return {id, titulo, desc, p, PENDIENTE, c, fecha};
}

void imprimirTarea(Tarea &t) {
    cout << "[" << t.id << "] " << t.titulo << " | " << prioridadStr(t.prioridad)
         << " | " << estadoStr(t.estado) << " | " << t.fechaLimite << endl;
}

void cambiarEstado(Tarea &t, Estado nuevoEstado) {
    t.estado = nuevoEstado;
}

Tarea& masUrgente(Tarea &a, Tarea &b) {
    return (a.prioridad >= b.prioridad) ? a : b;
}

int main() {
    Tarea t1 = crearTarea(1, "Estudiar C++", "Templates y STL", ALTA, ESTUDIO, "2026-04-01");
    Tarea t2 = crearTarea(2, "Hacer ejercicio", "Correr 5km", MEDIA, SALUD, "2026-03-20");

    imprimirTarea(t1);
    imprimirTarea(t2);

    cambiarEstado(t1, EN_PROGRESO);
    cout << "Estado t1: " << estadoStr(t1.estado) << endl;

    Tarea& urg = masUrgente(t1, t2);
    cout << "Mas urgente: " << urg.titulo << endl;
    return 0;
}
