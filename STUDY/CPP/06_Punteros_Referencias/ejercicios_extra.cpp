// Ejercicios Extra - Punteros y Referencias
#include <iostream>
#include <memory>
using namespace std;

// Ejercicio 1: Smart pointer custom con contador de referencias
class MiSmartPtr {
    int *datos;
    int *refCount;
public:
    MiSmartPtr(int val) : datos(new int(val)), refCount(new int(1)) {}

    // TODO: Constructor de copia - incrementar refCount
    MiSmartPtr(const MiSmartPtr &otro) : datos(nullptr), refCount(nullptr) {
        // TODO: copiar punteros e incrementar contador
    }

    // TODO: Destructor - decrementar refCount, si llega a 0 liberar memoria
    ~MiSmartPtr() {
        // TODO: implementar
    }

    int get() const { return *datos; }
    int count() const { return *refCount; }
};

// Ejercicio 2: Arena allocator simple - pre-asigna un bloque grande
class ArenaAllocator {
    char *memoria;
    int capacidad;
    int usado;
public:
    ArenaAllocator(int bytes) : capacidad(bytes), usado(0) {
        // TODO: asignar el bloque con new
        memoria = nullptr;
    }

    // Retorna puntero a n bytes dentro de la arena
    void* asignar(int bytes) {
        // TODO: si hay espacio, retornar puntero y avanzar 'usado'
        return nullptr;
    }

    // Libera toda la arena de golpe
    void liberar() {
        // TODO: resetear 'usado' a 0
    }

    ~ArenaAllocator() { delete[] memoria; }
};

// Ejercicio 3: Puntero a miembro de una estructura
struct Punto {
    double x, y;
};

void modificarMiembro(Punto &p, double Punto::*miembro, double valor) {
    // TODO: usar el puntero a miembro para asignar valor
}

// Ejercicio 4: Demostrar weak_ptr evitando ciclos
void demostrarWeakPtr() {
    // TODO: crear shared_ptr, crear weak_ptr desde el, mostrar que
    // weak_ptr no incrementa use_count, usar lock() para acceder
    cout << "TODO: implementar" << endl;
}

int main() {
    MiSmartPtr a(42);
    cout << "a.get(): " << a.get() << " count: " << a.count() << endl;
    { MiSmartPtr b = a;
      cout << "b.get(): " << b.get() << " count: " << a.count() << endl;
    }
    cout << "Despues de destruir b, count: " << a.count() << endl;

    ArenaAllocator arena(1024);
    int *p = (int*)arena.asignar(sizeof(int));
    if (p) { *p = 99; cout << "Arena alloc: " << *p << endl; }

    Punto punto = {1.0, 2.0};
    modificarMiembro(punto, &Punto::x, 5.0);
    cout << "Punto.x: " << punto.x << endl;

    demostrarWeakPtr();
    return 0;
}
