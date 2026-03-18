// Ejercicios Mixtos - Herencia y Polimorfismo
#include <iostream>
#include <string>
#include <cmath>
using namespace std;

// Clase base para varios ejercicios
class Empleado {
protected:
    string nombre;
    double salarioBase;
public:
    Empleado(string n, double s) : nombre(n), salarioBase(s) {}
    virtual ~Empleado() {}
    // TODO: virtual salarioTotal() const retorna salarioBase
    virtual double salarioTotal() const { return 0; }
    // TODO: virtual info() const retorna "nombre: $salario"
    virtual string info() const { return ""; }
};

// 1 (basico): Gerente tiene bono fijo
class Gerente : public Empleado {
    double bono;
public:
    Gerente(string n, double s, double b) : Empleado(n, s), bono(b) {}
    // TODO: override salarioTotal() -> base + bono
    double salarioTotal() const override { return 0; }
};

// 2 (basico): Vendedor tiene comision por ventas
class Vendedor : public Empleado {
    double ventas, comision;
public:
    Vendedor(string n, double s, double v, double c)
        : Empleado(n, s), ventas(v), comision(c) {}
    // TODO: override salarioTotal() -> base + ventas*comision
    double salarioTotal() const override { return 0; }
};

// 3 (intermedio): Mostrar info de array polimorfico
void mostrarNomina(Empleado* emp[], int n) {
    // TODO: recorrer e imprimir info() y salarioTotal()
}

// 4 (intermedio): Retorna el empleado con mayor salario total
Empleado* mejorPagado(Empleado* emp[], int n) {
    // TODO: encontrar el de mayor salarioTotal()
    return nullptr;
}

// 5 (avanzado): Interfaz Exportable
class Exportable {
public:
    virtual ~Exportable() {}
    virtual string exportarCSV() const = 0;
};

class Producto : public Exportable {
    string nombre; double precio;
public:
    Producto(string n, double p) : nombre(n), precio(p) {}
    // TODO: override exportarCSV() -> "nombre,precio"
    string exportarCSV() const override { return ""; }
};

// 6 (extra): Template method pattern
class Reporte {
public:
    void generar() { cabecera(); cuerpo(); pie(); }
    virtual ~Reporte() {}
protected:
    virtual void cabecera() { cout << "=== REPORTE ===" << endl; }
    // TODO: cuerpo() virtual puro
    virtual void cuerpo() = 0;
    virtual void pie() { cout << "===============" << endl; }
};

class ReporteVentas : public Reporte {
protected:
    // TODO: override cuerpo() con datos de ventas
    void cuerpo() override {}
};

int main() {
    Gerente g("Ana", 3000, 500);
    Vendedor v("Luis", 2000, 10000, 0.05);
    cout << "gerente: " << g.salarioTotal() << endl;
    cout << "vendedor: " << v.salarioTotal() << endl;
    Empleado* emp[] = {&g, &v};
    mostrarNomina(emp, 2);
    cout << "mejor pagado: " << mejorPagado(emp, 2)->info() << endl;
    Producto pr("Laptop", 999.99);
    cout << "csv: " << pr.exportarCSV() << endl;
    ReporteVentas rv; rv.generar();
    return 0;
}
