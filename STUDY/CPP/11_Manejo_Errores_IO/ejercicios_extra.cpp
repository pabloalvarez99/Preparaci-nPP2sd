// Ejercicios Extra - Manejo de Errores e I/O
#include <iostream>
#include <fstream>
#include <vector>
#include <string>
#include <stdexcept>
#include <ctime>
using namespace std;

// Ejercicio 1: Jerarquia de excepciones completa
class AppError : public runtime_error {
public:
    // TODO: constructor con mensaje
    AppError(string msg) : runtime_error(msg) {}
};
class DBError : public AppError {
    // TODO: heredar de AppError, agregar campo 'codigo'
public:
    DBError(string msg, int cod) : AppError(msg) {}
};
class IOError : public AppError {
    // TODO: heredar de AppError, agregar campo 'archivo'
public:
    IOError(string msg, string arch) : AppError(msg) {}
};

// Ejercicio 2: Logger que escribe a archivo con timestamp
class Logger {
    // TODO: ofstream interno, metodos info(), error(), warning()
public:
    Logger(string archivo) {}
    void info(string msg) { /* TODO: escribir [INFO][timestamp] msg */ }
    void error(string msg) { /* TODO: escribir [ERROR][timestamp] msg */ }
    void warning(string msg) { /* TODO: escribir [WARN][timestamp] msg */ }
    ~Logger() {}
};

// Ejercicio 3: Transaccion con commit/rollback
class Transaccion {
    vector<string> operaciones;
    bool confirmada = false;
public:
    // TODO: agregar operacion al buffer
    void agregar(string op) {}
    // TODO: commit() - escribir operaciones a archivo
    void commit(string archivo) {}
    // TODO: rollback() - descartar operaciones
    void rollback() {}
};

// Ejercicio 4: Buffer de escritura eficiente
class BufferArchivo {
    vector<string> buffer;
    string nombreArchivo;
    int maxBuffer;
public:
    // TODO: constructor con nombre de archivo y tamano max de buffer
    BufferArchivo(string archivo, int max) : nombreArchivo(archivo), maxBuffer(max) {}
    // TODO: escribir - agrega a buffer, flush si lleno
    void escribir(string linea) {}
    // TODO: flush - escribe todo el buffer al archivo
    void flush() {}
    ~BufferArchivo() { /* TODO: flush automatico */ }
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
    buf.escribir("linea 3"); // deberia hacer flush
    buf.escribir("linea 4");
    cout << "Archivos escritos correctamente" << endl;
    return 0;
}
