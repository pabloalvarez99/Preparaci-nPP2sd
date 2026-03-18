// Ejercicios Mixtos - Structs y Enums
#include <iostream>
#include <string>
#include <cmath>
using namespace std;

struct Punto { double x, y; };
struct Producto { string nombre; double precio; int stock; };
enum class Prioridad { Baja, Media, Alta, Critica };

// 1 (basico): Retorna punto medio entre dos puntos
Punto puntoMedio(Punto a, Punto b) {
    // TODO: ((ax+bx)/2, (ay+by)/2)
    return {0, 0};
}

// 2 (basico): Retorna true si el producto tiene stock
bool hayStock(Producto p) {
    // TODO: stock > 0
    return false;
}

// 3 (intermedio): Retorna el producto mas caro del array
Producto masCaro(Producto arr[], int n) {
    // TODO: recorrer y encontrar el de mayor precio
    return {"", 0, 0};
}

// 4 (intermedio): Retorna nombre de prioridad como string
string prioridadAString(Prioridad p) {
    // TODO: switch sobre enum class
    return "";
}

// 5 (avanzado): Aplica descuento% a todos los productos del array
void aplicarDescuento(Producto arr[], int n, double porciento) {
    // TODO: reducir precio de cada producto segun porcentaje
}

// 6 (avanzado): Retorna Producto con el total de stock y precio promedio
Producto resumen(Producto arr[], int n) {
    // TODO: nombre="Resumen", precio=promedio, stock=suma total
    return {"Resumen", 0, 0};
}

// 7 (extra): Ordena array de productos por precio (bubble sort)
void ordenarPorPrecio(Producto arr[], int n) {
    // TODO: bubble sort comparando precio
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
