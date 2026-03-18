// Proyecto Integracion - Mini Lista Enlazada CRUD
// Combina: punteros, new/delete, paso por referencia, recorrido
#include <iostream>
using namespace std;

struct Nodo {
    int dato;
    Nodo *siguiente;
};

// Insertar al final de la lista
void insertarFinal(Nodo* &cabeza, int valor) {
    // TODO: crear nodo, si lista vacia es la cabeza, sino ir al final
}

// Insertar en posicion especifica (0-indexed)
void insertarEn(Nodo* &cabeza, int valor, int pos) {
    // TODO: insertar nodo en la posicion dada
}

// Eliminar el nodo con el valor dado (primera ocurrencia)
void eliminar(Nodo* &cabeza, int valor) {
    // TODO: buscar el nodo, re-enlazar, liberar con delete
}

// Buscar un valor. Retorna true si existe
bool buscar(Nodo *cabeza, int valor) {
    // TODO: recorrer la lista buscando el valor
    return false;
}

// Imprimir toda la lista
void imprimir(Nodo *cabeza) {
    // TODO: recorrer e imprimir formato: 10 -> 20 -> 30 -> NULL
}

// Liberar toda la lista
void liberar(Nodo* &cabeza) {
    // TODO: liberar cada nodo con delete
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
    // TODO: implementar bucle principal que use menu() y las funciones
    // Al salir, liberar toda la memoria
    cout << "TODO: implementar bucle principal" << endl;
    return 0;
}
