// Proyecto Integrador - Base: Structs, Enums y CRUD basico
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
    string fechaLimite; // formato "YYYY-MM-DD"
};

// Ejercicio 1: Convertir enum Prioridad a string
string prioridadStr(Prioridad p) {
    // TODO: retornar "BAJA", "MEDIA", "ALTA" o "URGENTE"
    return "";
}

// Ejercicio 2: Convertir enum Estado a string
string estadoStr(Estado e) {
    // TODO: retornar string correspondiente
    return "";
}

// Ejercicio 3: Crear una tarea con los datos dados
Tarea crearTarea(int id, string titulo, string desc, Prioridad p, Categoria c, string fecha) {
    // TODO: crear y retornar Tarea con estado PENDIENTE por defecto
    Tarea t;
    return t;
}

// Ejercicio 4: Imprimir tarea formateada
void imprimirTarea(Tarea &t) {
    // TODO: imprimir id, titulo, prioridad, estado, fecha
}

// Ejercicio 5: Cambiar estado de una tarea
void cambiarEstado(Tarea &t, Estado nuevoEstado) {
    // TODO: actualizar el estado de la tarea
}

// Ejercicio 6: Comparar prioridad de dos tareas (retorna la mas urgente)
Tarea& masUrgente(Tarea &a, Tarea &b) {
    // TODO: retornar la tarea con mayor prioridad
    return a;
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
