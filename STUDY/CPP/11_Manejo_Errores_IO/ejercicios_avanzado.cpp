// Ejercicios Avanzado - Manejo de Errores e I/O
#include <iostream>
#include <fstream>
#include <vector>
#include <string>
#include <stdexcept>
using namespace std;

// Ejercicio 1: RAII - Clase que abre archivo en constructor, cierra en destructor
class ArchivoSeguro {
    ofstream archivo;
public:
    // TODO: constructor abre archivo, lanza si falla
    ArchivoSeguro(string nombre) {}
    // TODO: escribir linea al archivo
    void escribir(string linea) {}
    // TODO: destructor cierra archivo automaticamente
    ~ArchivoSeguro() {}
};

// Ejercicio 2: Nested try/catch - procesar multiples operaciones
string procesarMultiple(vector<string> &operaciones) {
    // TODO: iterar operaciones, cada una puede fallar independientemente
    // formato: "dividir 10 2" -> parsear y ejecutar
    // capturar errores individuales, continuar con las demas
    // retornar resumen: "3 exitosas, 1 fallidas"
    return "";
}

// Ejercicio 3: Escribir struct en archivo binario
struct Registro {
    char nombre[50];
    int edad;
    double nota;
};

void escribirBinario(string archivo, vector<Registro> &datos) {
    // TODO: abrir en modo binario, escribir cada struct con write()
}

vector<Registro> leerBinario(string archivo) {
    // TODO: leer structs del archivo binario
    vector<Registro> datos;
    return datos;
}

// Ejercicio 4: Serializar vector<int> a archivo y deserializar
void serializar(string archivo, vector<int> &datos) {
    // TODO: escribir tamano + datos a archivo
}

vector<int> deserializar(string archivo) {
    // TODO: leer tamano, luego leer esa cantidad de ints
    return {};
}

int main() {
    {
        ArchivoSeguro as("test_raii.txt");
        as.escribir("Linea 1");
        as.escribir("Linea 2");
    } // archivo se cierra automaticamente

    vector<string> ops = {"dividir 10 2", "dividir 5 0", "dividir 8 4"};
    cout << procesarMultiple(ops) << endl;

    vector<Registro> regs = {{"Ana", 25, 9.5}, {"Luis", 30, 7.8}};
    escribirBinario("test.bin", regs);
    auto leidos = leerBinario("test.bin");
    for (auto &r : leidos)
        cout << r.nombre << " " << r.edad << " " << r.nota << endl;

    vector<int> datos = {10, 20, 30, 40, 50};
    serializar("datos.bin", datos);
    auto res = deserializar("datos.bin");
    cout << "deserializar: ";
    for (int x : res) cout << x << " ";
    cout << endl;
    return 0;
}
