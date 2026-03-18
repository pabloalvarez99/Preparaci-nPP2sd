// Solucion Integracion - Gestor de Contactos
#include <iostream>
#include <vector>
#include <string>
using namespace std;

struct Contacto {
    string nombre;
    string telefono;
};

void agregarContacto(vector<Contacto> &agenda, string nombre, string tel) {
    agenda.push_back({nombre, tel});
}

int buscarPorNombre(vector<Contacto> &agenda, string nombre) {
    for (int i = 0; i < (int)agenda.size(); i++)
        if (agenda[i].nombre.find(nombre) != string::npos) return i;
    return -1;
}

void eliminarContacto(vector<Contacto> &agenda, int indice) {
    if (indice >= 0 && indice < (int)agenda.size())
        agenda.erase(agenda.begin() + indice);
}

void mostrarTodos(vector<Contacto> &agenda) {
    if (agenda.empty()) { cout << "(vacio)" << endl; return; }
    for (int i = 0; i < (int)agenda.size(); i++)
        cout << i << ". " << agenda[i].nombre << ": " << agenda[i].telefono << endl;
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
    vector<Contacto> agenda;
    int opcion;
    do {
        opcion = menu();
        cin.ignore();
        if (opcion == 1) {
            string nombre, tel;
            cout << "Nombre: "; getline(cin, nombre);
            cout << "Telefono: "; getline(cin, tel);
            agregarContacto(agenda, nombre, tel);
            cout << "Contacto agregado." << endl;
        } else if (opcion == 2) {
            string nombre;
            cout << "Buscar: "; getline(cin, nombre);
            int idx = buscarPorNombre(agenda, nombre);
            if (idx >= 0)
                cout << agenda[idx].nombre << ": " << agenda[idx].telefono << endl;
            else cout << "No encontrado." << endl;
        } else if (opcion == 3) {
            int idx;
            cout << "Indice a eliminar: "; cin >> idx;
            eliminarContacto(agenda, idx);
            cout << "Eliminado." << endl;
        } else if (opcion == 4) {
            mostrarTodos(agenda);
        }
    } while (opcion != 0);
    cout << "Adios!" << endl;
    return 0;
}
