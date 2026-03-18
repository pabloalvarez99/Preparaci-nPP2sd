// Solucion Avanzado - Clases y OOP
#include <iostream>
#include <cmath>
using namespace std;

class Vector2D {
    double x, y;
public:
    Vector2D(double x = 0, double y = 0) : x(x), y(y) {}

    Vector2D operator+(const Vector2D& v) const { return {x + v.x, y + v.y}; }
    Vector2D operator-(const Vector2D& v) const { return {x - v.x, y - v.y}; }
    Vector2D operator*(double s) const { return {x * s, y * s}; }
    bool operator==(const Vector2D& v) const { return x == v.x && y == v.y; }

    double magnitud() const { return sqrt(x * x + y * y); }

    friend ostream& operator<<(ostream& os, const Vector2D& v) {
        os << "(" << v.x << ", " << v.y << ")";
        return os;
    }

    double getX() const { return x; }
    double getY() const { return y; }
};

class Recurso {
    int* data;
    int sz;
public:
    Recurso(int n) : sz(n), data(new int[n]()) {}
    Recurso(Recurso&& otro) noexcept : data(otro.data), sz(otro.sz) {
        otro.data = nullptr;
        otro.sz = 0;
    }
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
