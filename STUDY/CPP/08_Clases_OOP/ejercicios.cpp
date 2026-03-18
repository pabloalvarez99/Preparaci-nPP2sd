// Ejercicios Mixtos - Clases y OOP
#include <iostream>
#include <string>
using namespace std;

// 1 (basico): Clase Temperatura - convertir entre C y F
class Temperatura {
    double celsius;
public:
    Temperatura(double c = 0) : celsius(c) {}
    // TODO: getCelsius() const
    double getCelsius() const { return 0; }
    // TODO: getFahrenheit() const -> C * 9/5 + 32
    double getFahrenheit() const { return 0; }
    // TODO: setCelsius(double), setFahrenheit(double)
    void setCelsius(double c) {}
    void setFahrenheit(double f) {}
};

// 2 (basico): Clase Cronometro con start/stop/elapsed
class Cronometro {
    int inicio, fin;
    bool corriendo;
public:
    Cronometro() : inicio(0), fin(0), corriendo(false) {}
    // TODO: start(int t) - guarda tiempo inicio
    void start(int t) {}
    // TODO: stop(int t) - guarda tiempo fin
    void stop(int t) {}
    // TODO: elapsed() - retorna fin - inicio
    int elapsed() const { return 0; }
};

// 3 (intermedio): Clase Pila (stack) con array fijo
class Pila {
    int datos[100];
    int tope;
public:
    Pila() : tope(-1) {}
    // TODO: push(int), pop(), top() const, estaVacia() const
    void push(int v) {}
    int pop() { return -1; }
    int top() const { return -1; }
    bool estaVacia() const { return true; }
};

// 4 (intermedio): operator<< para Temperatura
// TODO: friend ostream& operator<< que imprima "X°C (Y°F)"

// 5 (avanzado): Clase Complejo con operator+ y operator*
class Complejo {
    double real, imag;
public:
    Complejo(double r = 0, double i = 0) : real(r), imag(i) {}
    // TODO: operator+ (r1+r2, i1+i2)
    Complejo operator+(const Complejo& c) const { return {0, 0}; }
    // TODO: operator* ((r1*r2 - i1*i2), (r1*i2 + i1*r2))
    Complejo operator*(const Complejo& c) const { return {0, 0}; }
    void mostrar() const { cout << real << "+" << imag << "i"; }
};

int main() {
    Temperatura t(100);
    cout << "celsius: " << t.getCelsius() << " F: " << t.getFahrenheit() << endl;
    Cronometro cr;
    cr.start(10); cr.stop(25);
    cout << "elapsed: " << cr.elapsed() << endl;
    Pila p; p.push(10); p.push(20);
    cout << "top: " << p.top() << " pop: " << p.pop() << endl;
    Complejo c1(3, 2), c2(1, 4);
    cout << "suma: "; (c1 + c2).mostrar(); cout << endl;
    cout << "mult: "; (c1 * c2).mostrar(); cout << endl;
    return 0;
}
