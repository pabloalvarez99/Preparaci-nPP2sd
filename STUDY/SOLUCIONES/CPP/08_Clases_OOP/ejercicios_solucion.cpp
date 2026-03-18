// Solucion Mixtos - Clases y OOP
#include <iostream>
#include <string>
using namespace std;

class Temperatura {
    double celsius;
public:
    Temperatura(double c = 0) : celsius(c) {}
    double getCelsius() const { return celsius; }
    double getFahrenheit() const { return celsius * 9.0 / 5.0 + 32; }
    void setCelsius(double c) { celsius = c; }
    void setFahrenheit(double f) { celsius = (f - 32) * 5.0 / 9.0; }
};

class Cronometro {
    int inicio, fin;
    bool corriendo;
public:
    Cronometro() : inicio(0), fin(0), corriendo(false) {}
    void start(int t) { inicio = t; corriendo = true; }
    void stop(int t) { fin = t; corriendo = false; }
    int elapsed() const { return fin - inicio; }
};

class Pila {
    int datos[100];
    int tope;
public:
    Pila() : tope(-1) {}
    void push(int v) { if (tope < 99) datos[++tope] = v; }
    int pop() { return (tope >= 0) ? datos[tope--] : -1; }
    int top() const { return (tope >= 0) ? datos[tope] : -1; }
    bool estaVacia() const { return tope < 0; }
};

class Complejo {
    double real, imag;
public:
    Complejo(double r = 0, double i = 0) : real(r), imag(i) {}
    Complejo operator+(const Complejo& c) const {
        return {real + c.real, imag + c.imag};
    }
    Complejo operator*(const Complejo& c) const {
        return {real*c.real - imag*c.imag, real*c.imag + imag*c.real};
    }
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
