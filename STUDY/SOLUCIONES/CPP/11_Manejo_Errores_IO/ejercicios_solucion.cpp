// Solucion Mixtos - Manejo de Errores e I/O
#include <iostream>
#include <fstream>
#include <sstream>
#include <vector>
#include <cmath>
#include <stdexcept>
using namespace std;

double raizSegura(double n) {
    if (n < 0) throw invalid_argument("Raiz de numero negativo");
    return sqrt(n);
}

void escribirLineas(string archivo, vector<string> &lineas) {
    ofstream out(archivo);
    if (!out.is_open()) throw runtime_error("No se pudo abrir: " + archivo);
    for (auto &l : lineas) out << l << endl;
}

vector<string> leerLineas(string archivo) {
    vector<string> resultado;
    ifstream in(archivo);
    string linea;
    while (getline(in, linea)) resultado.push_back(linea);
    return resultado;
}

int toInt(string s) {
    try { return stoi(s); }
    catch (...) { return 0; }
}

int buscarEnArchivo(string archivo, string texto) {
    ifstream in(archivo);
    string linea;
    int num = 1;
    while (getline(in, linea)) {
        if (linea.find(texto) != string::npos) return num;
        num++;
    }
    return -1;
}

bool reemplazarEnArchivo(string archivo, string viejo, string nuevo) {
    auto lineas = leerLineas(archivo);
    ofstream out(archivo);
    if (!out.is_open()) return false;
    for (auto &l : lineas) {
        size_t pos;
        while ((pos = l.find(viejo)) != string::npos)
            l.replace(pos, viejo.size(), nuevo);
        out << l << endl;
    }
    return true;
}

void appendSeguro(string archivo, string texto) {
    ofstream out(archivo, ios::app);
    if (!out.is_open()) throw runtime_error("No se pudo abrir: " + archivo);
    out << texto << endl;
}

int main() {
    try {
        cout << "raiz(9): " << raizSegura(9) << endl;
        cout << "raiz(-4): " << raizSegura(-4) << endl;
    } catch (exception &e) {
        cout << "Error: " << e.what() << endl;
    }

    vector<string> lineas = {"Hola", "Mundo", "Cpp"};
    escribirLineas("test_mixto.txt", lineas);

    auto leidas = leerLineas("test_mixto.txt");
    cout << "leidas: " << leidas.size() << " lineas" << endl;

    cout << "toInt('123'): " << toInt("123") << endl;
    cout << "toInt('abc'): " << toInt("abc") << endl;

    cout << "buscar 'Mundo': linea " << buscarEnArchivo("test_mixto.txt", "Mundo") << endl;

    reemplazarEnArchivo("test_mixto.txt", "Mundo", "World");
    auto post = leerLineas("test_mixto.txt");
    for (auto &l : post) cout << l << endl;

    appendSeguro("test_mixto.txt", "Linea extra");
    return 0;
}
