// Ejercicios Basico - Manejo de Errores e I/O
#include <iostream>
#include <fstream>
#include <sstream>
#include <stdexcept>
using namespace std;

// Ejercicio 1: Division segura con try/catch
double dividirSeguro(double a, double b) {
    // TODO: lanzar runtime_error si b==0, sino retornar a/b
    return 0;
}

// Ejercicio 2: Lanzar excepcion custom si edad es negativa
int validarEdad(int edad) {
    // TODO: si edad < 0, throw invalid_argument("Edad negativa")
    // sino retornar edad
    return edad;
}

// Ejercicio 3: Escribir texto a un archivo
void escribirArchivo(string nombreArchivo, string contenido) {
    // TODO: abrir ofstream, escribir contenido, cerrar
}

// Ejercicio 4: Leer archivo linea a linea y retornar cantidad de lineas
int contarLineas(string nombreArchivo) {
    // TODO: abrir ifstream, contar lineas con getline, retornar total
    return 0;
}

// Ejercicio 5: Parsear string "nombre,edad" con stringstream
string parsearDato(string linea) {
    // TODO: usar stringstream y getline con delimitador ','
    // retornar "Nombre: X, Edad: Y"
    return "";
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
