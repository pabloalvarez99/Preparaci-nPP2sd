# 09 - Herencia y Polimorfismo en C++

## Conceptos clave
- Herencia `public`, `protected`, `private`
- `virtual`, `override`, funciones virtuales puras (`= 0`)
- Clases abstractas e interfaces
- `dynamic_cast`, polimorfismo con punteros
- Herencia multiple, diamond problem, `virtual` inheritance

## Ejemplo rapido
```cpp
#include <iostream>
using namespace std;

class Forma {
public:
    virtual double area() const = 0;  // pura virtual
    virtual ~Forma() {}
};

class Circulo : public Forma {
    double radio;
public:
    Circulo(double r) : radio(r) {}
    double area() const override { return 3.14159 * radio * radio; }
};

int main() {
    Forma* f = new Circulo(5);
    cout << f->area() << endl;  // 78.5398
    delete f;
}
```

## Archivos
| Archivo | Nivel | Descripcion |
|---------|-------|-------------|
| basico.cpp | Basico | Animal->Perro/Gato, Forma->Circulo/Rect, override, dynamic_cast |
| intermedio.cpp | Intermedio | Vehiculo abstracto, interfaz, multinivel, polimorfismo |
| avanzado.cpp | Avanzado | herencia multiple, diamond problem, abstract factory |
| extra.cpp | Extra | CRTP, mixins, dispatch estatico vs dinamico |
| ejercicios.cpp | Mixto | 7 funciones de todos los niveles |
| integracion.cpp | Proyecto | Sistema de figuras geometricas completo |
