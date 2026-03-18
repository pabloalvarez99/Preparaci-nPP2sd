// Integracion - Sistema de Logs con Manejo de Errores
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

// TODO: Implementar clase SistemaLog completa
class SistemaLog {
    string archivoActual;
    int maxLineas;
    int lineasActuales = 0;
    int archivoNum = 1;

    // TODO: obtener timestamp actual como string
    string timestamp() { return ""; }

    // TODO: rotar archivo cuando alcance maxLineas
    void rotar() {}

public:
    SistemaLog(string archivo, int maxLin) : archivoActual(archivo), maxLineas(maxLin) {}

    // TODO: escribir entrada de log al archivo
    void log(NivelLog nivel, string mensaje) {}

    // Metodos de conveniencia
    void info(string msg) { /* TODO: llamar log con INFO */ }
    void warning(string msg) { /* TODO: llamar log con WARNING */ }
    void error(string msg) { /* TODO: llamar log con ERROR_LOG */ }

    // TODO: leer logs y filtrar por nivel
    vector<EntradaLog> filtrar(string archivo, NivelLog nivel) { return {}; }

    // TODO: contar entradas por nivel en un archivo
    int contar(string archivo, NivelLog nivel) { return 0; }
};

int main() {
    SistemaLog logger("app.log", 5);

    logger.info("Sistema iniciado");
    logger.info("Usuario conectado");
    logger.warning("Memoria al 80%");
    logger.error("Fallo en conexion DB");
    logger.info("Reintentando conexion");
    logger.info("Conexion restaurada"); // deberia rotar aqui
    logger.warning("CPU al 90%");

    cout << "Logs escritos correctamente" << endl;

    auto errores = logger.filtrar("app.log", ERROR_LOG);
    cout << "Errores encontrados: " << errores.size() << endl;

    cout << "Total infos: " << logger.contar("app.log", INFO) << endl;
    return 0;
}
