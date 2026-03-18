// Solucion Integracion - Mini Lista Enlazada CRUD
#include <iostream>
using namespace std;

struct Nodo {
    int dato;
    Nodo *siguiente;
};

void insertarFinal(Nodo* &cabeza, int valor) {
    Nodo *nuevo = new Nodo{valor, nullptr};
    if (!cabeza) { cabeza = nuevo; return; }
    Nodo *actual = cabeza;
    while (actual->siguiente) actual = actual->siguiente;
    actual->siguiente = nuevo;
}

void insertarEn(Nodo* &cabeza, int valor, int pos) {
    if (pos == 0) { cabeza = new Nodo{valor, cabeza}; return; }
    Nodo *actual = cabeza;
    for (int i = 0; i < pos - 1 && actual; i++) actual = actual->siguiente;
    if (actual) {
        Nodo *nuevo = new Nodo{valor, actual->siguiente};
        actual->siguiente = nuevo;
    }
}

void eliminar(Nodo* &cabeza, int valor) {
    if (!cabeza) return;
    if (cabeza->dato == valor) {
        Nodo *temp = cabeza;
        cabeza = cabeza->siguiente;
        delete temp;
        return;
    }
    Nodo *actual = cabeza;
    while (actual->siguiente && actual->siguiente->dato != valor)
        actual = actual->siguiente;
    if (actual->siguiente) {
        Nodo *temp = actual->siguiente;
        actual->siguiente = temp->siguiente;
        delete temp;
    }
}

bool buscar(Nodo *cabeza, int valor) {
    while (cabeza) {
        if (cabeza->dato == valor) return true;
        cabeza = cabeza->siguiente;
    }
    return false;
}

void imprimir(Nodo *cabeza) {
    while (cabeza) {
        cout << cabeza->dato << " -> ";
        cabeza = cabeza->siguiente;
    }
    cout << "NULL" << endl;
}

void liberar(Nodo* &cabeza) {
    while (cabeza) {
        Nodo *temp = cabeza;
        cabeza = cabeza->siguiente;
        delete temp;
    }
}

int menu() {
    cout << "\n=== Lista Enlazada ===" << endl;
    cout << "1. Insertar al final" << endl;
    cout << "2. Insertar en posicion" << endl;
    cout << "3. Eliminar valor" << endl;
    cout << "4. Buscar valor" << endl;
    cout << "5. Imprimir lista" << endl;
    cout << "0. Salir" << endl;
    cout << "Opcion: ";
    int op; cin >> op;
    return op;
}

int main() {
    Nodo *lista = nullptr;
    int opcion;
    do {
        opcion = menu();
        if (opcion == 1) {
            int val; cout << "Valor: "; cin >> val;
            insertarFinal(lista, val);
        } else if (opcion == 2) {
            int val, pos;
            cout << "Valor: "; cin >> val;
            cout << "Posicion: "; cin >> pos;
            insertarEn(lista, val, pos);
        } else if (opcion == 3) {
            int val; cout << "Valor a eliminar: "; cin >> val;
            eliminar(lista, val);
        } else if (opcion == 4) {
            int val; cout << "Valor a buscar: "; cin >> val;
            cout << (buscar(lista, val) ? "Encontrado" : "No encontrado") << endl;
        } else if (opcion == 5) {
            imprimir(lista);
        }
    } while (opcion != 0);
    liberar(lista);
    cout << "Memoria liberada. Adios!" << endl;
    return 0;
}
