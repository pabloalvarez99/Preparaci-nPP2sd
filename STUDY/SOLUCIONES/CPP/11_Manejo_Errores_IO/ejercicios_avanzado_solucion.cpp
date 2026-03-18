// Solucion Avanzado - Manejo de Errores e I/O
#include <iostream>
#include <fstream>
#include <sstream>
#include <vector>
#include <string>
#include <stdexcept>
using namespace std;

class ArchivoSeguro {
    ofstream archivo;
public:
    ArchivoSeguro(string nombre) {
        archivo.open(nombre);
        if (!archivo.is_open()) throw runtime_error("No se pudo abrir: " + nombre);
    }
    void escribir(string linea) { archivo << linea << endl; }
    ~ArchivoSeguro() { if (archivo.is_open()) archivo.close(); }
};

string procesarMultiple(vector<string> &operaciones) {
    int exitos = 0, fallos = 0;
    for (auto &op : operaciones) {
        try {
            stringstream ss(op);
            string cmd; double a, b;
            ss >> cmd >> a >> b;
            if (cmd == "dividir") {
                if (b == 0) throw runtime_error("Division por cero");
                cout << a << "/" << b << " = " << a/b << endl;
            }
            exitos++;
        } catch (exception &e) {
            cout << "Fallo: " << e.what() << endl;
            fallos++;
        }
    }
    return to_string(exitos) + " exitosas, " + to_string(fallos) + " fallidas";
}

struct Registro {
    char nombre[50];
    int edad;
    double nota;
};

void escribirBinario(string archivo, vector<Registro> &datos) {
    ofstream out(archivo, ios::binary);
    for (auto &r : datos) out.write(reinterpret_cast<char*>(&r), sizeof(Registro));
}

vector<Registro> leerBinario(string archivo) {
    vector<Registro> datos;
    ifstream in(archivo, ios::binary);
    Registro r;
    while (in.read(reinterpret_cast<char*>(&r), sizeof(Registro))) datos.push_back(r);
    return datos;
}

void serializar(string archivo, vector<int> &datos) {
    ofstream out(archivo, ios::binary);
    int tam = datos.size();
    out.write(reinterpret_cast<char*>(&tam), sizeof(int));
    out.write(reinterpret_cast<char*>(datos.data()), tam * sizeof(int));
}

vector<int> deserializar(string archivo) {
    ifstream in(archivo, ios::binary);
    int tam;
    in.read(reinterpret_cast<char*>(&tam), sizeof(int));
    vector<int> datos(tam);
    in.read(reinterpret_cast<char*>(datos.data()), tam * sizeof(int));
    return datos;
}

int main() {
    {
        ArchivoSeguro as("test_raii.txt");
        as.escribir("Linea 1");
        as.escribir("Linea 2");
    }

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
