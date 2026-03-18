// Ejercicios Basico - Herencia y Polimorfismo
#include <iostream>
#include <string>
using namespace std;

// Ejercicio 1: Clase base Animal, derivadas Perro y Gato
class Animal {
protected:
    string nombre;
public:
    Animal(string n) : nombre(n) {}
    virtual ~Animal() {}
    // TODO: hablar() virtual que retorna string generico
    virtual string hablar() const { return ""; }
    string getNombre() const { return nombre; }
};

class Perro : public Animal {
public:
    Perro(string n) : Animal(n) {}
    // TODO: override hablar() -> "Guau!"
    string hablar() const override { return ""; }
};

class Gato : public Animal {
public:
    Gato(string n) : Animal(n) {}
    // TODO: override hablar() -> "Miau!"
    string hablar() const override { return ""; }
};

// Ejercicio 2: Forma -> Circulo, Rectangulo
class Forma {
public:
    virtual ~Forma() {}
    // TODO: area() virtual pura
    virtual double area() const = 0;
};

class Circulo : public Forma {
    double radio;
public:
    Circulo(double r) : radio(r) {}
    // TODO: override area() -> pi * r^2
    double area() const override { return 0; }
};

class Rect : public Forma {
    double ancho, alto;
public:
    Rect(double a, double h) : ancho(a), alto(h) {}
    // TODO: override area() -> ancho * alto
    double area() const override { return 0; }
};

// Ejercicio 3: dynamic_cast para verificar tipo
// TODO: retorna "Perro", "Gato" o "Desconocido" segun tipo real
string identificar(Animal* a) {
    // TODO: usar dynamic_cast<Perro*> y dynamic_cast<Gato*>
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
