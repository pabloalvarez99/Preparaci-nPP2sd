// Proyecto Integrador - Extra: Serializacion CSV y Reportes
#include <iostream>
#include <fstream>
#include <sstream>
#include <vector>
#include <map>
using namespace std;

enum Prioridad { BAJA, MEDIA, ALTA, URGENTE };
enum Estado { PENDIENTE, EN_PROGRESO, COMPLETADA, CANCELADA };
enum Categoria { TRABAJO, PERSONAL, ESTUDIO, SALUD };

struct Tarea {
    int id; string titulo; string descripcion;
    Prioridad prioridad; Estado estado;
    Categoria categoria; string fechaLimite;
};

// Ejercicio 1: Exportar vector de tareas a CSV
void exportarCSV(string archivo, vector<Tarea> &tareas) {
    // TODO: escribir cabecera + cada tarea como linea CSV
    // formato: id,titulo,descripcion,prioridad,estado,categoria,fecha
}

// Ejercicio 2: Importar tareas desde CSV
vector<Tarea> importarCSV(string archivo) {
    // TODO: leer CSV, parsear cada linea, retornar vector de tareas
    return {};
}

// Ejercicio 3: Generar reporte de texto
string generarReporte(vector<Tarea> &tareas) {
    // TODO: retornar string con resumen:
    // Total, por estado, por prioridad, por categoria
    return "";
}

// Ejercicio 4: Exportar reporte a archivo
void exportarReporte(string archivo, vector<Tarea> &tareas) {
    // TODO: generar reporte y escribirlo a archivo
}

// Ejercicio 5: Backup - copiar CSV con timestamp en nombre
bool crearBackup(string archivoOriginal) {
    // TODO: copiar archivo a "backup_YYYYMMDD_original.csv"
    return false;
}

int main() {
    vector<Tarea> tareas = {
        {1, "Estudiar", "Templates", ALTA, PENDIENTE, ESTUDIO, "2026-04-01"},
        {2, "Comprar", "Super", BAJA, COMPLETADA, PERSONAL, "2026-03-20"},
        {3, "Informe", "PP2", URGENTE, EN_PROGRESO, TRABAJO, "2026-03-25"},
        {4, "Correr", "5km", MEDIA, PENDIENTE, SALUD, "2026-03-22"}
    };

    exportarCSV("tareas.csv", tareas);
    cout << "CSV exportado" << endl;

    auto importadas = importarCSV("tareas.csv");
    cout << "Importadas: " << importadas.size() << endl;

    cout << generarReporte(tareas) << endl;

    exportarReporte("reporte.txt", tareas);
    crearBackup("tareas.csv");
    cout << "Backup creado" << endl;
    return 0;
}
