# 07 - Structs y Enums en C++

## Conceptos clave
- `struct`: agrupar datos relacionados
- Inicializacion con `{}`, funciones que reciben/retornan structs
- `enum` clasico y `enum class` (scoped)
- `typedef` / `using`, nested structs, structs con metodos

## Ejemplo rapido
```cpp
#include <iostream>
#include <string>
using namespace std;

struct Punto { double x, y; };
enum class Color { Rojo, Verde, Azul };

double distancia(Punto a, Punto b) {
    return sqrt((b.x-a.x)*(b.x-a.x) + (b.y-a.y)*(b.y-a.y));
}

int main() {
    Punto p1 = {0, 0}, p2 = {3, 4};
    cout << distancia(p1, p2) << endl;  // 5
    Color c = Color::Rojo;
}
```

## Archivos
| Archivo | Nivel | Descripcion |
|---------|-------|-------------|
| basico.cpp | Basico | Punto, distancia, Persona, enum DiaSemana, Fecha |
| intermedio.cpp | Intermedio | array de structs, busqueda, enum class, Rectangulo, comparar Fechas |
| avanzado.cpp | Avanzado | Fraccion con metodos, nested struct, enum con operador, Matriz 2x2 |
| extra.cpp | Extra | union vs struct, bitfield, struct generico, flyweight |
| ejercicios.cpp | Mixto | 7 funciones de todos los niveles |
| integracion.cpp | Proyecto | Agenda de contactos con struct y enum |
