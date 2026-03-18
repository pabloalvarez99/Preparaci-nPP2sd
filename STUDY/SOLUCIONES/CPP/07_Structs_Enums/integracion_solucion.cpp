// Solucion Integracion - Agenda de Contactos
#include <iostream>
#include <string>
using namespace std;

enum class Categoria { Amigo, Familia, Trabajo, Otro };
struct Contacto { string nombre; string telefono; Categoria cat; };
const int MAX = 50;

bool agregar(Contacto agenda[], int &n, Contacto c) {
    if (n >= MAX) return false;
    agenda[n++] = c;
    return true;
}

int buscar(Contacto agenda[], int n, string nombre) {
    for (int i = 0; i < n; i++)
        if (agenda[i].nombre == nombre) return i;
    return -1;
}

bool eliminar(Contacto agenda[], int &n, int indice) {
    if (indice < 0 || indice >= n) return false;
    for (int i = indice; i < n - 1; i++) agenda[i] = agenda[i+1];
    n--;
    return true;
}

string catAString(Categoria c) {
    switch(c) {
        case Categoria::Amigo: return "Amigo";
        case Categoria::Familia: return "Familia";
        case Categoria::Trabajo: return "Trabajo";
        default: return "Otro";
    }
}

void filtrarPorCategoria(Contacto agenda[], int n, Categoria cat) {
    for (int i = 0; i < n; i++)
        if (agenda[i].cat == cat)
            cout << "  " << agenda[i].nombre << " - " << agenda[i].telefono << endl;
}

void mostrar(Contacto agenda[], int n) {
    for (int i = 0; i < n; i++)
        cout << "  " << agenda[i].nombre << " | " << agenda[i].telefono
             << " | " << catAString(agenda[i].cat) << endl;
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
