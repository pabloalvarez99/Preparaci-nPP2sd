// Solucion Mixtos - Structs y Enums
#include <iostream>
#include <string>
#include <cmath>
using namespace std;

struct Punto { double x, y; };
struct Producto { string nombre; double precio; int stock; };
enum class Prioridad { Baja, Media, Alta, Critica };

Punto puntoMedio(Punto a, Punto b) {
    return {(a.x + b.x) / 2, (a.y + b.y) / 2};
}

bool hayStock(Producto p) {
    return p.stock > 0;
}

Producto masCaro(Producto arr[], int n) {
    Producto mejor = arr[0];
    for (int i = 1; i < n; i++)
        if (arr[i].precio > mejor.precio) mejor = arr[i];
    return mejor;
}

string prioridadAString(Prioridad p) {
    switch(p) {
        case Prioridad::Baja: return "Baja";
        case Prioridad::Media: return "Media";
        case Prioridad::Alta: return "Alta";
        case Prioridad::Critica: return "Critica";
        default: return "Desconocida";
    }
}

void aplicarDescuento(Producto arr[], int n, double porciento) {
    for (int i = 0; i < n; i++)
        arr[i].precio *= (1 - porciento / 100);
}

Producto resumen(Producto arr[], int n) {
    int totalStock = 0;
    double totalPrecio = 0;
    for (int i = 0; i < n; i++) {
        totalStock += arr[i].stock;
        totalPrecio += arr[i].precio;
    }
    return {"Resumen", totalPrecio / n, totalStock};
}

void ordenarPorPrecio(Producto arr[], int n) {
    for (int i = 0; i < n - 1; i++)
        for (int j = 0; j < n - 1 - i; j++)
            if (arr[j].precio > arr[j+1].precio) swap(arr[j], arr[j+1]);
}

int main() {
    cout << "medio: (" << puntoMedio({0,0},{6,8}).x << "," << puntoMedio({0,0},{6,8}).y << ")" << endl;
    Producto p1 = {"Laptop", 999.99, 5};
    cout << "hayStock: " << hayStock(p1) << endl;
    Producto prods[] = {{"A",10,1}, {"B",50,2}, {"C",30,3}};
    cout << "masCaro: " << masCaro(prods, 3).nombre << endl;
    cout << "prioridad: " << prioridadAString(Prioridad::Alta) << endl;
    aplicarDescuento(prods, 3, 10);
    cout << "descuento B: " << prods[1].precio << endl;
    Producto r = resumen(prods, 3);
    cout << "resumen: precio=" << r.precio << " stock=" << r.stock << endl;
    ordenarPorPrecio(prods, 3);
    cout << "ordenado: " << prods[0].nombre << " " << prods[1].nombre << endl;
    return 0;
}
