// Ejercicios Avanzado - Herencia y Polimorfismo
#include <iostream>
#include <string>
using namespace std;

// Ejercicio 1: Herencia multiple con interfaces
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
    // TODO: override imprimir() -> muestra nombre y nota
    void imprimir() const override {}
    // TODO: override comparar() -> compara por nota
    int comparar(const Comparable& otro) const override { return 0; }
    double getNota() const { return nota; }
};

// Ejercicio 2: Diamond problem + virtual inheritance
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

// TODO: Diamante hereda de Izq y Der, debe tener un solo "valor"
class Diamante : public Izq, public Der {
public:
    // TODO: constructor que inicialice Base una sola vez
    Diamante(int v) : Base(v), Izq(v), Der(v) {}
    // TODO: getValor() retorna valor sin ambiguedad
    int getValor() const { return 0; }
};

// Ejercicio 3: Abstract factory simple
class Boton {
public:
    virtual ~Boton() {}
    // TODO: virtual puro dibujar()
    virtual void dibujar() const = 0;
};

class BotonWindows : public Boton {
public:
    // TODO: override dibujar() -> estilo Windows
    void dibujar() const override {}
};

class BotonLinux : public Boton {
public:
    // TODO: override dibujar() -> estilo Linux
    void dibujar() const override {}
};

// TODO: crearBoton(string os) retorna puntero a Boton segun OS
Boton* crearBoton(string os) {
    // TODO: "windows" -> BotonWindows, "linux" -> BotonLinux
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
