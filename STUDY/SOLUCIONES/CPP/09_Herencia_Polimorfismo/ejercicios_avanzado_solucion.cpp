// Solucion Avanzado - Herencia y Polimorfismo
#include <iostream>
#include <string>
using namespace std;

class Imprimible {
public:
    virtual ~Imprimible() {}
    virtual void imprimir() const = 0;
};

class Comparable {
public:
    virtual ~Comparable() {}
    virtual int comparar(const Comparable& otro) const = 0;
};

class Estudiante : public Imprimible, public Comparable {
    string nombre;
    double nota;
public:
    Estudiante(string n, double no) : nombre(n), nota(no) {}
    void imprimir() const override {
        cout << nombre << " - nota: " << nota << endl;
    }
    int comparar(const Comparable& otro) const override {
        const Estudiante& e = dynamic_cast<const Estudiante&>(otro);
        if (nota < e.nota) return -1;
        if (nota > e.nota) return 1;
        return 0;
    }
    double getNota() const { return nota; }
};

class Base {
public:
    int valor;
    Base(int v = 0) : valor(v) {}
    virtual ~Base() {}
};

class Izq : virtual public Base {
public:
    Izq(int v = 0) : Base(v) {}
};

class Der : virtual public Base {
public:
    Der(int v = 0) : Base(v) {}
};

class Diamante : public Izq, public Der {
public:
    Diamante(int v) : Base(v), Izq(v), Der(v) {}
    int getValor() const { return valor; }
};

class Boton {
public:
    virtual ~Boton() {}
    virtual void dibujar() const = 0;
};

class BotonWindows : public Boton {
public:
    void dibujar() const override { cout << "[Boton Windows]" << endl; }
};

class BotonLinux : public Boton {
public:
    void dibujar() const override { cout << "[Boton Linux]" << endl; }
};

Boton* crearBoton(string os) {
    if (os == "windows") return new BotonWindows();
    if (os == "linux") return new BotonLinux();
    return nullptr;
}

int main() {
    Estudiante e1("Ana", 9.5), e2("Luis", 8.0);
    e1.imprimir(); e2.imprimir();
    cout << "comparar: " << e1.comparar(e2) << endl;
    Diamante d(42);
    cout << "diamante valor: " << d.getValor() << endl;
    Boton* b = crearBoton("linux");
    if (b) { b->dibujar(); delete b; }
    return 0;
}
