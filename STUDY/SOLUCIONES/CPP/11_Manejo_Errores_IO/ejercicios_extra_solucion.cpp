// Solucion Extra - Manejo de Errores e I/O
#include <iostream>
#include <fstream>
#include <vector>
#include <string>
#include <stdexcept>
#include <ctime>
using namespace std;

class AppError : public runtime_error {
public:
    AppError(string msg) : runtime_error(msg) {}
};
class DBError : public AppError {
public:
    int codigo;
    DBError(string msg, int cod) : AppError("DB[" + to_string(cod) + "]: " + msg), codigo(cod) {}
};
class IOError : public AppError {
public:
    string archivo;
    IOError(string msg, string arch) : AppError("IO[" + arch + "]: " + msg), archivo(arch) {}
};

class Logger {
    ofstream out;
    string getTimestamp() {
        time_t t = time(nullptr);
        char buf[20];
        strftime(buf, 20, "%Y-%m-%d %H:%M:%S", localtime(&t));
        return string(buf);
    }
    void escribir(string nivel, string msg) {
        out << "[" << nivel << "][" << getTimestamp() << "] " << msg << endl;
    }
public:
    Logger(string archivo) { out.open(archivo, ios::app); }
    void info(string msg) { escribir("INFO", msg); }
    void error(string msg) { escribir("ERROR", msg); }
    void warning(string msg) { escribir("WARN", msg); }
    ~Logger() { if (out.is_open()) out.close(); }
};

class Transaccion {
    vector<string> operaciones;
    bool confirmada = false;
public:
    void agregar(string op) { operaciones.push_back(op); }
    void commit(string archivo) {
        ofstream out(archivo, ios::app);
        if (!out.is_open()) throw IOError("No se pudo abrir", archivo);
        for (auto &op : operaciones) out << op << endl;
        confirmada = true;
        operaciones.clear();
    }
    void rollback() { operaciones.clear(); confirmada = false; }
};

class BufferArchivo {
    vector<string> buffer;
    string nombreArchivo;
    int maxBuffer;
public:
    BufferArchivo(string archivo, int max) : nombreArchivo(archivo), maxBuffer(max) {}
    void escribir(string linea) {
        buffer.push_back(linea);
        if ((int)buffer.size() >= maxBuffer) flush();
    }
    void flush() {
        ofstream out(nombreArchivo, ios::app);
        for (auto &l : buffer) out << l << endl;
        buffer.clear();
    }
    ~BufferArchivo() { if (!buffer.empty()) flush(); }
};

int main() {
    try {
        throw DBError("Conexion fallida", 500);
    } catch (AppError &e) {
        cout << "AppError: " << e.what() << endl;
    }

    Logger log("app.log");
    log.info("Inicio de aplicacion");
    log.warning("Memoria baja");
    log.error("Fallo critico");

    Transaccion tx;
    tx.agregar("INSERT usuario");
    tx.agregar("UPDATE saldo");
    tx.commit("transacciones.txt");

    BufferArchivo buf("salida.txt", 3);
    buf.escribir("linea 1");
    buf.escribir("linea 2");
    buf.escribir("linea 3");
    buf.escribir("linea 4");
    cout << "Archivos escritos correctamente" << endl;
    return 0;
}
