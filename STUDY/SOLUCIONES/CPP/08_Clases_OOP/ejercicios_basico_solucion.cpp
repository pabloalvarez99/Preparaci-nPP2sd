// Solucion Basico - Clases y OOP
#include <iostream>
#include <string>
using namespace std;

class Contador {
    int valor;
public:
    Contador(int v = 0) : valor(v) {}
    void incrementar() { valor++; }
    void decrementar() { if (valor > 0) valor--; }
    int obtener() const { return valor; }
};

class Rectangulo {
    double ancho, alto;
public:
    Rectangulo(double a, double h) : ancho(a), alto(h) {}
    double area() const { return ancho * alto; }
    double perimetro() const { return 2 * (ancho + alto); }
};

class Persona {
    string nombre;
    int edad;
public:
    Persona(string n, int e) : nombre(n), edad(e) {}
    string getNombre() const { return nombre; }
    int getEdad() const { return edad; }
    void setEdad(int e) { if (e >= 0) edad = e; }
    string toString() const {
        return nombre + " (" + to_string(edad) + " anos)";
    }
};

int main() {
    Contador c(5);
    c.incrementar(); c.incrementar(); c.decrementar();
    cout << "contador: " << c.obtener() << endl;
    Rectangulo r(4, 3);
    cout << "area: " << r.area() << " perimetro: " << r.perimetro() << endl;
    Persona p("Ana", 25);
    cout << p.toString() << endl;
    p.setEdad(26);
    cout << "nueva edad: " << p.getEdad() << endl;
    return 0;
}
