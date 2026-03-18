// Solucion Intermedio - Herencia y Polimorfismo
#include <iostream>
#include <string>
using namespace std;

class Vehiculo {
protected:
    string marca;
    int velocidadMax;
public:
    Vehiculo(string m, int v) : marca(m), velocidadMax(v) {}
    virtual ~Vehiculo() {}
    virtual string descripcion() const = 0;
    virtual string tipo() const = 0;
};

class Auto : public Vehiculo {
public:
    Auto(string m, int v) : Vehiculo(m, v) {}
    string descripcion() const override {
        return "Auto " + marca + " " + to_string(velocidadMax) + " km/h";
    }
    string tipo() const override { return "Auto"; }
};

class Moto : public Vehiculo {
public:
    Moto(string m, int v) : Vehiculo(m, v) {}
    string descripcion() const override {
        return "Moto " + marca + " " + to_string(velocidadMax) + " km/h";
    }
    string tipo() const override { return "Moto"; }
};

class Serializable {
public:
    virtual ~Serializable() {}
    virtual string serializar() const = 0;
};

class Dato : public Serializable {
    string clave, valor;
public:
    Dato(string c, string v) : clave(c), valor(v) {}
    string serializar() const override { return clave + ":" + valor; }
};

class A {
public:
    virtual string quien() const { return "A"; }
    virtual ~A() {}
};
class B : public A {
public:
    string quien() const override { return "B"; }
};
class C : public B {
public:
    string quien() const override { return "C"; }
};

void mostrarFlota(Vehiculo* flota[], int n) {
    for (int i = 0; i < n; i++)
        cout << "  " << flota[i]->descripcion() << endl;
}

int main() {
    Auto a("Toyota", 200); Moto m("Honda", 180);
    cout << a.descripcion() << endl;
    cout << m.descripcion() << endl;
    Dato d("nombre", "Ana");
    cout << "serializar: " << d.serializar() << endl;
    C c; A* ptr = &c;
    cout << "quien: " << ptr->quien() << endl;
    Vehiculo* flota[] = {&a, &m};
    mostrarFlota(flota, 2);
    return 0;
}
