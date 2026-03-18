// Solucion Basico - Herencia y Polimorfismo
#include <iostream>
#include <string>
using namespace std;

class Animal {
protected:
    string nombre;
public:
    Animal(string n) : nombre(n) {}
    virtual ~Animal() {}
    virtual string hablar() const { return "..."; }
    string getNombre() const { return nombre; }
};

class Perro : public Animal {
public:
    Perro(string n) : Animal(n) {}
    string hablar() const override { return "Guau!"; }
};

class Gato : public Animal {
public:
    Gato(string n) : Animal(n) {}
    string hablar() const override { return "Miau!"; }
};

class Forma {
public:
    virtual ~Forma() {}
    virtual double area() const = 0;
};

class Circulo : public Forma {
    double radio;
public:
    Circulo(double r) : radio(r) {}
    double area() const override { return 3.14159 * radio * radio; }
};

class Rect : public Forma {
    double ancho, alto;
public:
    Rect(double a, double h) : ancho(a), alto(h) {}
    double area() const override { return ancho * alto; }
};

string identificar(Animal* a) {
    if (dynamic_cast<Perro*>(a)) return "Perro";
    if (dynamic_cast<Gato*>(a)) return "Gato";
    return "Desconocido";
}

int main() {
    Perro p("Rex"); Gato g("Luna");
    cout << p.getNombre() << ": " << p.hablar() << endl;
    cout << g.getNombre() << ": " << g.hablar() << endl;
    Circulo c(5); Rect r(4, 3);
    cout << "circulo area: " << c.area() << endl;
    cout << "rect area: " << r.area() << endl;
    Animal* a = &p;
    cout << "identificar: " << identificar(a) << endl;
    return 0;
}
