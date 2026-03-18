// Solucion Extra - Serializacion CSV y Reportes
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

string prioStr(Prioridad p) { return to_string((int)p); }
string estStr(Estado e) { return to_string((int)e); }
string catStr(Categoria c) { return to_string((int)c); }

string estadoNombre(Estado e) {
    switch (e) {
        case PENDIENTE: return "PENDIENTE"; case EN_PROGRESO: return "EN_PROGRESO";
        case COMPLETADA: return "COMPLETADA"; case CANCELADA: return "CANCELADA";
    }
    return "?";
}

void exportarCSV(string archivo, vector<Tarea> &tareas) {
    ofstream out(archivo);
    out << "id,titulo,descripcion,prioridad,estado,categoria,fecha" << endl;
    for (auto &t : tareas)
        out << t.id << "," << t.titulo << "," << t.descripcion << ","
            << (int)t.prioridad << "," << (int)t.estado << ","
            << (int)t.categoria << "," << t.fechaLimite << endl;
}

vector<Tarea> importarCSV(string archivo) {
    vector<Tarea> tareas;
    ifstream in(archivo);
    string linea;
    getline(in, linea); // saltar cabecera
    while (getline(in, linea)) {
        stringstream ss(linea);
        string campo;
        Tarea t;
        getline(ss, campo, ','); t.id = stoi(campo);
        getline(ss, t.titulo, ',');
        getline(ss, t.descripcion, ',');
        getline(ss, campo, ','); t.prioridad = (Prioridad)stoi(campo);
        getline(ss, campo, ','); t.estado = (Estado)stoi(campo);
        getline(ss, campo, ','); t.categoria = (Categoria)stoi(campo);
        getline(ss, t.fechaLimite, ',');
        tareas.push_back(t);
    }
    return tareas;
}

string generarReporte(vector<Tarea> &tareas) {
    map<string, int> porEstado;
    for (auto &t : tareas) porEstado[estadoNombre(t.estado)]++;
    stringstream ss;
    ss << "=== REPORTE ===" << endl;
    ss << "Total tareas: " << tareas.size() << endl;
    for (auto &[k, v] : porEstado) ss << k << ": " << v << endl;
    return ss.str();
}

void exportarReporte(string archivo, vector<Tarea> &tareas) {
    ofstream out(archivo);
    out << generarReporte(tareas);
}

bool crearBackup(string archivoOriginal) {
    ifstream in(archivoOriginal);
    if (!in.is_open()) return false;
    string backup = "backup_" + archivoOriginal;
    ofstream out(backup);
    out << in.rdbuf();
    return true;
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
