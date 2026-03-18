// Solucion Intermedio - Clases y OOP
#include <iostream>
#include <string>
using namespace std;

class CuentaBancaria {
    string titular;
    double saldo;
public:
    CuentaBancaria(string t, double s = 0) : titular(t), saldo(s) {}
    void depositar(double monto) { if (monto > 0) saldo += monto; }
    bool retirar(double monto) {
        if (monto > 0 && monto <= saldo) { saldo -= monto; return true; }
        return false;
    }
    double getSaldo() const { return saldo; }
};

class Fraccion {
    int num, den;
public:
    Fraccion(int n, int d) : num(n), den(d) {}
    Fraccion operator+(const Fraccion& otra) const {
        return {num * otra.den + otra.num * den, den * otra.den};
    }
    void mostrar() const { cout << num << "/" << den; }
};

class Entidad {
    static int cuenta;
    int id;
public:
    Entidad() : id(++cuenta) {}
    ~Entidad() { cuenta--; }
    int getId() const { return id; }
    static int getCuenta() { return cuenta; }
};
int Entidad::cuenta = 0;

class Buffer {
    int* datos;
    int tam;
public:
    Buffer(int t) : tam(t), datos(new int[t]()) {}
    Buffer(const Buffer& otro) : tam(otro.tam), datos(new int[otro.tam]) {
        for (int i = 0; i < tam; i++) datos[i] = otro.datos[i];
    }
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
