// Solucion Integracion - Sistema de Inventario
#include <iostream>
#include <string>
using namespace std;

class Producto {
    string nombre;
    double precio;
    int stock;
    static int totalProductos;
public:
    Producto(string n = "", double p = 0, int s = 0)
        : nombre(n), precio(p), stock(s) { totalProductos++; }

    string getNombre() const { return nombre; }
    double getPrecio() const { return precio; }
    int getStock() const { return stock; }

    bool vender(int cantidad) {
        if (cantidad > 0 && cantidad <= stock) { stock -= cantidad; return true; }
        return false;
    }

    void reabastecer(int cantidad) { if (cantidad > 0) stock += cantidad; }

    void aplicarDescuento(double porcentaje) {
        precio *= (1 - porcentaje / 100);
    }

    friend ostream& operator<<(ostream& os, const Producto& p) {
        os << p.nombre << " - $" << p.precio << " (" << p.stock << " unidades)";
        return os;
    }
};
int Producto::totalProductos = 0;

int buscar(Producto arr[], int n, string nombre) {
    for (int i = 0; i < n; i++)
        if (arr[i].getNombre() == nombre) return i;
    return -1;
}

void mostrarInventario(Producto arr[], int n) {
    for (int i = 0; i < n; i++) cout << "  " << arr[i] << endl;
}

int indiceMasCaro(Producto arr[], int n) {
    int idx = 0;
    for (int i = 1; i < n; i++)
        if (arr[i].getPrecio() > arr[idx].getPrecio()) idx = i;
    return idx;
}

int main() {
    const int MAX = 10;
    Producto inv[MAX];
    int n = 0;
    inv[n++] = Producto("Laptop", 999.99, 10);
    inv[n++] = Producto("Mouse", 29.99, 50);
    inv[n++] = Producto("Teclado", 59.99, 30);
    cout << "=== Inventario ===" << endl;
    mostrarInventario(inv, n);
    inv[0].vender(3);
    inv[1].reabastecer(20);
    inv[2].aplicarDescuento(15);
    cout << "\n=== Tras operaciones ===" << endl;
    mostrarInventario(inv, n);
    cout << "Mas caro: " << inv[indiceMasCaro(inv, n)] << endl;
    cout << "Buscar Mouse: indice " << buscar(inv, n, "Mouse") << endl;
    return 0;
}
