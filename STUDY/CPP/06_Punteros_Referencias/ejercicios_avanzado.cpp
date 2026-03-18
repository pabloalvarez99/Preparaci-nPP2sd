// Ejercicios Avanzado - Punteros y Referencias
#include <iostream>
#include <memory>
using namespace std;

// --- Linked List simple ---
struct Nodo {
    int dato;
    Nodo *siguiente;
};

// Ejercicio 1: Inserta un nodo al inicio de la lista
void insertarInicio(Nodo* &cabeza, int valor) {
    // TODO: crear nuevo Nodo con new, enlazarlo al inicio
}

// Ejercicio 2: Imprime todos los nodos de la lista
void imprimirLista(Nodo *cabeza) {
    // TODO: recorrer la lista e imprimir cada dato
}

// Ejercicio 3: Libera toda la memoria de la lista
void liberarLista(Nodo* &cabeza) {
    // TODO: recorrer la lista haciendo delete de cada nodo
}

// --- Smart Pointers ---

// Ejercicio 4: Crea un unique_ptr<int> con el valor dado y lo retorna
unique_ptr<int> crearUnico(int valor) {
    // TODO: usar make_unique y retornar
    return nullptr;
}

// Ejercicio 5: Crea dos shared_ptr que apuntan al mismo recurso
// Imprime el use_count
void demostrarShared() {
    // TODO: crear shared_ptr, copiarlo, mostrar use_count de ambos
    cout << "TODO: implementar" << endl;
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
