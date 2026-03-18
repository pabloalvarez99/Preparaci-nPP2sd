// Solucion Integracion - Sistema de Figuras Geometricas
#include <iostream>
#include <string>
#include <cmath>
using namespace std;

const double PI = 3.14159265;

class Figura {
protected:
    string nombre;
public:
    Figura(string n) : nombre(n) {}
    virtual ~Figura() {}
    virtual double area() const = 0;
    virtual double perimetro() const = 0;
    virtual string info() const {
        return nombre + ": area=" + to_string(area()) +
               " perim=" + to_string(perimetro());
    }
    string getNombre() const { return nombre; }
};

class Circulo : public Figura {
    double radio;
public:
    Circulo(double r) : Figura("Circulo"), radio(r) {}
    double area() const override { return PI * radio * radio; }
    double perimetro() const override { return 2 * PI * radio; }
};

class Rectangulo : public Figura {
    double ancho, alto;
public:
    Rectangulo(double a, double h) : Figura("Rectangulo"), ancho(a), alto(h) {}
    double area() const override { return ancho * alto; }
    double perimetro() const override { return 2 * (ancho + alto); }
};

class Triangulo : public Figura {
    double a, b, c;
public:
    Triangulo(double a, double b, double c)
        : Figura("Triangulo"), a(a), b(b), c(c) {}
    double area() const override {
        double s = (a + b + c) / 2;
        return sqrt(s * (s-a) * (s-b) * (s-c));
    }
    double perimetro() const override { return a + b + c; }
};

void mostrarFiguras(Figura* figs[], int n) {
    for (int i = 0; i < n; i++)
        cout << "  " << figs[i]->info() << endl;
}

Figura* mayorArea(Figura* figs[], int n) {
    Figura* mayor = figs[0];
    for (int i = 1; i < n; i++)
        if (figs[i]->area() > mayor->area()) mayor = figs[i];
    return mayor;
}

double areaTotal(Figura* figs[], int n) {
    double total = 0;
    for (int i = 0; i < n; i++) total += figs[i]->area();
    return total;
}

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
