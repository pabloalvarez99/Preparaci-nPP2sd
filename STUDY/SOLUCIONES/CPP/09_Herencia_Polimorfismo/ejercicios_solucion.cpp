// Solucion Mixtos - Herencia y Polimorfismo
#include <iostream>
#include <string>
#include <cmath>
using namespace std;

class Empleado {
protected:
    string nombre;
    double salarioBase;
public:
    Empleado(string n, double s) : nombre(n), salarioBase(s) {}
    virtual ~Empleado() {}
    virtual double salarioTotal() const { return salarioBase; }
    virtual string info() const {
        return nombre + ": $" + to_string(salarioTotal());
    }
};

class Gerente : public Empleado {
    double bono;
public:
    Gerente(string n, double s, double b) : Empleado(n, s), bono(b) {}
    double salarioTotal() const override { return salarioBase + bono; }
};

class Vendedor : public Empleado {
    double ventas, comision;
public:
    Vendedor(string n, double s, double v, double c)
        : Empleado(n, s), ventas(v), comision(c) {}
    double salarioTotal() const override {
        return salarioBase + ventas * comision;
    }
};

void mostrarNomina(Empleado* emp[], int n) {
    for (int i = 0; i < n; i++)
        cout << "  " << emp[i]->info() << endl;
}

Empleado* mejorPagado(Empleado* emp[], int n) {
    Empleado* mejor = emp[0];
    for (int i = 1; i < n; i++)
        if (emp[i]->salarioTotal() > mejor->salarioTotal()) mejor = emp[i];
    return mejor;
}

class Exportable {
public:
    virtual ~Exportable() {}
    virtual string exportarCSV() const = 0;
};

class Producto : public Exportable {
    string nombre; double precio;
public:
    Producto(string n, double p) : nombre(n), precio(p) {}
    string exportarCSV() const override {
        return nombre + "," + to_string(precio);
    }
};

class Reporte {
public:
    void generar() { cabecera(); cuerpo(); pie(); }
    virtual ~Reporte() {}
protected:
    virtual void cabecera() { cout << "=== REPORTE ===" << endl; }
    virtual void cuerpo() = 0;
    virtual void pie() { cout << "===============" << endl; }
};

class ReporteVentas : public Reporte {
protected:
    void cuerpo() override {
        cout << "Ventas del mes: $15000" << endl;
        cout << "Unidades vendidas: 120" << endl;
    }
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
