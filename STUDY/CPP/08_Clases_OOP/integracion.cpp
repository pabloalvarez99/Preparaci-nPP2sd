// Proyecto Integracion - Sistema de Inventario
#include <iostream>
#include <string>
using namespace std;

class Producto {
    string nombre;
    double precio;
    int stock;
    static int totalProductos;
public:
    // TODO: constructor con nombre, precio, stock
    Producto(string n = "", double p = 0, int s = 0)
        : nombre(n), precio(p), stock(s) {}

    // TODO: getters const para nombre, precio, stock
    string getNombre() const { return ""; }
    double getPrecio() const { return 0; }
    int getStock() const { return 0; }

    // TODO: vender(int cantidad) - reduce stock si hay suficiente
    bool vender(int cantidad) { return false; }

    // TODO: reabastecer(int cantidad) - aumenta stock
    void reabastecer(int cantidad) {}

    // TODO: aplicarDescuento(double porcentaje)
    void aplicarDescuento(double porcentaje) {}

    // TODO: operator<< para imprimir info del producto
    friend ostream& operator<<(ostream& os, const Producto& p) {
        // TODO: "nombre - $precio (stock unidades)"
        return os;
    }
};
int Producto::totalProductos = 0;

// TODO: buscar producto por nombre en array, retorna indice o -1
int buscar(Producto arr[], int n, string nombre) { return -1; }

// TODO: mostrar todos los productos del array
void mostrarInventario(Producto arr[], int n) {}

// TODO: producto mas caro del array
int indiceMasCaro(Producto arr[], int n) { return 0; }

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
