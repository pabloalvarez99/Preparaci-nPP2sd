// Soluciones Extra - Punteros y Referencias
#include <iostream>
#include <memory>
using namespace std;

class MiSmartPtr {
    int *datos;
    int *refCount;
public:
    MiSmartPtr(int val) : datos(new int(val)), refCount(new int(1)) {}

    MiSmartPtr(const MiSmartPtr &otro)
        : datos(otro.datos), refCount(otro.refCount) {
        (*refCount)++;
    }

    ~MiSmartPtr() {
        (*refCount)--;
        if (*refCount == 0) {
            delete datos;
            delete refCount;
        }
    }

    int get() const { return *datos; }
    int count() const { return *refCount; }
};

class ArenaAllocator {
    char *memoria;
    int capacidad;
    int usado;
public:
    ArenaAllocator(int bytes) : capacidad(bytes), usado(0) {
        memoria = new char[bytes];
    }

    void* asignar(int bytes) {
        if (usado + bytes > capacidad) return nullptr;
        void *ptr = memoria + usado;
        usado += bytes;
        return ptr;
    }

    void liberar() { usado = 0; }
    ~ArenaAllocator() { delete[] memoria; }
};

struct Punto {
    double x, y;
};

void modificarMiembro(Punto &p, double Punto::*miembro, double valor) {
    p.*miembro = valor;
}

void demostrarWeakPtr() {
    auto sp = make_shared<int>(42);
    weak_ptr<int> wp = sp;
    cout << "shared use_count: " << sp.use_count() << endl;
    cout << "weak expired? " << wp.expired() << endl;
    if (auto locked = wp.lock()) {
        cout << "weak lock valor: " << *locked << endl;
        cout << "use_count con lock: " << sp.use_count() << endl;
    }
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
