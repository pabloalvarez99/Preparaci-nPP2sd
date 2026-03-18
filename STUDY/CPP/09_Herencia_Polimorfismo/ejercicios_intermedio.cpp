// Ejercicios Intermedio - Herencia y Polimorfismo
#include <iostream>
#include <string>
using namespace std;

// Ejercicio 1: Clase abstracta Vehiculo con virtual puro
class Vehiculo {
protected:
    string marca;
    int velocidadMax;
public:
    Vehiculo(string m, int v) : marca(m), velocidadMax(v) {}
    virtual ~Vehiculo() {}
    // TODO: virtual puro descripcion() que retorna string
    virtual string descripcion() const = 0;
    // TODO: virtual puro tipo() que retorna string
    virtual string tipo() const = 0;
};

class Auto : public Vehiculo {
public:
    Auto(string m, int v) : Vehiculo(m, v) {}
    // TODO: override descripcion() -> "Auto marca vel km/h"
    string descripcion() const override { return ""; }
    string tipo() const override { return ""; }
};

class Moto : public Vehiculo {
public:
    Moto(string m, int v) : Vehiculo(m, v) {}
    // TODO: override descripcion() y tipo()
    string descripcion() const override { return ""; }
    string tipo() const override { return ""; }
};

// Ejercicio 2: Interfaz Serializable
class Serializable {
public:
    virtual ~Serializable() {}
    // TODO: virtual puro serializar() retorna string
    virtual string serializar() const = 0;
};

class Dato : public Serializable {
    string clave, valor;
public:
    Dato(string c, string v) : clave(c), valor(v) {}
    // TODO: override serializar() -> "clave:valor"
    string serializar() const override { return ""; }
};

// Ejercicio 3: Herencia multinivel A -> B -> C
class A {
public:
    virtual string quien() const { return "A"; }
    virtual ~A() {}
};
class B : public A {
public:
    // TODO: override quien() -> "B"
    string quien() const override { return ""; }
};
class C : public B {
public:
    // TODO: override quien() -> "C"
    string quien() const override { return ""; }
};

// Ejercicio 4: Polimorfismo con punteros - mostrar todos los vehiculos
void mostrarFlota(Vehiculo* flota[], int n) {
    // TODO: recorrer e imprimir descripcion() de cada uno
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
