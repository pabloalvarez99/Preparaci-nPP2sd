// Solucion Integracion - Sistema de Logs con Manejo de Errores
#include <iostream>
#include <fstream>
#include <sstream>
#include <vector>
#include <stdexcept>
#include <ctime>
using namespace std;

enum NivelLog { INFO, WARNING, ERROR_LOG };

struct EntradaLog {
    string timestamp;
    NivelLog nivel;
    string mensaje;
};

class SistemaLog {
    string archivoActual;
    int maxLineas;
    int lineasActuales = 0;
    int archivoNum = 1;

    string timestamp() {
        time_t t = time(nullptr);
        char buf[20];
        strftime(buf, 20, "%H:%M:%S", localtime(&t));
        return string(buf);
    }

    string nivelStr(NivelLog n) {
        switch (n) {
            case INFO: return "INFO";
            case WARNING: return "WARN";
            case ERROR_LOG: return "ERROR";
        }
        return "?";
    }

    NivelLog strNivel(string s) {
        if (s == "INFO") return INFO;
        if (s == "WARN") return WARNING;
        return ERROR_LOG;
    }

    void rotar() {
        archivoActual = "app_" + to_string(archivoNum++) + ".log";
        lineasActuales = 0;
    }

public:
    SistemaLog(string archivo, int maxLin) : archivoActual(archivo), maxLineas(maxLin) {}

    void log(NivelLog nivel, string mensaje) {
        if (lineasActuales >= maxLineas) rotar();
        ofstream out(archivoActual, ios::app);
        if (!out.is_open()) throw runtime_error("No se pudo abrir log");
        out << "[" << nivelStr(nivel) << "][" << timestamp() << "] " << mensaje << endl;
        lineasActuales++;
    }

    void info(string msg) { log(INFO, msg); }
    void warning(string msg) { log(WARNING, msg); }
    void error(string msg) { log(ERROR_LOG, msg); }

    vector<EntradaLog> filtrar(string archivo, NivelLog nivel) {
        vector<EntradaLog> resultado;
        ifstream in(archivo);
        string linea;
        while (getline(in, linea)) {
            if (linea.find("[" + nivelStr(nivel) + "]") != string::npos) {
                EntradaLog e;
                e.nivel = nivel;
                e.mensaje = linea;
                resultado.push_back(e);
            }
        }
        return resultado;
    }

    int contar(string archivo, NivelLog nivel) {
        return filtrar(archivo, nivel).size();
    }
};

int main() {
    SistemaLog logger("app.log", 5);

    logger.info("Sistema iniciado");
    logger.info("Usuario conectado");
    logger.warning("Memoria al 80%");
    logger.error("Fallo en conexion DB");
    logger.info("Reintentando conexion");
    logger.info("Conexion restaurada");
    logger.warning("CPU al 90%");

    cout << "Logs escritos correctamente" << endl;

    auto errores = logger.filtrar("app.log", ERROR_LOG);
    cout << "Errores encontrados: " << errores.size() << endl;

    cout << "Total infos: " << logger.contar("app.log", INFO) << endl;
    return 0;
}
