// Ejercicios Intermedio - Manejo de Errores e I/O
#include <iostream>
#include <fstream>
#include <sstream>
#include <vector>
#include <stdexcept>
using namespace std;

// Ejercicio 1: Excepcion personalizada con herencia
class ErrorRango : public runtime_error {
public:
    int valor, minimo, maximo;
    // TODO: constructor que inicialice runtime_error con mensaje descriptivo
    ErrorRango(int v, int mn, int mx) : runtime_error(""), valor(v), minimo(mn), maximo(mx) {}
};

int validarRango(int val, int min, int max) {
    // TODO: si val fuera de [min,max], lanzar ErrorRango; sino retornar val
    return val;
}

// Ejercicio 2: Leer entero del usuario con validacion
int leerEnteroSeguro(string input) {
    // TODO: usar stringstream para convertir, lanzar excepcion si falla
    return 0;
}

// Ejercicio 3: Copiar contenido de un archivo a otro
bool copiarArchivo(string origen, string destino) {
    // TODO: leer origen, escribir en destino, retornar true si exito
    return false;
}

// Ejercicio 4: Contar palabras en un archivo
int contarPalabras(string nombreArchivo) {
    // TODO: leer archivo, contar palabras separadas por espacios
    return 0;
}

// Ejercicio 5: Parsear archivo CSV y retornar vector de vectores de strings
vector<vector<string>> parsearCSV(string nombreArchivo) {
    // TODO: leer archivo, separar por ',' cada linea
    vector<vector<string>> resultado;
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

    // Crear archivo de prueba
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
