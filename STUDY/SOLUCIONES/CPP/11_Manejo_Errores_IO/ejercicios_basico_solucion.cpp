// Solucion Basico - Manejo de Errores e I/O
#include <iostream>
#include <fstream>
#include <sstream>
#include <stdexcept>
using namespace std;

double dividirSeguro(double a, double b) {
    if (b == 0) throw runtime_error("Division por cero");
    return a / b;
}

int validarEdad(int edad) {
    if (edad < 0) throw invalid_argument("Edad negativa");
    return edad;
}

void escribirArchivo(string nombreArchivo, string contenido) {
    ofstream out(nombreArchivo);
    if (!out.is_open()) throw runtime_error("No se pudo abrir archivo");
    out << contenido;
    out.close();
}

int contarLineas(string nombreArchivo) {
    ifstream in(nombreArchivo);
    if (!in.is_open()) return 0;
    int count = 0;
    string linea;
    while (getline(in, linea)) count++;
    return count;
}

string parsearDato(string linea) {
    stringstream ss(linea);
    string nombre, edad;
    getline(ss, nombre, ',');
    getline(ss, edad, ',');
    return "Nombre: " + nombre + ", Edad: " + edad;
}

int main() {
    try {
        cout << "10/3: " << dividirSeguro(10, 3) << endl;
        cout << "10/0: " << dividirSeguro(10, 0) << endl;
    } catch (exception &e) {
        cout << "Error: " << e.what() << endl;
    }

    try {
        cout << "edad 25: " << validarEdad(25) << endl;
        cout << "edad -5: " << validarEdad(-5) << endl;
    } catch (exception &e) {
        cout << "Error: " << e.what() << endl;
    }

    escribirArchivo("test_basico.txt", "Hola mundo\nSegunda linea\n");
    cout << "lineas: " << contarLineas("test_basico.txt") << endl;
    cout << "parsear: " << parsearDato("Juan,25") << endl;
    return 0;
}
