// Ejercicios Basico - Clases y OOP
#include <iostream>
#include <string>
using namespace std;

// Ejercicio 1: Clase Contador con incrementar, decrementar, obtener
class Contador {
    int valor;
public:
    Contador(int v = 0) : valor(v) {}
    // TODO: incrementar() - aumenta valor en 1
    void incrementar() {}
    // TODO: decrementar() - disminuye valor en 1 (minimo 0)
    void decrementar() {}
    // TODO: obtener() - retorna valor actual (const)
    int obtener() const { return 0; }
};

// Ejercicio 2: Clase Rectangulo con area y perimetro
class Rectangulo {
    double ancho, alto;
public:
    // TODO: constructor que inicialice ancho y alto
    Rectangulo(double a, double h) : ancho(0), alto(0) {}
    // TODO: area() const
    double area() const { return 0; }
    // TODO: perimetro() const
    double perimetro() const { return 0; }
};

// Ejercicio 3: Clase Persona con getters/setters
class Persona {
    string nombre;
    int edad;
public:
    Persona(string n, int e) : nombre(n), edad(e) {}
    // TODO: getNombre(), getEdad(), setEdad(int)
    string getNombre() const { return ""; }
    int getEdad() const { return 0; }
    void setEdad(int e) { /* TODO: validar e >= 0 */ }
    // TODO: toString() retorna "nombre (edad anos)"
    string toString() const { return ""; }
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
