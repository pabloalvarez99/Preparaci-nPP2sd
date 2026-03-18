// Ejercicios Mixtos - Manejo de Errores e I/O
#include <iostream>
#include <fstream>
#include <sstream>
#include <vector>
#include <stdexcept>
using namespace std;

// Ejercicio 1 (basico): Raiz cuadrada segura (lanzar si negativo)
double raizSegura(double n) {
    // TODO: lanzar invalid_argument si n < 0, sino retornar sqrt
    return 0;
}

// Ejercicio 2 (basico): Escribir vector de strings a archivo (uno por linea)
void escribirLineas(string archivo, vector<string> &lineas) {
    // TODO: abrir archivo, escribir cada string en una linea
}

// Ejercicio 3 (intermedio): Leer archivo y retornar vector de strings
vector<string> leerLineas(string archivo) {
    // TODO: leer cada linea con getline, agregar al vector
    return {};
}

// Ejercicio 4 (intermedio): Convertir string a int con manejo de error
int toInt(string s) {
    // TODO: usar stoi con try/catch, retornar 0 si falla
    return 0;
}

// Ejercicio 5 (avanzado): Buscar texto en archivo, retornar numero de linea
int buscarEnArchivo(string archivo, string texto) {
    // TODO: leer linea a linea, retornar numero si contiene texto, -1 si no
    return -1;
}

// Ejercicio 6 (avanzado): Reemplazar texto en archivo
bool reemplazarEnArchivo(string archivo, string viejo, string nuevo) {
    // TODO: leer archivo, reemplazar todas las ocurrencias, reescribir
    return false;
}

// Ejercicio 7 (extra): Append seguro con lock simulado
void appendSeguro(string archivo, string texto) {
    // TODO: abrir en modo append, escribir, manejar errores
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
