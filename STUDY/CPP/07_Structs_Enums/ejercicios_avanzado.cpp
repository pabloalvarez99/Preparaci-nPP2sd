// Ejercicios Avanzado - Structs y Enums
#include <iostream>
#include <algorithm>
using namespace std;

// Struct Fraccion con metodos
struct Fraccion {
    int num, den;
    // Ejercicio 1: Retorna nueva Fraccion simplificada (dividir por MCD)
    Fraccion simplificar() {
        // TODO: calcular MCD y dividir num y den
        return {num, den};
    }
    // Ejercicio 2: Retorna la suma de this con otra fraccion
    Fraccion sumar(Fraccion otra) {
        // TODO: a/b + c/d = (a*d + c*b) / (b*d), luego simplificar
        return {0, 1};
    }
};

// Nested struct
struct Direccion { string calle; int numero; string ciudad; };
struct PersonaCompleta {
    string nombre;
    Direccion dir;
};

// Ejercicio 3: Retorna descripcion completa "nombre vive en calle numero, ciudad"
string descripcion(PersonaCompleta p) {
    // TODO: concatenar los campos en un string descriptivo
    return "";
}

// Matriz 2x2
struct Matriz2x2 { double a, b, c, d; }; // |a b|
                                           // |c d|
// Ejercicio 4: Retorna el producto de dos matrices 2x2
Matriz2x2 multiplicar(Matriz2x2 m1, Matriz2x2 m2) {
    // TODO: multiplicacion de matrices 2x2
    return {0, 0, 0, 0};
}

int main() {
    Fraccion f = {6, 8};
    Fraccion s = f.simplificar();
    cout << "simplificar 6/8: " << s.num << "/" << s.den << endl;
    Fraccion suma = Fraccion{1,3}.sumar({1,6});
    cout << "1/3 + 1/6: " << suma.num << "/" << suma.den << endl;
    PersonaCompleta p = {"Ana", {"Gran Via", 10, "Madrid"}};
    cout << descripcion(p) << endl;
    Matriz2x2 r = multiplicar({1,2,3,4}, {5,6,7,8});
    cout << "matriz: " << r.a << " " << r.b << " " << r.c << " " << r.d << endl;
    return 0;
}
