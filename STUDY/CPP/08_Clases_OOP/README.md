# 08 - Clases y OOP en C++

## Conceptos clave
- `class` con `public`, `private`, `protected`
- Constructor, destructor, getters/setters
- Metodos `const`, miembros `static`, `friend`
- Sobrecarga de operadores, puntero `this`
- Copy constructor, move constructor, Rule of Five

## Ejemplo rapido
```cpp
#include <iostream>
using namespace std;

class Contador {
    int valor;
public:
    Contador(int v = 0) : valor(v) {}
    void incrementar() { valor++; }
    int obtener() const { return valor; }
};

int main() {
    Contador c(10);
    c.incrementar();
    cout << c.obtener() << endl;  // 11
}
```

## Archivos
| Archivo | Nivel | Descripcion |
|---------|-------|-------------|
| basico.cpp | Basico | Contador, Rectangulo, getters/setters, constructor, toString |
| intermedio.cpp | Intermedio | CuentaBancaria, operator+, static counter, copy constructor |
| avanzado.cpp | Avanzado | Vector2D con operadores, friend, const correctness |
| extra.cpp | Extra | Matrix, RAII, Rule of Five, builder pattern |
| ejercicios.cpp | Mixto | 7 funciones de todos los niveles |
| integracion.cpp | Proyecto | Sistema de inventario con Clase Producto |
