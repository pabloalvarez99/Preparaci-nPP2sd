// Ejercicios Extra - Herencia y Polimorfismo
#include <iostream>
#include <string>
using namespace std;

// Ejercicio 1: CRTP - Curiously Recurring Template Pattern
template<typename Derivada>
class Clonable {
public:
    // TODO: clone() que crea copia usando static_cast<Derivada*>
    Derivada clone() const {
        // TODO: return Derivada(static_cast<const Derivada&>(*this))
        return Derivada();
    }
};

class Punto : public Clonable<Punto> {
public:
    double x, y;
    Punto(double x = 0, double y = 0) : x(x), y(y) {}
};

// Ejercicio 2: Mixin - agregar funcionalidad via herencia
template<typename T>
class ConLog {
public:
    void log(string msg) const {
        // TODO: imprimir "[NombreClase] msg"
    }
};

class Servicio : public ConLog<Servicio> {
    string nombre;
public:
    Servicio(string n) : nombre(n) {}
    // TODO: procesar() que loguea y ejecuta
    void procesar() {}
    string getNombre() const { return nombre; }
};

// Ejercicio 3: Static dispatch vs dynamic dispatch
class Base {
public:
    void metodo() { cout << "Base::metodo" << endl; }           // no virtual
    virtual void vMetodo() { cout << "Base::vMetodo" << endl; } // virtual
    virtual ~Base() {}
};

class Hija : public Base {
public:
    void metodo() { cout << "Hija::metodo" << endl; }            // oculta
    void vMetodo() override { cout << "Hija::vMetodo" << endl; } // override
};

// Ejercicio 4: Type erasure basico
class Cualquiera {
    struct Concepto {
        virtual ~Concepto() {}
        virtual string tipo() const = 0;
    };
    template<typename T>
    struct Modelo : Concepto {
        T valor;
        Modelo(T v) : valor(v) {}
        // TODO: override tipo() retornando el nombre del tipo
        string tipo() const override { return ""; }
    };
    Concepto* ptr;
public:
    template<typename T>
    Cualquiera(T v) : ptr(nullptr) {
        // TODO: ptr = new Modelo<T>(v)
    }
    ~Cualquiera() { delete ptr; }
    string tipo() const { return ptr ? ptr->tipo() : "vacio"; }
};

int main() {
    Punto p(3, 4);
    Punto p2 = p.clone();
    cout << "clone: (" << p2.x << "," << p2.y << ")" << endl;
    Servicio s("API");
    s.procesar();
    cout << "--- dispatch ---" << endl;
    Hija h; Base* bp = &h;
    bp->metodo();   // llama Base (static)
    bp->vMetodo();  // llama Hija (dynamic)
    Cualquiera c1(42);
    cout << "tipo: " << c1.tipo() << endl;
    return 0;
}
