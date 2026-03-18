// Ejercicios Avanzado - Clases y OOP
#include <iostream>
#include <cmath>
using namespace std;

// Ejercicio 1-3: Clase Vector2D con operadores y friend
class Vector2D {
    double x, y;
public:
    Vector2D(double x = 0, double y = 0) : x(x), y(y) {}

    // TODO: operator+ (suma componente a componente)
    Vector2D operator+(const Vector2D& v) const { return {0, 0}; }
    // TODO: operator- (resta componente a componente)
    Vector2D operator-(const Vector2D& v) const { return {0, 0}; }
    // TODO: operator* con escalar (double)
    Vector2D operator*(double s) const { return {0, 0}; }
    // TODO: operator== (comparar ambos componentes)
    bool operator==(const Vector2D& v) const { return false; }

    // TODO: magnitud() const - retorna sqrt(x^2 + y^2)
    double magnitud() const { return 0; }

    // Ejercicio 2: friend function para operator<<
    // TODO: imprimir como "(x, y)"
    friend ostream& operator<<(ostream& os, const Vector2D& v) {
        // TODO: os << "(" << v.x << ", " << v.y << ")"
        return os;
    }

    // Ejercicio 3: const correctness - todos los getters son const
    double getX() const { return x; }
    double getY() const { return y; }
};

// Ejercicio 4: Move constructor
class Recurso {
    int* data;
    int sz;
public:
    Recurso(int n) : sz(n), data(new int[n]()) {}
    // TODO: move constructor - transferir propiedad, dejar otro vacio
    Recurso(Recurso&& otro) noexcept : data(nullptr), sz(0) {}
    ~Recurso() { delete[] data; }
    int size() const { return sz; }
};

int main() {
    Vector2D a(3, 4), b(1, 2);
    cout << "a+b: " << (a + b) << endl;
    cout << "a-b: " << (a - b) << endl;
    cout << "a*2: " << (a * 2) << endl;
    cout << "a==b: " << (a == b) << endl;
    cout << "magnitud a: " << a.magnitud() << endl;
    Recurso r1(10);
    Recurso r2(move(r1));
    cout << "r1 size: " << r1.size() << " r2 size: " << r2.size() << endl;
    return 0;
}
