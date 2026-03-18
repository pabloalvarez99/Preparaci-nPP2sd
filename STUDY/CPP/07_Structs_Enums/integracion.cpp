// Proyecto Integracion - Agenda de Contactos
#include <iostream>
#include <string>
using namespace std;

enum class Categoria { Amigo, Familia, Trabajo, Otro };
struct Contacto { string nombre; string telefono; Categoria cat; };
const int MAX = 50;

// TODO: Implementar todas las funciones de la agenda

// Agrega un contacto al array, retorna true si hay espacio
bool agregar(Contacto agenda[], int &n, Contacto c) {
    // TODO: verificar n < MAX, agregar y incrementar n
    return false;
}

// Busca contacto por nombre, retorna indice o -1
int buscar(Contacto agenda[], int n, string nombre) {
    // TODO: busqueda lineal por nombre
    return -1;
}

// Elimina contacto por indice, desplaza los demas
bool eliminar(Contacto agenda[], int &n, int indice) {
    // TODO: validar indice, mover elementos, decrementar n
    return false;
}

// Retorna string con la categoria
string catAString(Categoria c) {
    // TODO: switch para convertir enum a string
    return "";
}

// Muestra todos los contactos de una categoria
void filtrarPorCategoria(Contacto agenda[], int n, Categoria cat) {
    // TODO: recorrer e imprimir los que coincidan
}

// Muestra toda la agenda
void mostrar(Contacto agenda[], int n) {
    // TODO: recorrer e imprimir nombre, telefono, categoria
}

int main() {
    Contacto agenda[MAX];
    int n = 0;
    agregar(agenda, n, {"Ana", "123456", Categoria::Amigo});
    agregar(agenda, n, {"Papa", "654321", Categoria::Familia});
    agregar(agenda, n, {"Jefe", "111222", Categoria::Trabajo});
    cout << "=== Agenda ===" << endl;
    mostrar(agenda, n);
    cout << "Buscar Ana: indice " << buscar(agenda, n, "Ana") << endl;
    filtrarPorCategoria(agenda, n, Categoria::Familia);
    eliminar(agenda, n, 0);
    cout << "=== Tras eliminar ===" << endl;
    mostrar(agenda, n);
    return 0;
}
