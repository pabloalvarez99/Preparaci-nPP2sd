// Proyecto Integracion - Sistema de Figuras Geometricas
#include <iostream>
#include <string>
#include <cmath>
using namespace std;

const double PI = 3.14159265;

// Clase base abstracta
class Figura {
protected:
    string nombre;
public:
    Figura(string n) : nombre(n) {}
    virtual ~Figura() {}
    // TODO: virtual puro area() const
    virtual double area() const = 0;
    // TODO: virtual puro perimetro() const
    virtual double perimetro() const = 0;
    // TODO: virtual info() que retorna "nombre: area=X perim=Y"
    virtual string info() const { return ""; }
    string getNombre() const { return nombre; }
};

class Circulo : public Figura {
    double radio;
public:
    Circulo(double r) : Figura("Circulo"), radio(r) {}
    // TODO: override area() -> PI * r^2
    double area() const override { return 0; }
    // TODO: override perimetro() -> 2 * PI * r
    double perimetro() const override { return 0; }
};

class Rectangulo : public Figura {
    double ancho, alto;
public:
    Rectangulo(double a, double h) : Figura("Rectangulo"), ancho(a), alto(h) {}
    // TODO: override area() y perimetro()
    double area() const override { return 0; }
    double perimetro() const override { return 0; }
};

class Triangulo : public Figura {
    double a, b, c; // lados
public:
    Triangulo(double a, double b, double c) : Figura("Triangulo"), a(a), b(b), c(c) {}
    // TODO: override area() usando formula de Heron
    double area() const override { return 0; }
    // TODO: override perimetro() -> a+b+c
    double perimetro() const override { return 0; }
};

// TODO: mostrar info de todas las figuras (polimorfismo)
void mostrarFiguras(Figura* figs[], int n) {}

// TODO: retorna la figura con mayor area
Figura* mayorArea(Figura* figs[], int n) { return nullptr; }

// TODO: retorna suma de todas las areas
double areaTotal(Figura* figs[], int n) { return 0; }

int main() {
    Circulo c(5);
    Rectangulo r(4, 6);
    Triangulo t(3, 4, 5);
    Figura* figs[] = {&c, &r, &t};
    cout << "=== Figuras ===" << endl;
    mostrarFiguras(figs, 3);
    cout << "\nMayor area: " << mayorArea(figs, 3)->getNombre() << endl;
    cout << "Area total: " << areaTotal(figs, 3) << endl;
    return 0;
}
