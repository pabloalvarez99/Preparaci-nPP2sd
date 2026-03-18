// Ejercicios Intermedio - Clases y OOP
#include <iostream>
#include <string>
using namespace std;

// Ejercicio 1: CuentaBancaria con depositar, retirar, saldo
class CuentaBancaria {
    string titular;
    double saldo;
public:
    CuentaBancaria(string t, double s = 0) : titular(t), saldo(s) {}
    // TODO: depositar(double) - suma al saldo si monto > 0
    void depositar(double monto) {}
    // TODO: retirar(double) - resta si hay saldo suficiente, retorna true/false
    bool retirar(double monto) { return false; }
    // TODO: getSaldo() const
    double getSaldo() const { return 0; }
};

// Ejercicio 2: Fraccion con operator+
class Fraccion {
    int num, den;
public:
    Fraccion(int n, int d) : num(n), den(d) {}
    // TODO: operator+ que suma dos fracciones
    Fraccion operator+(const Fraccion& otra) const {
        // a/b + c/d = (a*d + c*b) / (b*d)
        return {0, 1};
    }
    void mostrar() const { cout << num << "/" << den; }
};

// Ejercicio 3: Clase con static counter de instancias
class Entidad {
    static int cuenta;
    int id;
public:
    // TODO: constructor que asigne id = ++cuenta
    Entidad() : id(0) {}
    // TODO: destructor que decremente cuenta
    ~Entidad() {}
    int getId() const { return id; }
    // TODO: static getCuenta() retorna total de instancias
    static int getCuenta() { return 0; }
};
int Entidad::cuenta = 0;

// Ejercicio 4: Copy constructor personalizado
class Buffer {
    int* datos;
    int tam;
public:
    Buffer(int t) : tam(t), datos(new int[t]()) {}
    // TODO: copy constructor (deep copy)
    Buffer(const Buffer& otro) : datos(nullptr), tam(0) {}
    ~Buffer() { delete[] datos; }
    void set(int i, int v) { if(i < tam) datos[i] = v; }
    int get(int i) const { return (i < tam) ? datos[i] : -1; }
    int size() const { return tam; }
};

int main() {
    CuentaBancaria cb("Ana", 1000);
    cb.depositar(500);
    cb.retirar(200);
    cout << "saldo: " << cb.getSaldo() << endl;
    Fraccion f1(1,3), f2(1,6);
    Fraccion f3 = f1 + f2;
    cout << "1/3 + 1/6 = "; f3.mostrar(); cout << endl;
    { Entidad e1, e2; cout << "entidades: " << Entidad::getCuenta() << endl; }
    cout << "tras scope: " << Entidad::getCuenta() << endl;
    Buffer b1(3); b1.set(0, 42);
    Buffer b2 = b1;
    cout << "copia: " << b2.get(0) << endl;
    return 0;
}
