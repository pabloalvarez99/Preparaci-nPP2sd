// Soluciones Avanzado - Punteros y Referencias
#include <iostream>
#include <memory>
using namespace std;

struct Nodo {
    int dato;
    Nodo *siguiente;
};

void insertarInicio(Nodo* &cabeza, int valor) {
    Nodo *nuevo = new Nodo{valor, cabeza};
    cabeza = nuevo;
}

void imprimirLista(Nodo *cabeza) {
    Nodo *actual = cabeza;
    while (actual) {
        cout << actual->dato << " -> ";
        actual = actual->siguiente;
    }
    cout << "NULL" << endl;
}

void liberarLista(Nodo* &cabeza) {
    while (cabeza) {
        Nodo *temp = cabeza;
        cabeza = cabeza->siguiente;
        delete temp;
    }
}

unique_ptr<int> crearUnico(int valor) {
    return make_unique<int>(valor);
}

void demostrarShared() {
    auto sp1 = make_shared<int>(100);
    cout << "sp1 use_count: " << sp1.use_count() << endl;
    {
        shared_ptr<int> sp2 = sp1;
        cout << "sp1 use_count (con sp2): " << sp1.use_count() << endl;
        cout << "sp2 use_count: " << sp2.use_count() << endl;
    }
    cout << "sp1 use_count (sp2 destruido): " << sp1.use_count() << endl;
}

int main() {
    Nodo *lista = nullptr;
    insertarInicio(lista, 30);
    insertarInicio(lista, 20);
    insertarInicio(lista, 10);
    cout << "Lista: ";
    imprimirLista(lista);
    liberarLista(lista);

    auto ptr = crearUnico(42);
    if (ptr) cout << "unique_ptr: " << *ptr << endl;

    demostrarShared();
    return 0;
}
