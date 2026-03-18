// Solucion Intermedio - Manejo de Errores e I/O
#include <iostream>
#include <fstream>
#include <sstream>
#include <vector>
#include <stdexcept>
using namespace std;

class ErrorRango : public runtime_error {
public:
    int valor, minimo, maximo;
    ErrorRango(int v, int mn, int mx)
        : runtime_error("Valor " + to_string(v) + " fuera de rango [" +
          to_string(mn) + "," + to_string(mx) + "]"), valor(v), minimo(mn), maximo(mx) {}
};

int validarRango(int val, int min, int max) {
    if (val < min || val > max) throw ErrorRango(val, min, max);
    return val;
}

int leerEnteroSeguro(string input) {
    stringstream ss(input);
    int resultado;
    if (!(ss >> resultado)) throw invalid_argument("No es un entero valido: " + input);
    return resultado;
}

bool copiarArchivo(string origen, string destino) {
    ifstream in(origen);
    if (!in.is_open()) return false;
    ofstream out(destino);
    if (!out.is_open()) return false;
    out << in.rdbuf();
    return true;
}

int contarPalabras(string nombreArchivo) {
    ifstream in(nombreArchivo);
    if (!in.is_open()) return 0;
    int count = 0;
    string palabra;
    while (in >> palabra) count++;
    return count;
}

vector<vector<string>> parsearCSV(string nombreArchivo) {
    vector<vector<string>> resultado;
    ifstream in(nombreArchivo);
    string linea;
    while (getline(in, linea)) {
        vector<string> fila;
        stringstream ss(linea);
        string campo;
        while (getline(ss, campo, ',')) fila.push_back(campo);
        resultado.push_back(fila);
    }
    return resultado;
}

int main() {
    try {
        cout << "rango 5 [1,10]: " << validarRango(5, 1, 10) << endl;
        cout << "rango 15 [1,10]: " << validarRango(15, 1, 10) << endl;
    } catch (ErrorRango &e) {
        cout << "Error: " << e.what() << endl;
    }

    try {
        cout << "leer '42': " << leerEnteroSeguro("42") << endl;
        cout << "leer 'abc': " << leerEnteroSeguro("abc") << endl;
    } catch (exception &e) {
        cout << "Error: " << e.what() << endl;
    }

    ofstream out("test_csv.csv");
    out << "nombre,edad,ciudad\nAna,25,Madrid\nLuis,30,BCN\n";
    out.close();

    cout << "palabras: " << contarPalabras("test_csv.csv") << endl;
    auto csv = parsearCSV("test_csv.csv");
    for (auto &fila : csv) {
        for (auto &campo : fila) cout << "[" << campo << "] ";
        cout << endl;
    }
    return 0;
}
