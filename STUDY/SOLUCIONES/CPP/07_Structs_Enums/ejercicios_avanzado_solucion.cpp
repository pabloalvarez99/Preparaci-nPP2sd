// Solucion Avanzado - Structs y Enums
#include <iostream>
#include <algorithm>
using namespace std;

struct Fraccion {
    int num, den;
    Fraccion simplificar() {
        int g = __gcd(abs(num), abs(den));
        return {num / g, den / g};
    }
    Fraccion sumar(Fraccion otra) {
        Fraccion r = {num * otra.den + otra.num * den, den * otra.den};
        return r.simplificar();
    }
};

struct Direccion { string calle; int numero; string ciudad; };
struct PersonaCompleta { string nombre; Direccion dir; };

string descripcion(PersonaCompleta p) {
    return p.nombre + " vive en " + p.dir.calle + " " +
           to_string(p.dir.numero) + ", " + p.dir.ciudad;
}

struct Matriz2x2 { double a, b, c, d; };

Matriz2x2 multiplicar(Matriz2x2 m1, Matriz2x2 m2) {
    return {
        m1.a*m2.a + m1.b*m2.c, m1.a*m2.b + m1.b*m2.d,
        m1.c*m2.a + m1.d*m2.c, m1.c*m2.b + m1.d*m2.d
    };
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
