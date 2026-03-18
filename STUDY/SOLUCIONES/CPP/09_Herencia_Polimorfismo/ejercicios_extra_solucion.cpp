// Solucion Extra - Herencia y Polimorfismo
#include <iostream>
#include <string>
using namespace std;

template<typename Derivada>
class Clonable {
public:
    Derivada clone() const {
        return Derivada(static_cast<const Derivada&>(*this));
    }
};

class Punto : public Clonable<Punto> {
public:
    double x, y;
    Punto(double x = 0, double y = 0) : x(x), y(y) {}
};

template<typename T>
class ConLog {
public:
    void log(string msg) const {
        cout << "[Log] " << msg << endl;
    }
};

class Servicio : public ConLog<Servicio> {
    string nombre;
public:
    Servicio(string n) : nombre(n) {}
    void procesar() {
        log("Procesando " + nombre);
        cout << "Servicio " << nombre << " ejecutado" << endl;
    }
    string getNombre() const { return nombre; }
};

class Base {
public:
    void metodo() { cout << "Base::metodo" << endl; }
    virtual void vMetodo() { cout << "Base::vMetodo" << endl; }
    virtual ~Base() {}
};

class Hija : public Base {
public:
    void metodo() { cout << "Hija::metodo" << endl; }
    void vMetodo() override { cout << "Hija::vMetodo" << endl; }
};

class Cualquiera {
    struct Concepto {
        virtual ~Concepto() {}
        virtual string tipo() const = 0;
    };
    template<typename T>
    struct Modelo : Concepto {
        T valor;
        Modelo(T v) : valor(v) {}
        string tipo() const override { return typeid(T).name(); }
    };
    Concepto* ptr;
public:
    template<typename T>
    Cualquiera(T v) : ptr(new Modelo<T>(v)) {}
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
    bp->metodo();   // llama Base (static dispatch)
    bp->vMetodo();  // llama Hija (dynamic dispatch)
    Cualquiera c1(42);
    cout << "tipo: " << c1.tipo() << endl;
    return 0;
}
