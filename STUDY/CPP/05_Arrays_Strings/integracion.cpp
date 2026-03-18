// Proyecto Integracion - Gestor de Contactos
// Combina: vector de structs, strings, busqueda, iteracion
#include <iostream>
#include <vector>
#include <string>
using namespace std;

struct Contacto {
    string nombre;
    string telefono;
};

// Agrega un contacto al vector
void agregarContacto(vector<Contacto> &agenda, string nombre, string tel) {
    // TODO: crear Contacto y agregarlo con push_back
}

// Busca contacto por nombre (parcial). Retorna indice o -1
int buscarPorNombre(vector<Contacto> &agenda, string nombre) {
    // TODO: buscar si el nombre del contacto contiene el parametro
    return -1;
}

// Elimina contacto por indice
void eliminarContacto(vector<Contacto> &agenda, int indice) {
    // TODO: eliminar el contacto en la posicion dada (validar indice)
}

// Muestra todos los contactos
void mostrarTodos(vector<Contacto> &agenda) {
    // TODO: imprimir cada contacto con formato "nombre: telefono"
}

int menu() {
    cout << "\n=== Gestor de Contactos ===" << endl;
    cout << "1. Agregar contacto" << endl;
    cout << "2. Buscar contacto" << endl;
    cout << "3. Eliminar contacto" << endl;
    cout << "4. Mostrar todos" << endl;
    cout << "0. Salir" << endl;
    cout << "Opcion: ";
    int op; cin >> op;
    return op;
}

int main() {
    // TODO: implementar bucle principal que use menu() y las funciones
    // Leer datos con cin (usar cin.ignore() despues de leer int)
    cout << "TODO: implementar bucle principal" << endl;
    return 0;
}
